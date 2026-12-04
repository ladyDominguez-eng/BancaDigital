/*
 * QUÉ HACE: Respuesta después de registrar un cliente.
 * PATRÓN: DTO (objeto de transferencia)
 * PARA QUÉ SIRVE: define exactamente qué datos viajan en el JSON.
 */
package com.proyecto.model;

/**
 * Resultado de registrar un cliente. "comprobante" solo viene si hubo un
 * depósito inicial (es el código del movimiento que lo respalda).
 */
public record ClienteRegistrado(
        int usuarioId,
        int clienteId,
        int cuentaId,
        String numeroCuenta,
        String comprobante) {
}
