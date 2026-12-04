/*
 * QUÉ HACE: Observador que recibe cada evento y lo guarda en la bitácora.
 * PATRÓN: Observer (observador)
 * PARA QUÉ SIRVE: reaccionar a los eventos; se pueden añadir más observadores (por ejemplo, correo).
 */
package com.proyecto.patterns;

import com.proyecto.dao.IBitacoraDAO;

public class AuditoriaObserver implements ObservadorAuditoria {

    private final IBitacoraDAO dao;

    public AuditoriaObserver(IBitacoraDAO dao) {
        this.dao = dao;
    }

    @Override
    // Se ejecuta con cada evento; si falla, la operación del usuario no se cancela
    public void actualizar(EventoAuditoria evento) {

        try {

            dao.registrar(
                evento.getUsuarioId(),
                evento.getAccion()
            );

        } catch (Exception e) {

            System.err.println(
                "No se pudo registrar la auditoría: "
                + e.getMessage()
            );
        }
    }
}