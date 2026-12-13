package com.musica.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * TEMA: Modelado estático (asociaciones) + Persistencia con JPA.
 *
 * Un Disco (lo mismo que "Álbum" en las pautas) tiene nombre, géneros,
 * fecha de lanzamiento y las canciones que lo componen.
 */
@Entity
public class Disco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    // Un disco puede tener varios géneros. @ElementCollection guarda una lista
    // de valores simples (enums) en una tabla auxiliar.
    @NotNull(message = "Los géneros son obligatorios")
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Genero> generos = new HashSet<>();

    @NotNull(message = "La fecha de lanzamiento es obligatoria")
    private LocalDate fechaLanzamiento;

    // Asociación muchos-a-muchos: un disco tiene varias canciones y una
    // canción podría estar en varios discos. JPA crea la tabla intermedia.
    @NotNull(message = "Las canciones no pueden ser null")
    @ManyToMany
    private List<Cancion> canciones = new ArrayList<>();

    // Lado inverso de la relación Artista <-> Disco (el dueño es Artista.discos).
    // TEMA: @JsonIgnore evita la referencia circular al convertir a JSON:
    // Artista -> discos -> artistas -> discos -> ... (bucle infinito).
    @ManyToMany(mappedBy = "discos")
    @JsonIgnore
    private List<Artista> artistas = new ArrayList<>();

    public Disco() {
    }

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

    public Set<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(Set<Genero> generos) {
        this.generos = generos;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public List<Cancion> getCanciones() {
        return canciones;
    }

    public void setCanciones(List<Cancion> canciones) {
        this.canciones = canciones;
    }

    public List<Artista> getArtistas() {
        return artistas;
    }

    public void setArtistas(List<Artista> artistas) {
        this.artistas = artistas;
    }
}
