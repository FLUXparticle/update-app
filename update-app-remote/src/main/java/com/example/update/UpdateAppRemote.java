package com.example.update;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLClassLoader;

public class UpdateAppRemote extends Application {

    private Label statusLabel = new Label("Bereit");
    private StackPane centerPane = new StackPane();

    @Override
    public void start(Stage stage) {
        // --- Menüleiste mit "Refresh" ---
        MenuItem refreshItem = new MenuItem("Refresh");
        refreshItem.setOnAction(e -> loadContentFromServer());
        Menu menu = new Menu("Aktion");
        menu.getItems().add(refreshItem);
        MenuBar menuBar = new MenuBar(menu);

        // --- Status-Leiste ---
        HBox statusBar = new HBox(statusLabel);
        statusBar.setPadding(new Insets(5));
        statusBar.setStyle("-fx-background-color: #EEE;");

        // --- Center-Bereich initial leer ---
        centerPane.setPrefSize(600, 400);

        // --- Layout ---
        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setCenter(centerPane);
        root.setBottom(statusBar);

        stage.setScene(new Scene(root));
        stage.setTitle("Remote-Update-App");
        stage.show();

        // Erste Server-Abfrage beim Start
        loadContentFromServer();
    }

    /**
     * Lädt den Content asynchron von einer externen JAR und zeigt ihn in der Mitte an.
     * Bei Fehlern wird die Status-Leiste aktualisiert.
     */
    private void loadContentFromServer() {
        // ProgressSpinner anzeigen
        ProgressIndicator pi = new ProgressIndicator();
        centerPane.getChildren().setAll(pi);
        statusLabel.setText("Lade...");

        Task<Node> loadTask = new Task<>() {
            @Override
            protected Node call() throws Exception {
                // URL zur externen JAR-Datei (z.B. lokal gehostet)
                URL jarUrl = new URL("http://localhost:8080/update-app-core-1.0-SNAPSHOT.jar?nocache=" + System.currentTimeMillis());

                var loader = new URLClassLoader(new URL[]{jarUrl}, getClass().getClassLoader());

                // Klasse mit bekanntem Namen laden
                Class<?> controllerClass = loader.loadClass("com.example.update.core.Controller");
                Object controller = controllerClass.getDeclaredConstructor().newInstance();
                // Methode getView() aufrufen
                var method = controllerClass.getMethod("getView");
                return (Node) method.invoke(controller);
            }
        };

        loadTask.setOnSucceeded(e -> {
            centerPane.getChildren().setAll(loadTask.getValue());
            statusLabel.setText("Aktualisiert um " + java.time.LocalTime.now().withNano(0));
        });

        loadTask.setOnFailed(e -> {
            centerPane.getChildren().clear();
            statusLabel.setText("Fehler: " + loadTask.getException().getMessage());
            loadTask.getException().printStackTrace();
        });

        new Thread(loadTask, "Loader-Thread").start();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
