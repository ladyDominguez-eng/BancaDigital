/*
 * QUÉ HACE: Lee, valida y actualiza los parámetros configurables (límites, tasa, umbrales).
 * PATRÓN: Capa de servicio
 * PARA QUÉ SIRVE: concentra las reglas del banco en un solo lugar reutilizable.
 */
package com.proyecto.service;

import com.proyecto.dao.IParametroDAO;
import com.proyecto.dao.factory.DAOFactory;
import com.proyecto.model.Parametro;
import org.springframework.beans.factory.annotation.Autowired; // Spring: inyecta dependencias automáticamente
import org.springframework.stereotype.Service; // Spring: marca la capa de lógica de negocio

import java.math.BigDecimal; // números decimales exactos para dinero
import java.sql.SQLException; // error que lanza la base de datos
import java.util.List; // lista de elementos

@Service
public class ParametroService {

    // D de SOLID: depende de la interfaz IParametroDAO.
    private final IParametroDAO dao;

    // Constructor que usa Spring (y las pruebas, con un DAO falso)
    @Autowired
    public ParametroService(IParametroDAO dao) {
        this.dao = dao;
    }

    // Constructor para el código existente que crea el servicio con "new":
    // la Factory decide la clase concreta del DAO.
    public ParametroService() {
        this(DAOFactory.crearParametroDAO());
    }

    public List<Parametro> listar() throws SQLException {
        return dao.listar();
    }

    /**
     * Lee un parámetro numérico configurado por el administrador (RF-03).
     * Si el parámetro no existe, devuelve el valor por defecto recibido.
     * Así las reglas de negocio dejan de estar fijas en el código.
     */
    public BigDecimal obtenerNumero(String nombre, BigDecimal porDefecto)
            throws SQLException {

        Parametro p = dao.buscarPorNombre(nombre);

        if (p == null) {
            return porDefecto;
        }

        try {
            return new BigDecimal(p.getValor().trim());
        } catch (NumberFormatException e) {
            throw new IllegalStateException(
                "El parámetro " + nombre + " no tiene un valor numérico válido.");
        }
    }

    public void actualizar(Long id, String valor) throws SQLException {

        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El valor es obligatorio.");
        }

        try {
            if (new BigDecimal(valor.trim()).signum() <= 0) {
                throw new IllegalArgumentException(
                    "El valor debe ser mayor que cero."
                );
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "El valor debe ser un número."
            );
        }

        if (!dao.actualizarValor(id, valor.trim())) {
            throw new IllegalArgumentException(
                "Parámetro no encontrado."
            );
        }
    }
}