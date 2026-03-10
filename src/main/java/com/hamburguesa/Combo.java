package com.hamburguesa;

public class Combo {

  private Ingredientes hamburguesa;
  private String bebida;
  private String papas;

  // Constructor
  public Combo(Ingredientes hamburguesa, String bebida, String papas) {
    this.hamburguesa = hamburguesa;
    this.bebida = bebida;
    this.papas = papas;
  }

  // Método para mostrar el combo
  public String mostrarCombo() {
    return "COMBO: " +
        "\n" + hamburguesa.presentarse() +
        "\nBebida: " + bebida +
        "\nPapas: " + papas;
  }

  // Getter para la hamburguesa (por si quieres cambiarla)
  public Ingredientes getHamburguesa() {
    return hamburguesa;
  }

  public void setBebida(String bebida) {
    this.bebida = bebida;
  }

  public void setPapas(String papas) {
    this.papas = papas;
  }
}
