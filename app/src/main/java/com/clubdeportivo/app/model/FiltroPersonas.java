package com.clubdeportivo.app.model;

/** Modelo de dominio: FiltroPersonas. */
public class FiltroPersonas {
    private String texto;
    private String tipo;
    private boolean soloActivos;

    public FiltroPersonas() {}

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public boolean getSoloActivos() { return soloActivos; }
    public void setSoloActivos(boolean soloActivos) { this.soloActivos = soloActivos; }
}
