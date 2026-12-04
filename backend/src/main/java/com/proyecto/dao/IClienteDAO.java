/*
 * QUÉ HACE: Contrato del acceso a datos de clientes.
 * PATRÓN: DAO + Inversión de Dependencias (D de SOLID)
 * PARA QUÉ SIRVE: los servicios dependen del contrato y no de la clase con SQL.
 */
package com.proyecto.dao;

import com.proyecto.model.Cliente;
import java.sql.SQLException; // error que lanza la base de datos

/** Contrato de acceso a datos de Cliente (D de SOLID). */
public interface IClienteDAO {

    /** Cliente asociado a un usuario con rol CLIENTE, o null si no tiene. */
    Cliente buscarPorUsuarioId(int usuarioId) throws SQLException;
}
