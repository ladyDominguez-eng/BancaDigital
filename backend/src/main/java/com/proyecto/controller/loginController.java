package com.proyecto.controller;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.model.Usuario;
import com.proyecto.model.UsuarioRequest;
import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.GestorSesiones;
import com.proyecto.seguridad.Sesion;
import com.proyecto.service.UsuarioService;

@RestController
@RequestMapping("/api")
public class LoginController {

    private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    private static final String SUCCESS = "suc cess";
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

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestBody UsuarioRequest request) {

        log.info("Intento de inicio de sesión del usuario {}", request.getUsername());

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

    @PostMapping("/logout")
    public ResponseEntity<Map<String, Boolean>> logout(HttpServletRequest req) {

        GestorSesiones.getInstancia().cerrar(
                AuthInterceptor.extraerToken(req)
        );

        return ResponseEntity.ok(Map.of(SUCCESS, true));
    }
}
