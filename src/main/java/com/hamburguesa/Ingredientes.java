package com.hamburguesa;

public class Ingredientes {

  // 1) ATRIBUTOS (hamburguesa)
  private String pan;
  private String queso;
  private String carne;
  private String tomate;
  private String lechuga;
  private String cebolla;
  private String salsa;
  private boolean DobleCarne;

  // 2) CONSTRUCTOR VACÍO
  public Ingredientes() {}

  // 3) CONSTRUCTOR COMPLETO (6 ingredientes)
  public Ingredientes(String pan, String queso, String carne, String tomate, String lechuga, String cebolla, String salsa, boolean DobleCarne) {
    this.pan = pan;
    this.queso = queso;
    this.carne = carne;
    this.tomate = tomate;
    this.lechuga = lechuga;
    this.cebolla = cebolla;
    this.salsa = salsa;
    this.DobleCarne = DobleCarne;
  }

  // 4) GETTERS
  public String getPan() { return pan; }
  public String getQueso() { return queso; }
  public String getCarne() { return carne; }
  public String getTomate() { return tomate; }
  public String getLechuga() { return lechuga; }
  public String getCebolla() { return cebolla; }
  public String getSalsa() { return salsa; }
  public boolean isDobleCarne() { return DobleCarne; }

  // 5) SETTERS
  public void setPan(String pan) { this.pan = pan; }
  public void setQueso(String queso) { this.queso = queso; }
  public void setCarne(String carne) { this.carne = carne; }
  public void setTomate(String tomate) { this.tomate = tomate; }
  public void setLechuga(String lechuga) { this.lechuga = lechuga; }
  public void setCebolla(String cebolla) { this.cebolla = cebolla; }
  public void setSalsa(String salsa) { this.salsa = salsa; }
  public void setDobleCarne(boolean dobleCarne) { DobleCarne = dobleCarne; }

  // 6) MÉTODO DE COMPORTAMIENTO
  public String presentarse() {
    return "Hamburguesa{" +
        "pan='" + pan + '\'' +
        ", queso='" + queso + '\'' +
        ", carne='" + carne + '\'' +
        ", tomate='" + tomate + '\'' +
        ", lechuga='" + lechuga + '\'' +
        ", cebolla='" + cebolla + '\'' +
        ", salsa='" + salsa + '\'' +
        ", DobleCarne=" + DobleCarne +
        '}';
  }

}