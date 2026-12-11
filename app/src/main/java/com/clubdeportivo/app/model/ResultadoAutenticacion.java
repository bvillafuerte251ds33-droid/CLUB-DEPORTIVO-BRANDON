package com.clubdeportivo.app.model;

/** Modelo de dominio: ResultadoAutenticacion. */
public class ResultadoAutenticacion {
    private boolean correcto;
    private String mensaje;
    private String rol;
    private int usuarioId;

    public ResultadoAutenticacion() {}

    public boolean getCorrecto() { return correcto; }
    public void setCorrecto(boolean correcto) { this.correcto = correcto; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
}
