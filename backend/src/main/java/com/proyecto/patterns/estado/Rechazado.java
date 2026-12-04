/*
 * QUÉ HACE: Estado final rechazado: no admite más cambios.
 * PATRÓN: State
 * PARA QUÉ SIRVE: impedir cambios sobre algo ya resuelto.
 */
package com.proyecto.patterns.estado;

/** Estado final: ya no admite ninguna acción (todas heredan "prohibido"). */
public class Rechazado extends EstadoBase {

    @Override
    public String nombre() { return "RECHAZADO"; }
}
