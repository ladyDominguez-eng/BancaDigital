/*
 * QUÉ HACE: Datos de una alerta del reporte de riesgo.
 * PATRÓN: DTO (objeto de transferencia)
 * PARA QUÉ SIRVE: define exactamente qué datos viajan en el JSON.
 */
package com.proyecto.patterns.riesgo;

import java.math.BigDecimal; // números decimales exactos para dinero
import java.time.LocalDateTime; // fecha con hora

/** Una operación marcada como sospechosa por alguna regla de riesgo. */
public record AlertaRiesgo(
        String regla,
        String descripcion,
        int transaccionId,
        String cuenta,
        BigDecimal monto,
        LocalDateTime fecha) { }
