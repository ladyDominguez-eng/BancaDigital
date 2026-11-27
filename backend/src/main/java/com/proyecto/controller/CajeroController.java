package com.proyecto.controller;

import com.proyecto.model.Cuenta;
import com.proyecto.model.DepositoRequest;
import com.proyecto.model.TransaccionVista;
import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.Sesion;
import com.proyecto.service.CajeroService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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