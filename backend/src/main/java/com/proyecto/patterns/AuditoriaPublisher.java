/*
 * QUÉ HACE: Avisa a todos los observadores cuando ocurre un evento que se debe auditar.
 * PATRÓN: Observer (sujeto) + Singleton
 * PARA QUÉ SIRVE: registrar acciones sin que los servicios sepan cómo ni dónde se guardan.
 */
package com.proyecto.patterns;

import java.util.ArrayList; // lista que puede crecer
import java.util.List; // lista de elementos

public class AuditoriaPublisher {

    // Singleton: una sola instancia para toda la aplicación
    private static final AuditoriaPublisher instancia =
            new AuditoriaPublisher();

    private final List<ObservadorAuditoria> observadores =
            new ArrayList<>();

    private AuditoriaPublisher() {
    agregarObservador(
        new AuditoriaObserver(
            new com.proyecto.dao.BitacoraDAO()
        )
    );
}

    public static AuditoriaPublisher getInstancia() {
        return instancia;
    }

    // Suscribe un nuevo observador
    public void agregarObservador(
            ObservadorAuditoria observador
    ) {
        observadores.add(observador);
    }

    // Avisa del evento a todos los observadores suscritos
    public void publicar(EventoAuditoria evento) {

        for (ObservadorAuditoria observador : observadores) {
            observador.actualizar(evento);
        }
    }
}