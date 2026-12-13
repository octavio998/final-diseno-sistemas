package com.musica.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * TEMA: Modelado estático (asociaciones muchos-a-uno) + JPA.
 *
 * Puntaje (0 a 5) que UN usuario le da a UNA canción.
 * @ManyToOne: muchos puntajes pueden apuntar al mismo usuario o a la misma canción.
 */
@Entity
public class PuntajeCancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Cancion cancion;

    private double valor;

    public PuntajeCancion() {
    }

    public PuntajeCancion(Usuario usuario, Cancion cancion, double valor) {
        this.usuario = usuario;
        this.cancion = cancion;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Cancion getCancion() {
        return cancion;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
