/*
 * QUÉ HACE: Punto de arranque del backend: inicia Spring Boot y el servidor en el puerto 8080.
 */
package com.proyecto;

import org.springframework.boot.SpringApplication; // Spring Boot: arranca la aplicación
import org.springframework.boot.autoconfigure.SpringBootApplication; // Spring Boot: autoconfigura el proyecto

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

}
