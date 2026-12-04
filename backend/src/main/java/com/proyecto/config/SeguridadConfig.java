/*
 * QUÉ HACE: Activa el filtro de seguridad (AuthInterceptor) en todas las rutas /api/**.
 */
package com.proyecto.config;

import com.proyecto.seguridad.AuthInterceptor;
import com.proyecto.seguridad.GestorSesiones;
import org.springframework.context.annotation.Configuration; // Spring: clase de configuración
import org.springframework.web.servlet.config.annotation.InterceptorRegistry; // Spring MVC: registra interceptores
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer; // Spring MVC: personaliza la configuración web

/** Activa el AuthInterceptor sobre toda la API. */
@Configuration
public class SeguridadConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new AuthInterceptor(GestorSesiones.getInstancia()))
                .addPathPatterns("/api/**");
    }
}
