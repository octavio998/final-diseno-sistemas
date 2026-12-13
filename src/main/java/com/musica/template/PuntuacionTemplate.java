package com.musica.template;

import com.musica.model.Usuario;
import com.musica.observer.ObservadorPuntaje;
import com.musica.service.UsuarioService;
import java.util.List;

/**
 * TEMA: Patrón Template Method (comportamiento) + patrón Observer (sujeto).
 *
 * TEMPLATE METHOD: la clase abstracta define el ESQUELETO de un algoritmo
 * en un método "plantilla" (puntuar) que fija el orden de los pasos:
 *   1) buscar al usuario
 *   2) guardar el puntaje            <- paso abstracto: cada hija lo implementa
 *   3) avisar a los observadores
 *   4) alFinalizar()                 <- "hook": paso opcional, vacío por defecto
 * Las clases hijas (canción y disco) solo completan los pasos que cambian.
 * El método plantilla es "final" para que nadie pueda alterar el orden.
 *
 * OBSERVER: esta clase hace de "sujeto": conoce la lista de observadores
 * y los notifica cuando alguien puntúa.
 */
public abstract class PuntuacionTemplate {

    private final UsuarioService usuarioService;

    // Observadores suscriptos. Spring inyecta todos los @Component que
    // implementan ObservadorPuntaje (suscripción automática).
    private final List<ObservadorPuntaje> observadores;

    protected PuntuacionTemplate(UsuarioService usuarioService, List<ObservadorPuntaje> observadores) {
        this.usuarioService = usuarioService;
        this.observadores = observadores;
    }

    // MÉTODO PLANTILLA: define los pasos y su orden (no se puede sobrescribir)
    public final void puntuar(Long usuarioId, Long itemId, double valor) {
        Usuario usuario = usuarioService.buscarPorId(usuarioId);   // paso 1
        String descripcion = guardar(usuario, itemId, valor);      // paso 2 (lo define la hija)
        notificarObservadores(usuario, descripcion, valor);        // paso 3
        alFinalizar(itemId);                                       // paso 4 (hook)
    }

    // Paso abstracto: cada hija guarda su tipo de puntaje.
    // Devuelve una descripción del ítem puntuado (para los observadores).
    protected abstract String guardar(Usuario usuario, Long itemId, double valor);

    // HOOK: método con implementación vacía. Las hijas PUEDEN sobrescribirlo
    // si quieren hacer algo extra, pero no están obligadas.
    protected void alFinalizar(Long itemId) {
    }

    // Avisa a cada observador suscripto
    private void notificarObservadores(Usuario usuario, String descripcion, double valor) {
        for (ObservadorPuntaje observador : observadores) {
            observador.alPuntuar(usuario, descripcion, valor);
        }
    }
}
