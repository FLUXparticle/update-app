package com.example.update.server;

import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;
import java.nio.file.*;

public class MiniFileServer {

    public static void main(String[] args) throws Exception {
        int port = 8080;
        Path dir = Path.of("update-app-core/target");

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new FileHandler(dir));
        server.setExecutor(null); // default executor
        server.start();

        System.out.println("Server läuft auf :" + port);
    }

}