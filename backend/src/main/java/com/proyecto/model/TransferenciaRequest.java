/*
 * QUÉ HACE: Datos de una transferencia.
 * PATRÓN: DTO (objeto de transferencia)
 * PARA QUÉ SIRVE: define exactamente qué datos viajan en el JSON.
 */
package com.proyecto.model;

import java.math.BigDecimal; // números decimales exactos para dinero

/** Datos que envía el cliente para transferir (cuenta propia -> número de cuenta destino). */
public record TransferenciaRequest(int cuentaOrigenId, String numeroDestino, BigDecimal monto) { }
