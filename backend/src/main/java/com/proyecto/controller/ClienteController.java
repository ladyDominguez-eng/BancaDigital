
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

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
