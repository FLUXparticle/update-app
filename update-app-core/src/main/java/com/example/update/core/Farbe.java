package com.example.update.core;

public enum Farbe {

   ROT("Rot"),
   GRUEN("Grün"),
   BLAU("Blau"),
//   ORANGE("Orange"),
   GRAU("Grau");

   private String text;

   private Farbe(String text) {
       this.text = text;
   }

   @Override
   public String toString() {
       return text;
   }

}

