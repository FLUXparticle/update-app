package com.example.update.server;

import com.sun.net.httpserver.*;

import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.time.*;

import static java.net.HttpURLConnection.*;
import static java.net.HttpURLConnection.HTTP_NOT_FOUND;

public class FileHandler implements HttpHandler {

    private final Path dir;

    public FileHandler(Path dir) {
        this.dir = dir;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        System.out.println(LocalDateTime.now() + " " + exchange.getRequestMethod() + " " + path);
        Path resolved = dir.resolve(path.substring(1));
        if (!Files.exists(resolved)) {
            exchange.sendResponseHeaders(HTTP_NOT_FOUND, -1);
            return;
        }

        long size = Files.size(resolved);
        exchange.getResponseHeaders().set("Content-Type", "application/octet-stream");
        exchange.sendResponseHeaders(HttpURLConnection.HTTP_OK, size);
        try (OutputStream output = exchange.getResponseBody()) {
            Files.copy(resolved, output);
        }
    }

}
