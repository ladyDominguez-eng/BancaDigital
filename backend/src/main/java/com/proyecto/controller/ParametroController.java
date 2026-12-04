/*
 * QUÉ HACE: API para listar y modificar los parámetros del sistema.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */

package com.proyecto.controller;

import com.proyecto.model.Parametro;
import com.proyecto.service.ParametroService;

import java.sql.SQLException; // error que lanza la base de datos
import java.util.List; // lista de elementos
import java.util.Map; // pares clave-valor

import org.springframework.http.ResponseEntity; // Spring Web: respuesta con código HTTP y datos
import org.springframework.web.bind.annotation.*; // Spring Web: anotaciones para crear la API REST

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
