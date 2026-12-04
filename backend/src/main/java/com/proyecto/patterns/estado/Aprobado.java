/*
 * QUÉ HACE: Estado final aprobado: no admite más cambios.
 * PATRÓN: State
 * PARA QUÉ SIRVE: impedir cambios sobre algo ya resuelto.
 */
package com.proyecto.patterns.estado;

/** Estado final: ya no admite ninguna acción (todas heredan "prohibido"). */
public class Aprobado extends EstadoBase {

    @Override
    public String nombre() { return "APROBADO"; }
}
