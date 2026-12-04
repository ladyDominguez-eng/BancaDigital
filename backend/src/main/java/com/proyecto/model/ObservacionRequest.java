/*
 * QUÉ HACE: Comentario que escribe el asesor.
 * PATRÓN: DTO (objeto de transferencia)
 * PARA QUÉ SIRVE: define exactamente qué datos viajan en el JSON.
 */
package com.proyecto.model;

/** Texto que escribe el asesor al aprobar, rechazar o comentar una solicitud. */
public record ObservacionRequest(String observaciones) { }
