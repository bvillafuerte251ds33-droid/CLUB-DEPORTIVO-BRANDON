package com.clubdeportivo.app.model;

/** Modelo de dominio: ResumenPersonas. */
public class ResumenPersonas {
    private int total;
    private int activos;
    private int inactivos;

    public ResumenPersonas() {}

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
    public int getActivos() { return activos; }
    public void setActivos(int activos) { this.activos = activos; }
    public int getInactivos() { return inactivos; }
    public void setInactivos(int inactivos) { this.inactivos = inactivos; }
}
