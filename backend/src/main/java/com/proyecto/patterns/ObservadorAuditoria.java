/*
 * QUÉ HACE: Contrato que debe cumplir cualquier observador de auditoría.
 * PATRÓN: Observer
 * PARA QUÉ SIRVE: que el publicador trate igual a todos los observadores.
 */
package com.proyecto.patterns;

public interface ObservadorAuditoria {

    void actualizar(EventoAuditoria evento);
}