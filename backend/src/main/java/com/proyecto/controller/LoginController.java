/*
 * QUÉ HACE: API de inicio y cierre de sesión: POST /api/login y POST /api/logout.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */
package com.proyecto.controller;

import jakarta.servlet.http.HttpServletRequest; // petición HTTP que llega
import java.util.Map; // pares clave-valor

import org.slf4j.Logger; // SLF4J: escribe mensajes en el log
import org.slf4j.LoggerFactory; // SLF4J: crea el logger
import org.springframework.http.HttpStatus; // Spring Web: códigos HTTP
import org.springframework.http.ResponseEntity; // Spring Web: respuesta con código HTTP y datos
import org.springframework.web.bind.annotation.PostMapping; // Spring Web: atiende POST (crear/enviar)
import org.springframework.web.bind.annotation.RequestBody; // Spring Web: lee el JSON recibido
import org.springframework.web.bind.annotation.RequestMapping; // Spring Web: ruta base
import org.springframework.web.bind.annotation.RestController; // Spring Web: la clase responde JSON

import com.proyecto.model.Usuario;
import com.proyecto.model.UsuarioRequest;
import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.GestorSesiones;
import com.proyecto.seguridad.Sesion;
import com.proyecto.service.UsuarioService;

// CORRECCIÓN: el archivo se llamaba loginController.java y la clase LoginController.
// Java exige que una clase pública esté en un archivo con el mismo nombre
// (distingue mayúsculas); por eso el proyecto no compilaba.
@RestController
@RequestMapping("/api")
public class LoginController {

    private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    // CORRECCIÓN: el valor era "suc cess" (con un espacio). El frontend lee el
    // campo "success" (services/auth.ts), así que la clave debe ser exacta.
    private static final String SUCCESS = "success";
    private static final String ERROR = "error";
    private static final String INVALID_CREDENTIALS = "Credenciales inválidas";
    private static final String ROLE = "rol";
    private static final String USERNAME = "username";
    private static final String TOKEN = "token";

    private final UsuarioService usuarioService;

    // Inyección por constructor
    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // LOGIN: 1) recibe el JSON, 2) pide al servicio validar, 3) responde 401 o crea el token
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestBody UsuarioRequest request) {

        log.info("Intento de inicio de sesión del usuario {}", request.getUsername());

        // Delega en la capa de negocio: el controlador no valida contraseñas
        Usuario usuario = usuarioService.autenticar(
                request.getUsername(),
                request.getPassword(),
                request.getRol()
        );

        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            SUCCESS, false,
                            ERROR, INVALID_CREDENTIALS
                    ));
        }

        // Credenciales correctas: se crea la sesión y su token
        String token = GestorSesiones.getInstancia().crear(
                new Sesion(
                        usuario.getId(),
                        usuario.getUsername(),
                        usuario.getRol()
                )
        );

        return ResponseEntity.ok(Map.of(
                SUCCESS, true,
                ROLE, usuario.getRol(),
                USERNAME, usuario.getUsername(),
                TOKEN, token
        ));
    }

    // LOGOUT: borra el token para que ya no sirva
    @PostMapping("/logout")
    public ResponseEntity<Map<String, Boolean>> logout(HttpServletRequest req) {

        GestorSesiones.getInstancia().cerrar(
                AuthInterceptor.extraerToken(req)
        );

        return ResponseEntity.ok(Map.of(SUCCESS, true));
    }
}
