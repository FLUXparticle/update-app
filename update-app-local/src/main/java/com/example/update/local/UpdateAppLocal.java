package com.example.update.local;

import com.example.update.core.*;
import javafx.application.*;
import javafx.scene.*;
import javafx.stage.*;

public class UpdateAppLocal extends Application {

    @Override
    public void start(Stage stage) {
        Controller controller = new Controller();
        Parent root = controller.getView();

        stage.setScene(new Scene(root, 800, 600));
        stage.setTitle("Local-Update-App");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
