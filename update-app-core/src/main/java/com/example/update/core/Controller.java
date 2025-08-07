package com.example.update.core;

import javafx.event.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;

public class Controller {

   private final View view;

   public Controller() {
       this.view = new View();

       for (Button button : view.buttons) {
           button.setOnAction(this::click);
       }
   }

    public View getView() {
       return view;
    }

   private void click(ActionEvent event) {
       Button source = (Button) event.getSource();
       String name = (String) source.getUserData();
       Farbe farbe = Farbe.valueOf(name);

       Color color = switch (farbe) {
           case ROT -> Color.RED;
           case GRUEN -> Color.GREEN;
           case BLAU -> Color.BLUE;
//           case ORANGE -> Color.ORANGE;
           case GRAU -> Color.GRAY;
       };

       view.setBackground(new Background(new BackgroundFill(color, null, null)));
   }

}
