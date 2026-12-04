/*
 * QUÉ HACE: API del auditor: revisar transacciones, reporte de riesgo y exportación.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */
package com.proyecto.controller;

import com.proyecto.model.ArchivoExportado;
import com.proyecto.model.TransaccionVista;
import com.proyecto.patterns.riesgo.AlertaRiesgo;
import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.Sesion;
import com.proyecto.service.AuditorService;

import java.math.BigDecimal; // números decimales exactos para dinero
import java.sql.SQLException; // error que lanza la base de datos
import java.time.LocalDate; // fechas sin hora
import java.util.List; // lista de elementos

import org.springframework.format.annotation.DateTimeFormat; // Spring: convierte texto en fecha
import org.springframework.http.HttpHeaders; // Spring Web: cabeceras HTTP
import org.springframework.http.MediaType; // Spring Web: tipo de contenido
import org.springframework.http.ResponseEntity; // Spring Web: respuesta con código HTTP y datos
import org.springframework.web.bind.annotation.GetMapping; // Spring Web: atiende GET (leer)
import org.springframework.web.bind.annotation.RequestAttribute; // Spring Web: recibe la sesión puesta por el interceptor
import org.springframework.web.bind.annotation.RequestMapping; // Spring Web: ruta base
import org.springframework.web.bind.annotation.RequestParam; // Spring Web: lee parámetros de la URL
import org.springframework.web.bind.annotation.RestController; // Spring Web: la clase responde JSON

/**
 * GRASP Controlador del rol AUDITOR. Solo recibe y delega. Acceso permitido
 * solo al rol AUDITOR (ReglasAcceso). Las fechas las convierte Spring
 * (formato AAAA-MM-DD), así no se repite el código de conversión.
 */
@RestController
@RequestMapping("/api/auditor")
public class AuditorController {

    private final AuditorService service;

    public AuditorController(AuditorService service) {
        this.service = service;
    } 

    @GetMapping("/transacciones")
    public ResponseEntity<List<TransaccionVista>> revisar(
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @RequestParam(required = false) BigDecimal montoMinimo) throws SQLException {
        return ResponseEntity.ok(service.revisar(tipo, desde, hasta, montoMinimo));
    }

    @GetMapping("/riesgo")
    public ResponseEntity<List<AlertaRiesgo>> reporteRiesgo(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta)
            throws SQLException {
        return ResponseEntity.ok(service.reporteRiesgo(desde, hasta));
    }

    @GetMapping("/exportar")
    public ResponseEntity<byte[]> exportar(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
            @RequestParam String formato,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @RequestParam(required = false) BigDecimal montoMinimo) throws SQLException {

        ArchivoExportado archivo = service.exportar(
                sesion.usuarioId(), formato, tipo, desde, hasta, montoMinimo);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + archivo.nombre() + "\"")
                .contentType(MediaType.parseMediaType(archivo.tipoContenido()))
                .body(archivo.contenido());
    }
}