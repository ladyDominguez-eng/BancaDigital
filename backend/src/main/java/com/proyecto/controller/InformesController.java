
package com.proyecto.controller;

import com.proyecto.model.InformesUsuarios;
import com.proyecto.model.InformesCuentas;
import com.proyecto.model.InformesTransacciones;
import com.proyecto.service.InformesService;

import java.sql.SQLException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
