/*
 * QUÉ HACE: Historial de un cliente que revisa el asesor.
 * PATRÓN: DTO (objeto de transferencia)
 * PARA QUÉ SIRVE: define exactamente qué datos viajan en el JSON.
 */
package com.proyecto.model;

import java.util.List; // lista de elementos

/** Historial financiero de un cliente para el asesor (RF: consultar historial). */
public record HistorialCliente(List<SolicitudCredito> solicitudes, List<TransaccionVista> movimientos) { }
