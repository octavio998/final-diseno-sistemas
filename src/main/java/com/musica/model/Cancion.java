package com.musica.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * TEMA: Modelado estático básico + Persistencia con JPA.
 *
 * Clase de dominio "Cancion". Con @Entity le decimos a JPA que cada objeto
 * de esta clase es una fila de la tabla CANCION en la base H2.
 */
@Entity
public class Cancion {

    // Clave primaria, la base de datos la genera sola (autoincremental)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TEMA: Validación de datos de entrada. No puede venir vacío.
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    // La letra puede ser larga, por eso se define una columna de mayor tamaño
    @NotBlank(message = "La letra es obligatoria")
    @Column(length = 5000)
    private String letra;

    // Se guarda el nombre del enum como texto (ROCK, JAZZ...) en la base
    @NotNull(message = "El género es obligatorio")
    @Enumerated(EnumType.STRING)
    private Genero genero;

    // JPA necesita un constructor vacío
    public Cancion() {
    }

    public Cancion(String nombre, String letra, Genero genero) {
        this.nombre = nombre;
        this.letra = letra;
        this.genero = genero;
    }

    // Getters y setters: permiten leer y modificar los atributos privados
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
