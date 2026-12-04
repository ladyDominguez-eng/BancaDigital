/*
 * QUÉ HACE: Contrato del acceso a los parámetros.
 * PATRÓN: DAO + Inversión de Dependencias (D de SOLID)
 * PARA QUÉ SIRVE: los servicios dependen del contrato y no de la clase con SQL.
 */
package com.proyecto.dao;

import com.proyecto.model.Parametro;
import java.sql.SQLException; // error que lanza la base de datos
import java.util.List; // lista de elementos

/**
 * Contrato de acceso a datos de los parámetros del sistema.
 * PRINCIPIO: D de SOLID. ParametroService depende de esta interfaz y no
 * de la clase concreta con JDBC.
 */
public interface IParametroDAO {
    List<Parametro> listar() throws SQLException;
    boolean actualizarValor(Long id, String valor) throws SQLException;

    /** Devuelve el parámetro con ese nombre, o null si no existe. */
    Parametro buscarPorNombre(String nombre) throws SQLException;
}
