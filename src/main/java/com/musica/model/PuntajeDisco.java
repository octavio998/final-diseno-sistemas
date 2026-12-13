package com.musica.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Puntaje (0 a 5) que UN usuario le da a UN disco.
 * El promedio del disco se calcula con todos estos puntajes.
 */
@Entity
public class PuntajeDisco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Disco disco;

    private double valor;

    public PuntajeDisco() {
    }

    public PuntajeDisco(Usuario usuario, Disco disco, double valor) {
        this.usuario = usuario;
        this.disco = disco;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Disco getDisco() {
        return disco;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
