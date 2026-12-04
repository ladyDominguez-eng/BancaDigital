/*
 * QUÉ HACE: Lista (enum) de servicios que se pueden pagar.
 */

package com.proyecto.model;

import java.util.Arrays;
import java.util.List; // lista de elementos
import java.util.Map; // pares clave-valor

/**
 * Servicios que el cliente puede pagar.
 * Centraliza los códigos y nombres para evitar duplicaciones.
 */
public enum ServicioPago {

    LUZ("Luz"),
    AGUA("Agua"),
    INTERNET("Internet"),
    TELEFONO("Teléfono");

    private final String nombre;

    ServicioPago(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Convierte el código recibido desde el frontend
     * en un servicio válido.
     */
    public static ServicioPago desde(String codigo) {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El servicio indicado no existe."
            );
        }

        for (ServicioPago servicio : values()) {
            if (servicio.name().equalsIgnoreCase(codigo.trim())) {
                return servicio;
            }
        }

        throw new IllegalArgumentException(
                "El servicio indicado no existe."
        );
    }

    /**
     * Devuelve los servicios disponibles para el frontend.
     */
    public static List<Map<String, String>> listarParaSeleccion() {

        return Arrays.stream(values())
                .map(servicio -> Map.of(
                        "codigo", servicio.name(),
                        "nombre", servicio.getNombre()
                ))
                .toList();
    }
}
