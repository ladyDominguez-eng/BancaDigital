/*
 * QUÉ HACE: API del cliente: sus cuentas, movimientos, transferencias, pagos y créditos.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */

package com.proyecto.controller;

import com.proyecto.model.Cuenta;
import com.proyecto.model.PagoRequest;
import com.proyecto.model.ServicioPago;
import com.proyecto.model.SolicitudCredito;
import com.proyecto.model.SolicitudCreditoRequest;
import com.proyecto.model.TransaccionVista;
import com.proyecto.model.TransferenciaRequest;
import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.Sesion;
import com.proyecto.service.SistemaFacade;

import java.sql.SQLException; // error que lanza la base de datos
import java.util.List; // lista de elementos
import java.util.Map; // pares clave-valor

import org.springframework.http.ResponseEntity; // Spring Web: respuesta con código HTTP y datos
import org.springframework.web.bind.annotation.GetMapping; // Spring Web: atiende GET (leer)
import org.springframework.web.bind.annotation.PathVariable; // Spring Web: lee un dato dentro de la ruta
import org.springframework.web.bind.annotation.PostMapping; // Spring Web: atiende POST (crear/enviar)
import org.springframework.web.bind.annotation.RequestAttribute; // Spring Web: recibe la sesión puesta por el interceptor
import org.springframework.web.bind.annotation.RequestBody; // Spring Web: lee el JSON recibido
import org.springframework.web.bind.annotation.RequestMapping; // Spring Web: ruta base
import org.springframework.web.bind.annotation.RestController; // Spring Web: la clase responde JSON

/**
 * Controlador del rol CLIENTE.
 * Delega las operaciones en SistemaFacade e identifica al cliente
 * mediante la sesión autenticada, evitando confiar en IDs del frontend.
 */
@RestController
@RequestMapping("/api/cliente")
public class ClienteController {

    private final SistemaFacade fachada;

    public ClienteController(SistemaFacade fachada) {
        this.fachada = fachada;
    }

    @GetMapping("/cuentas")
    public ResponseEntity<List<Cuenta>> cuentas(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion)
            throws SQLException {

        return ResponseEntity.ok(fachada.misCuentas(sesion));
    }

    @GetMapping("/cuentas/{id}/movimientos")
    public ResponseEntity<List<TransaccionVista>> movimientos(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
            @PathVariable("id") int cuentaId)
            throws SQLException {

        return ResponseEntity.ok(fachada.movimientos(sesion, cuentaId));
    }

    @PostMapping("/transferencias")
    public ResponseEntity<TransaccionVista> transferir(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
            @RequestBody TransferenciaRequest request)
            throws SQLException {

        return ResponseEntity.ok(fachada.transferir(sesion, request));
    }

    /**
     * Devuelve los servicios disponibles para el selector del frontend.
     */
    @GetMapping("/servicios")
    public ResponseEntity<List<Map<String, String>>> servicios() {

        return ResponseEntity.ok(ServicioPago.listarParaSeleccion());
    }

    @GetMapping("/creditos")
    public ResponseEntity<List<SolicitudCredito>> misCreditos(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion)
            throws SQLException {

        return ResponseEntity.ok(fachada.misSolicitudes(sesion));
    }

    @PostMapping("/creditos")
    public ResponseEntity<SolicitudCredito> solicitarCredito(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
            @RequestBody SolicitudCreditoRequest request)
            throws SQLException {

        return ResponseEntity.ok(fachada.solicitarCredito(sesion, request));
    }

    @PostMapping("/pagos")
    public ResponseEntity<TransaccionVista> pagar(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
            @RequestBody PagoRequest request)
            throws SQLException {

        return ResponseEntity.ok(fachada.pagarServicio(sesion, request));
    }
}
