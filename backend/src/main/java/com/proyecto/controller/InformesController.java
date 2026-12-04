/*
 * QUÉ HACE: API de informes: usuarios por rol, resumen de cuentas y transacciones por tipo.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */

package com.proyecto.controller;

import com.proyecto.model.InformesUsuarios;
import com.proyecto.model.InformesCuentas;
import com.proyecto.model.InformesTransacciones;
import com.proyecto.service.InformesService;

import java.sql.SQLException; // error que lanza la base de datos
import java.util.List; // lista de elementos

import org.springframework.http.ResponseEntity; // Spring Web: respuesta con código HTTP y datos
import org.springframework.web.bind.annotation.GetMapping; // Spring Web: atiende GET (leer)
import org.springframework.web.bind.annotation.RequestMapping; // Spring Web: ruta base
import org.springframework.web.bind.annotation.RestController; // Spring Web: la clase responde JSON

/**
 * Controlador de informes.
 * Delega las consultas en InformesService.
 */
@RestController
@RequestMapping("/api/informes")
public class InformesController {

    private final InformesService service = new InformesService();

    @GetMapping("/usuarios")
    public ResponseEntity<List<InformesUsuarios>> usuariosPorRol()
            throws SQLException {

        return ResponseEntity.ok(service.obtenerUsuariosPorRol());
    }

    @GetMapping("/cuentas")
    public ResponseEntity<InformesCuentas> resumenCuentas()
            throws SQLException {

        return ResponseEntity.ok(service.obtenerResumenCuentas());
    }

    @GetMapping("/transacciones")
    public ResponseEntity<List<InformesTransacciones>> transaccionesPorTipo()
            throws SQLException {

        return ResponseEntity.ok(service.obtenerTransaccionesPorTipo());
    }
}
