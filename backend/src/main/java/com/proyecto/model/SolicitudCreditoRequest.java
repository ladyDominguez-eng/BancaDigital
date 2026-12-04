/*
 * QUÉ HACE: Datos al pedir un crédito.
 * PATRÓN: DTO (objeto de transferencia)
 * PARA QUÉ SIRVE: define exactamente qué datos viajan en el JSON.
 */
package com.proyecto.model;

import java.math.BigDecimal; // números decimales exactos para dinero

/** Datos que envía el cliente al solicitar un crédito. */
public record SolicitudCreditoRequest(BigDecimal monto, int plazoMeses) { }
