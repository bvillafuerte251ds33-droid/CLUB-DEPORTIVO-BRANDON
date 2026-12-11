package com.clubdeportivo.app.model;

/** Modelo de dominio: InscripcionEquipo. */
public class InscripcionEquipo {
    private long id;
    private long equipoId;
    private long campeonatoId;
    private String fechaInscripcion;
    private String estado;
    private int usuarioId;

    public InscripcionEquipo() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getEquipoId() { return equipoId; }
    public void setEquipoId(long equipoId) { this.equipoId = equipoId; }
    public long getCampeonatoId() { return campeonatoId; }
    public void setCampeonatoId(long campeonatoId) { this.campeonatoId = campeonatoId; }
    public String getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(String fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
}
