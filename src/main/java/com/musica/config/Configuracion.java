package com.musica.config;

/**
 * TEMA: Patrón Singleton (creacional).
 *
 * Garantiza que exista UNA SOLA instancia de la clase en toda la aplicación
 * y da un punto de acceso global a ella. Cómo se logra:
 *   1) El constructor es privado: nadie puede hacer "new Configuracion()".
 *   2) La única instancia se guarda en un atributo estático.
 *   3) getInstancia() devuelve siempre esa misma instancia.
 *
 * Acá guarda un dato de configuración compartido: el puntaje mínimo desde
 * el cual se considera que una canción "le gusta" al usuario (3.5).
 */
public class Configuracion {

    // La única instancia (se crea una sola vez, al cargar la clase)
    private static final Configuracion INSTANCIA = new Configuracion();

    // Una canción "le gusta" si fue puntuada con este valor o más
    private final double umbralMeGusta = 3.5;

    // Constructor privado: impide crear otras instancias desde afuera
    private Configuracion() {
    }

    // Punto de acceso global a la instancia única
    public static Configuracion getInstancia() {
        return INSTANCIA;
    }

    public double getUmbralMeGusta() {
        return umbralMeGusta;
    }
}
