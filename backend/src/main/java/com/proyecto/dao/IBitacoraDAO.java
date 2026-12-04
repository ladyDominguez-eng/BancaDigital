/*
 * QUÉ HACE: Contrato del acceso a la bitácora.
 * PATRÓN: DAO + Inversión de Dependencias (D de SOLID)
 * PARA QUÉ SIRVE: los servicios dependen del contrato y no de la clase con SQL.
 */
package com.proyecto.dao;

import com.proyecto.model.Bitacora;

import java.sql.SQLException; // error que lanza la base de datos
import java.time.LocalDate; // fechas sin hora
import java.util.List; // lista de elementos

public interface IBitacoraDAO {

    List<Bitacora> listar(
            Integer usuarioId,
            LocalDate fechaDesde,
            LocalDate fechaHasta
    ) throws SQLException;

    void registrar(
            int usuarioId,
            String accion
    ) throws SQLException;
}