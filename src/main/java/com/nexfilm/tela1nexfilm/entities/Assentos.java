package com.nexfilm.tela1nexfilm.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Assentos {
    //assentos/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String numeroDoAssento;
    private String fileiraDoAssento;
    //assentos/

    public Assentos(){}

    public Assentos(String fileiraDoAssento, String numeroDoAssento, int id) {
        this.fileiraDoAssento = fileiraDoAssento;
        this.numeroDoAssento = numeroDoAssento;
        this.id = id;
    }

    public Assentos(String numeroDoAssento, String fileiraDoAssento) {
        this.numeroDoAssento = numeroDoAssento;
        this.fileiraDoAssento = fileiraDoAssento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumeroDoAssento() {
        return numeroDoAssento;
    }

    public void setNumeroDoAssento(String numeroDoAssento) {
        this.numeroDoAssento = numeroDoAssento;
    }

    public String getFileiraDoAssento() {
        return fileiraDoAssento;
    }

    public void setFileiraDoAssento(String fileiraDoAssento) {
        this.fileiraDoAssento = fileiraDoAssento;
    }
}