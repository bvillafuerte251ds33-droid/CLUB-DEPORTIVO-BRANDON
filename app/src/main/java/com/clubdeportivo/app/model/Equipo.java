package com.clubdeportivo.app.model;

/** Modelo de dominio: Equipo. */
public class Equipo {
    private long id;
    private String nombre;
    private String categoria;
    private String delegadoDni;
    private boolean activo;

    public Equipo() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getDelegadoDni() { return delegadoDni; }
    public void setDelegadoDni(String delegadoDni) { this.delegadoDni = delegadoDni; }
    public boolean getActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
