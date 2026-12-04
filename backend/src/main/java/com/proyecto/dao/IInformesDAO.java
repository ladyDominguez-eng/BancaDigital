/*
 * QUÉ HACE: Contrato de las consultas de informes.
 * PATRÓN: DAO + Inversión de Dependencias (D de SOLID)
 * PARA QUÉ SIRVE: los servicios dependen del contrato y no de la clase con SQL.
 */
package com.proyecto.dao;

import com.proyecto.model.InformesCuentas;
import com.proyecto.model.InformesTransacciones;
import com.proyecto.model.InformesUsuarios;
import java.sql.SQLException; // error que lanza la base de datos
import java.util.List; // lista de elementos

/**
 * Contrato de las consultas de reportes.
 * PRINCIPIO: D de SOLID. InformesService depende de esta interfaz y no
 * de la clase concreta con JDBC.
 */
public interface IInformesDAO {
    List<InformesUsuarios> usuariosPorRol() throws SQLException;
    InformesCuentas resumenCuentas() throws SQLException;
    List<InformesTransacciones> transaccionesPorTipo() throws SQLException;
}
