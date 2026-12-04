/*
 * QUÉ HACE: API del cajero: consultar cuentas, depósitos, retiros y comprobantes.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */
package com.proyecto.controller;

import com.proyecto.model.Cuenta;
import com.proyecto.model.DepositoRequest;
import com.proyecto.model.TransaccionVista;
import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.Sesion;
import com.proyecto.service.CajeroService;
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
import org.springframework.web.bind.annotation.RequestParam; // Spring Web: lee parámetros de la URL
import org.springframework.web.bind.annotation.RestController; // Spring Web: la clase responde JSON

/**
 * GRASP Controlador del rol CAJERO: recibe la petición y delega en el
 * Service. Los errores y el CORS ya no se repiten aquí: los atienden
 * ManejadorErrores y CorsConfig. El rol lo exige ReglasAcceso.
 */
@RestController
@RequestMapping("/api/cajero")
public class CajeroController {

    private static final String MENSAJE_DEPOSITO = "Depósito registrado.";
    private static final String MENSAJE_RETIRO = "Retiro registrado.";

    private final CajeroService service;

    public CajeroController(CajeroService service) {
        this.service = service;
    }

    @GetMapping("/cuentas")
    public ResponseEntity<List<Cuenta>> consultar(
            @RequestParam(required = false) String dni,
            @RequestParam(required = false) String numero) throws SQLException {
        return ResponseEntity.ok(service.consultar(dni, numero));
    }

    @PostMapping("/depositos")
    public ResponseEntity<Map<String, Object>> depositar(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
            @RequestBody DepositoRequest req) throws SQLException {
        TransaccionVista t = service.depositar(sesion.usuarioId(), req.getNumeroCuenta(), req.getMonto());
        return ResponseEntity.ok(respuesta(MENSAJE_DEPOSITO, t));
    }

    // Un retiro recibe los mismos datos que un depósito (cuenta y monto)
    @PostMapping("/retiros")
    public ResponseEntity<Map<String, Object>> retirar(
            @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
            @RequestBody DepositoRequest req) throws SQLException {
        TransaccionVista t = service.retirar(sesion.usuarioId(), req.getNumeroCuenta(), req.getMonto());
        return ResponseEntity.ok(respuesta(MENSAJE_RETIRO, t));
    }

    // Consulta un comprobante emitido (RF-14)
    @GetMapping("/comprobantes/{codigo}")
    public ResponseEntity<TransaccionVista> comprobante(@PathVariable String codigo)
            throws SQLException {
        return ResponseEntity.ok(service.buscarComprobante(codigo));
    }

    // transaccionId se mantiene para no romper el frontend existente
    private Map<String, Object> respuesta(String mensaje, TransaccionVista t) {
        return Map.of("mensaje", mensaje, "transaccionId", t.id(), "comprobante", t.comprobante());
    }
}