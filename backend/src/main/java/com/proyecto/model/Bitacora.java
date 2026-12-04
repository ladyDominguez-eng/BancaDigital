/*
 * QUÉ HACE: Un registro de la bitácora de accesos.
 * PATRÓN: Modelo
 * PARA QUÉ SIRVE: representa un dato del negocio que se pasa entre capas.
 */
package com.proyecto.model;

import java.time.LocalDateTime; // fecha con hora

public class Bitacora {

    private int id;
    private int usuarioId;
    private String username;
    private String rol;
    private String accion;
    private LocalDateTime fecha;

    public Bitacora() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}