/*
 * QUÉ HACE: Contrato del acceso a datos de cuentas.
 * PATRÓN: DAO + Inversión de Dependencias (D de SOLID)
 * PARA QUÉ SIRVE: los servicios dependen del contrato y no de la clase con SQL.
 */
package com.proyecto.dao;

import com.proyecto.model.Cuenta;
import java.sql.SQLException; // error que lanza la base de datos
import java.util.List; // lista de elementos

public interface ICuentaDAO {
    Cuenta buscarPorNumero(String numero) throws SQLException;
    List<Cuenta> buscarPorDni(String dni) throws SQLException;
    // El depósito y demás movimientos de dinero pasaron a ITransaccionDAO
    // (S de SOLID: este DAO solo consulta cuentas).

    /** Cuentas del cliente asociado a ese usuario (para el rol CLIENTE). */
    List<Cuenta> listarPorUsuario(int usuarioId) throws SQLException;

    /** Cuenta por id, o null si no existe. */
    Cuenta buscarPorId(int id) throws SQLException;

    /** Cuenta por id SOLO si pertenece a ese usuario; si es ajena devuelve null. */
    Cuenta buscarDeUsuario(int cuentaId, int usuarioId) throws SQLException;
}