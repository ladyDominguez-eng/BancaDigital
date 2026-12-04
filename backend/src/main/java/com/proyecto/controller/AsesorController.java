/*
 * QUÉ HACE: API del asesor de crédito: revisar, evaluar, aprobar y rechazar solicitudes.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */
package com.proyecto.controller;

import com.proyecto.model.HistorialCliente;
import com.proyecto.model.ObservacionRequest;
import com.proyecto.model.SolicitudCredito;
import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.Sesion;
import com.proyecto.service.CreditoService;
import java.sql.SQLException; // error que lanza la base de datos
import java.util.List; // lista de elementos

import org.springframework.http.ResponseEntity; // Spring Web: respuesta con código HTTP y datos
import org.springframework.web.bind.annotation.*; // Spring Web: anotaciones para crear la API REST

/**
 * GRASP Controlador del rol ASESOR (créditos). Solo recibe y delega: las
 * acciones permitidas en cada estado las decide el patrón State dentro de
 * la solicitud. Acceso permitido solo al rol ASESOR (ReglasAcceso).
 */
@RestController
@RequestMapping("/api/asesor")
public class AsesorController {

    private final CreditoService creditos;

    public AsesorController(CreditoService creditos) {
        this.creditos = creditos;
    }

    @GetMapping("/solicitudes")
public ResponseEntity<List<SolicitudCredito>> listar(
        @RequestParam(required = false) String estado) throws SQLException {
    return ResponseEntity.ok(creditos.listar(estado));
}

    @GetMapping("/solicitudes/{id}")
public ResponseEntity<SolicitudCredito> detalle(@PathVariable int id) throws SQLException {
    return ResponseEntity.ok(creditos.detalle(id));
}

@PostMapping("/solicitudes/{id}/evaluar")
public ResponseEntity<SolicitudCredito> evaluar(
        @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
        @PathVariable int id) throws SQLException {
    return ResponseEntity.ok(creditos.evaluar(sesion.usuarioId(), id));
}

@PostMapping("/solicitudes/{id}/aprobar")
public ResponseEntity<SolicitudCredito> aprobar(
        @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
        @PathVariable int id,
        @RequestBody(required = false) ObservacionRequest body) throws SQLException {
    return ResponseEntity.ok(creditos.aprobar(sesion.usuarioId(), id, texto(body)));
}

@PostMapping("/solicitudes/{id}/rechazar")
public ResponseEntity<SolicitudCredito> rechazar(
        @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
        @PathVariable int id,
        @RequestBody(required = false) ObservacionRequest body) throws SQLException {
    return ResponseEntity.ok(creditos.rechazar(sesion.usuarioId(), id, texto(body)));
}

@PostMapping("/solicitudes/{id}/observaciones")
public ResponseEntity<SolicitudCredito> observar(
        @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
        @PathVariable int id,
        @RequestBody ObservacionRequest body) throws SQLException {
    return ResponseEntity.ok(creditos.registrarObservacion(sesion.usuarioId(), id, body.observaciones()));
}

@GetMapping("/clientes/{clienteId}/historial")
public ResponseEntity<HistorialCliente> historial(@PathVariable int clienteId) throws SQLException {
    return ResponseEntity.ok(creditos.historial(clienteId));
}

    private String texto(ObservacionRequest body) {
        return body == null ? null : body.observaciones();
    }
}
