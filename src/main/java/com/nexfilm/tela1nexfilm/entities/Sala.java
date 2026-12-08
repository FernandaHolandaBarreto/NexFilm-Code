package com.nexfilm.tela1nexfilm.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sala {
    //salas//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String salas;
    private int numeroDaSala;
    //salas//

    public Sala(){}


    public Sala(String salas, int numeroDaSala) {
        this.salas = salas;
        this.numeroDaSala = numeroDaSala;
    }

    public Sala(int id, String salas, int numeroDaSala) {
        this.id = id;
        this.salas = salas;
        this.numeroDaSala = numeroDaSala;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSalas() {
        return salas;
    }

    public void setSalas(String salas) {
        this.salas = salas;
    }

    public int getNumeroDaSala() {
        return numeroDaSala;
    }

    public void setNumeroDaSala(int numeroDaSala) {
        this.numeroDaSala = numeroDaSala;
    }
}