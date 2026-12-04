/*
 * QUÉ HACE: Datos que llegan para registrar un cliente.
 * PATRÓN: DTO (objeto de transferencia)
 * PARA QUÉ SIRVE: define exactamente qué datos viajan en el JSON.
 */
package com.proyecto.model;

import java.math.BigDecimal; // números decimales exactos para dinero

/**
 * Datos que envía el Administrador para dar de alta a un cliente nuevo:
 * su acceso (usuario y contraseña), sus datos personales y su primera cuenta.
 */
public record RegistrarClienteRequest(
        String username,
        String password,
        String dni,
        String nombres,
        String apellidos,
        String tipoCuenta,
        BigDecimal saldoInicial) {
}
