/*
 * QUÉ HACE: Consulta y registra la bitácora de accesos.
 * PATRÓN: Capa de servicio
 * PARA QUÉ SIRVE: concentra las reglas del banco en un solo lugar reutilizable.
 */
package com.proyecto.service;

import com.proyecto.dao.IBitacoraDAO;
import com.proyecto.model.Bitacora;

import java.sql.SQLException; // error que lanza la base de datos
import java.time.LocalDate; // fechas sin hora
import java.util.List; // lista de elementos

public class AuditoriaService {

    private final IBitacoraDAO dao;

    public AuditoriaService(IBitacoraDAO dao) {
        this.dao = dao;
    }

    public List<Bitacora> listar(
            Integer usuarioId,
            LocalDate fechaDesde,
            LocalDate fechaHasta
    ) throws SQLException {

        return dao.listar(
                usuarioId,
                fechaDesde,
                fechaHasta
        );
    }

    public void registrar(
            int usuarioId,
            String accion
    ) throws SQLException {

        dao.registrar(usuarioId, accion);
    }
}