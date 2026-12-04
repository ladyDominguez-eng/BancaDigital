/*
 * QUÉ HACE: SQL de la tabla cliente.
 * PATRÓN: DAO (Data Access Object)
 * PARA QUÉ SIRVE: separa el SQL del resto, así se puede cambiar la base sin tocar las reglas.
 */
package com.proyecto.dao;

import com.proyecto.model.Cliente;
import com.proyecto.util.ConexionBD;
import java.sql.Connection; // conexión abierta con la base
import java.sql.PreparedStatement; // consulta SQL con parámetros (evita inyección SQL)
import java.sql.ResultSet; // filas que devuelve una consulta
import java.sql.SQLException; // error que lanza la base de datos

public class ClienteDAO implements IClienteDAO {

    @Override
    public Cliente buscarPorUsuarioId(int usuarioId) throws SQLException {
        Connection con = ConexionBD.getInstancia().getConexion();
        try (PreparedStatement ps = con.prepareStatement(
                "SELECT id, usuario_id, dni, nombres, apellidos FROM cliente WHERE usuario_id = ?")) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new Cliente(
                        rs.getInt("id"),
                        rs.getInt("usuario_id"),
                        rs.getString("dni"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"));
            }
        }
    }
}
