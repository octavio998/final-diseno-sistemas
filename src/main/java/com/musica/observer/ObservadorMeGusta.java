package com.musica.observer;

import com.musica.config.Configuracion;
import com.musica.model.Usuario;
import org.springframework.stereotype.Component;

/**
 * Observador concreto: avisa por consola cuando un puntaje alcanza el
 * umbral de "me gusta" (usa el Singleton Configuracion para saber cuál es).
 *
 * Al ser un @Component, Spring lo registra solo en la lista de observadores.
 */
@Component
public class ObservadorMeGusta implements ObservadorPuntaje {

    @Override
    public void alPuntuar(Usuario usuario, String descripcionDelItem, double valor) {
        double umbral = Configuracion.getInstancia().getUmbralMeGusta();
        if (valor >= umbral) {
            System.out.println("[Observer] A " + usuario.getNombre()
                    + " le gusta " + descripcionDelItem + " (puntaje " + valor + ")");
        }
    }
}
