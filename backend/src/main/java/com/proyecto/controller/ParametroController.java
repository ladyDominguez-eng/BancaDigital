
package com.proyecto.controller;

import com.proyecto.model.Parametro;
import com.proyecto.service.ParametroService;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de parámetros.
 * Delega las operaciones en ParametroService.
 */
@RestController
@RequestMapping("/api/parametros")
public class ParametroController {

    private final ParametroService service = new ParametroService();

    @GetMapping
    public ResponseEntity<List<Parametro>> listar()
            throws SQLException {

        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> actualizar(
            @PathVariable Long id,
            @RequestBody Map<String, String> body)
            throws SQLException {

        service.actualizar(id, body.get("valor"));

        return ResponseEntity.ok(
                Map.of("mensaje", "Parámetro actualizado.")
        );
    }
}
