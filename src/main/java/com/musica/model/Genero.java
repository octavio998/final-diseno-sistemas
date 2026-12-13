package com.musica.model;

/**
 * TEMA: Modelado estático básico (enumeración).
 *
 * Un enum es un conjunto fijo de valores posibles. Lo usamos para el género
 * musical, así no se puede cargar un género inventado ("Rokc", por ejemplo).
 */
public enum Genero {
    JAZZ,
    BLUES,
    ROCK,
    ELECTRONICA,
    CLASICA,
    TANGO
}
