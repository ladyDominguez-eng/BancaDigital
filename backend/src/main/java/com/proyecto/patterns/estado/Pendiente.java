/*
 * QUÉ HACE: Estado inicial de la solicitud: solo se puede evaluar.
 * PATRÓN: State
 * PARA QUÉ SIRVE: encapsular las reglas de este estado.
 */
package com.proyecto.patterns.estado;

/** Recién solicitada: lo único permitido es empezar a evaluarla. */
public class Pendiente extends EstadoBase {

    @Override
    public String nombre() { return "PENDIENTE"; }

    @Override
    public EstadoSolicitud evaluar() { return new EnEvaluacion(); }
}
