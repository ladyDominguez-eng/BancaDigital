/*
 * QUÉ HACE: Datos de un pago de servicio.
 * PATRÓN: DTO (objeto de transferencia)
 * PARA QUÉ SIRVE: define exactamente qué datos viajan en el JSON.
 */
package com.proyecto.model;

import java.math.BigDecimal; // números decimales exactos para dinero

/** Datos que envía el cliente para pagar un servicio desde una de sus cuentas. */
public record PagoRequest(int cuentaId, String servicio, BigDecimal monto) { }
