/*
 * QUÉ HACE: API de la bitácora de accesos, con filtros por usuario y fechas.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */
package com.proyecto.controller;

import com.proyecto.dao.IBitacoraDAO;
import com.proyecto.model.Bitacora;
import com.proyecto.service.AuditoriaService;

import org.springframework.format.annotation.DateTimeFormat; // Spring: convierte texto en fecha
import org.springframework.http.ResponseEntity; // Spring Web: respuesta con código HTTP y datos
import org.springframework.web.bind.annotation.GetMapping; // Spring Web: atiende GET (leer)
import org.springframework.web.bind.annotation.RequestMapping; // Spring Web: ruta base
import org.springframework.web.bind.annotation.RequestParam; // Spring Web: lee parámetros de la URL
import org.springframework.web.bind.annotation.RestController; // Spring Web: la clase responde JSON

import java.sql.SQLException; // error que lanza la base de datos
import java.time.LocalDate; // fechas sin hora
import java.util.List; // lista de elementos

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