package com.musica.observer;

import com.musica.model.Usuario;

/**
 * TEMA: Patrón Observer (comportamiento).
 *
 * Es la interfaz que implementan los "observadores": objetos que quieren
 * enterarse cada vez que alguien puntúa algo. El "sujeto" (el servicio de
 * puntuación) mantiene la lista de observadores y, cuando ocurre el
 * evento, los avisa a todos llamando a alPuntuar(). El sujeto no sabe qué
 * hace cada observador: solo los notifica.
 */
public interface ObservadorPuntaje {

    // Se llama cada vez que un usuario puntúa algo (una canción o un disco)
    void alPuntuar(Usuario usuario, String descripcionDelItem, double valor);
}
