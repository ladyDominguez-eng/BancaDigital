/*
 * QUÉ HACE: API del administrador para listar, crear usuarios, registrar clientes y cambiar rol o estado.
 * PATRÓN: Controlador (GRASP / MVC)
 * PARA QUÉ SIRVE: recibe la petición HTTP y delega, así la lógica no queda mezclada con la web.
 */
package com.proyecto.controller;

import com.proyecto.model.ClienteRegistrado;
import com.proyecto.model.RegistrarClienteRequest;
import com.proyecto.model.Usuario;
import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.Sesion;
import com.proyecto.service.RegistroClienteService;
import com.proyecto.service.UsuarioService;
import com.proyecto.model.CrearUsuarioRequest;
import java.sql.SQLException; // error que lanza la base de datos
import org.springframework.web.bind.annotation.RequestAttribute; // Spring Web: recibe la sesión puesta por el interceptor
import org.springframework.web.bind.annotation.GetMapping; // Spring Web: atiende GET (leer)
import org.springframework.web.bind.annotation.PostMapping; // Spring Web: atiende POST (crear/enviar)
import org.springframework.web.bind.annotation.PutMapping; // Spring Web: atiende PUT (modificar)
import org.springframework.web.bind.annotation.RequestBody; // Spring Web: lee el JSON recibido
import org.springframework.web.bind.annotation.RequestMapping; // Spring Web: ruta base
import org.springframework.web.bind.annotation.RestController; // Spring Web: la clase responde JSON
import org.springframework.web.bind.annotation.PathVariable; // Spring Web: lee un dato dentro de la ruta

import java.util.List; // lista de elementos
import java.util.Map; // pares clave-valor

@RestController // Indica que esta clase es un controlador REST (devuelve JSON)
@RequestMapping("/api/usuarios") // Define la ruta base para todas las peticiones de usuarios
// CORS: ya no se declara aquí, lo aplica CorsConfig a toda la API
public class UsuarioController {

    // GRASP Controlador: solo coordina; la lógica y el acceso a datos
    // van en el Service. Antes este controlador también recibía el DAO y
    // lo usaba directamente, saltándose la capa de negocio.
    private final UsuarioService usuarioService;
    private final RegistroClienteService registroClienteService;

    public UsuarioController(UsuarioService usuarioService,
            RegistroClienteService registroClienteService) {
        this.usuarioService = usuarioService;
        this.registroClienteService = registroClienteService;
    }

    // ------------------- MÉTODOS DEL CONTROLADOR -------------------

    @GetMapping // Maneja peticiones GET a /api/usuarios
    public List<Usuario> listar() {
        // Devuelve una lista con todos los usuarios registrados en la base de datos
        return usuarioService.listarUsuarios();
    }

    @PostMapping // Maneja peticiones POST a /api/usuarios
    public Usuario crear(
        @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
        @RequestBody CrearUsuarioRequest datos
    ) {
        // Recibe los datos del nuevo usuario desde el frontend (JSON)
        // Llama al servicio para crear el usuario con username, password y rol;
        // la sesión dice qué administrador lo hizo (para la auditoría)
        return usuarioService.crearUsuario(
            sesion.usuarioId(),
            datos.getUsername(),
            datos.getPassword(),
            datos.getRol()
        );
    }

    // Alta de un cliente completo: usuario + datos personales + primera cuenta
    @PostMapping("/clientes")
    public ClienteRegistrado registrarCliente(
        @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
        @RequestBody RegistrarClienteRequest datos
    ) throws SQLException {
        return registroClienteService.registrar(sesion.usuarioId(), datos);
    }

    @PutMapping("/{id}/rol")
    public Usuario cambiarRol(
        @RequestAttribute(AuthInterceptor.ATRIBUTO_SESION) Sesion sesion,
        @PathVariable Long id,
        @RequestBody Map<String, String> datos
    ) {
        return usuarioService.cambiarRol(sesion.usuarioId(), id, datos.get("rol"));
    }

    @PutMapping("/{id}/estado") // Maneja peticiones PUT a /api/usuarios/{id}/estado
    public boolean cambiarEstado(
        @PathVariable Long id, // Obtiene el ID del usuario desde la URL
        @RequestBody Map<String, Boolean> datos // Recibe el nuevo estado (activo/inactivo) en formato JSON
    ) {
        // Llama al servicio para cambiar el estado del usuario según el ID
        return usuarioService.cambiarEstado(
            id,
            datos.get("activo")
        );
    }
}
