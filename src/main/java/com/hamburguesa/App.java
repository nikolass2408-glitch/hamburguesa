package com.hamburguesa;

import java.util.ArrayList;

public class App {

  public static void main(String[] args) {

    // 1) Creamos hamburguesas (7 parámetros ahora)
    Ingredientes h1 = new Ingredientes("Pan Blanco", "Queso", "Carne", "Tomate", "Lechuga", "Cebolla", "Salsa de la casa" false);
    Ingredientes h2 = new Ingredientes("Pan Integral", "Queso", "Carne", "Tomate", "Lechuga", "Cebolla", "Pepinos", "Salsa de la casa" false); 
    Ingredientes h3 = new Ingredientes("Pan Brioche", "Suizo", "Pollo", "Sin Tomate", "Rúcula", "Cebolla",  "Pepinos",  "Tocineta", "Salsa de la casa" true);

    // 2) Guardamos en lista
    ArrayList<Ingredientes> menu = new ArrayList<>();
    menu.add(h1);
    menu.add(h2);
    menu.add(h3);

    // 3) Mostramos el menú
    System.out.println("--- MENÚ DE HAMBURGUESAS ---");
    for (Ingredientes h : menu) {
      System.out.println(h.presentarse());
    }

    // 4) Cambiar a doble carne después de crear
    h1.setDobleCarne(true);

    // 5) Mostramos actualizada
    System.out.println("\nActualizada: " + h1.presentarse());

  }

}