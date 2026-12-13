package com.musica.model;

import jakarta.persistence.Column;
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
import java.time.Period;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * TEMA: Modelado estático (atributos múltiples y asociaciones) + JPA.
 *
 * Un Artista tiene géneros, país de origen, fecha de nacimiento, fecha de
 * fallecimiento (solo si falleció), instrumentos, biografía y los discos
 * que grabó.
 */
@Entity
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    // Géneros que implementa (plural)
    @NotNull(message = "Los géneros son obligatorios")
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Genero> generos = new HashSet<>();

    @NotBlank(message = "El país de origen es obligatorio")
    private String paisOrigen;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    // Puede ser null: solo tiene valor si el artista falleció
    private LocalDate fechaFallecimiento;

    // Instrumentos que toca (plural): lista de textos simples
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> instrumentos = new ArrayList<>();

    @Column(length = 2000)
    private String biografia;

    // Discos que grabó. Este es el lado "dueño" de la relación muchos-a-muchos.
    @NotNull(message = "Los discos no pueden ser null")
    @ManyToMany
    private List<Disco> discos = new ArrayList<>();

    public Artista() {
    }

    // Edad calculada. No es una columna: se obtiene de las fechas.
    // Si el artista falleció se calcula hasta esa fecha; si no, hasta hoy.
    // (Con JPA configurado sobre los campos, este getter no se guarda en la base,
    // pero sí aparece como "edad" en el JSON de respuesta.)
    public int getEdad() {
        LocalDate hasta = (fechaFallecimiento != null) ? fechaFallecimiento : LocalDate.now();
        return Period.between(fechaNacimiento, hasta).getYears();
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

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaFallecimiento() {
        return fechaFallecimiento;
    }

    public void setFechaFallecimiento(LocalDate fechaFallecimiento) {
        this.fechaFallecimiento = fechaFallecimiento;
    }

    public List<String> getInstrumentos() {
        return instrumentos;
    }

    public void setInstrumentos(List<String> instrumentos) {
        this.instrumentos = instrumentos;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public List<Disco> getDiscos() {
        return discos;
    }

    public void setDiscos(List<Disco> discos) {
        this.discos = discos;
    }
}
