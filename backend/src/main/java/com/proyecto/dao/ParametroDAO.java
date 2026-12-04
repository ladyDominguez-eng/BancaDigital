/*
 * QUÉ HACE: SQL de la tabla parametro_sistema.
 * PATRÓN: DAO (Data Access Object)
 * PARA QUÉ SIRVE: separa el SQL del resto, así se puede cambiar la base sin tocar las reglas.
 */
package com.proyecto.dao;

import com.proyecto.model.Parametro;
import com.proyecto.util.ConexionBD;

import java.sql.Connection; // conexión abierta con la base
import java.sql.PreparedStatement; // consulta SQL con parámetros (evita inyección SQL)
import java.sql.ResultSet; // filas que devuelve una consulta
import java.sql.SQLException; // error que lanza la base de datos
import java.util.ArrayList; // lista que puede crecer
import java.util.List; // lista de elementos

public class ParametroDAO implements IParametroDAO {

    @Override
    public List<Parametro> listar() throws SQLException {

        Connection con = ConexionBD.getInstancia().getConexion();

        String sql = "SELECT id, nombre, valor, descripcion " +
                     "FROM parametro_sistema ORDER BY id";

        List<Parametro> lista = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Parametro p = new Parametro();

                p.setId(rs.getLong("id"));
                p.setNombre(rs.getString("nombre"));
                p.setValor(rs.getString("valor"));
                p.setDescripcion(rs.getString("descripcion"));

                lista.add(p);
            }
        }

        return lista;
    }

    @Override
    public Parametro buscarPorNombre(String nombre) throws SQLException {

        Connection con = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement ps = con.prepareStatement(
                "SELECT id, nombre, valor, descripcion " +
                "FROM parametro_sistema WHERE nombre = ?")) {

            ps.setString(1, nombre);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Parametro p = new Parametro();
                p.setId(rs.getLong("id"));
                p.setNombre(rs.getString("nombre"));
                p.setValor(rs.getString("valor"));
                p.setDescripcion(rs.getString("descripcion"));
                return p;
            }
        }
    }

    @Override
    public boolean actualizarValor(Long id, String valor) throws SQLException {

        Connection con = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement ps = con.prepareStatement(
                "UPDATE parametro_sistema SET valor = ? WHERE id = ?")) {

            ps.setString(1, valor);
            ps.setLong(2, id);

            return ps.executeUpdate() > 0;
        }
    }
}