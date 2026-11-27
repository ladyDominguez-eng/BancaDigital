package com.proyecto.controller;

import com.proyecto.dao.IBitacoraDAO;
import com.proyecto.model.Bitacora;
import com.proyecto.service.AuditoriaService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 * GRASP Controlador: convierte los parámetros y delega en el Service.
 * Errores y CORS centralizados en ManejadorErrores y CorsConfig. Una fecha
 * con formato inválido ahora responde 400 (antes respondía 500).
 */
@RestController
@RequestMapping("/api/auditoria")
public class AuditoriaController {

    private final AuditoriaService service;

    public AuditoriaController(IBitacoraDAO dao) {
        this.service = new AuditoriaService(dao);
    }

    @GetMapping
    public ResponseEntity<List<Bitacora>> listar(
            @RequestParam(required = false) Integer usuarioId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaDesde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaHasta)
            throws SQLException {

        if (fechaDesde != null && fechaHasta != null && fechaDesde.isAfter(fechaHasta)) {
            throw new IllegalArgumentException("La fecha inicial no puede ser posterior a la final.");
        }
        return ResponseEntity.ok(service.listar(usuarioId, fechaDesde, fechaHasta));
    }
}