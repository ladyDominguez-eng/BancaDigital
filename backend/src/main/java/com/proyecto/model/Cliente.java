/*
 * QUÉ HACE: Persona cliente asociada a un usuario.
 * PATRÓN: Modelo
 * PARA QUÉ SIRVE: representa un dato del negocio que se pasa entre capas.
 */
package com.proyecto.model;

/** Cliente de la financiera: persona asociada a un usuario con rol CLIENTE. */
public record Cliente(int id, int usuarioId, String dni, String nombres, String apellidos) {

    public String nombreCompleto() {
        return nombres + " " + apellidos;
    }
}
