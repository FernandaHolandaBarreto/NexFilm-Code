package com.nexfilm.tela1nexfilm.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sessao {
    //sessões//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String sessaonormal;
    private String horario;

    public Sessao(){}

    public Sessao(String sessaonormal, String horario) {
        this.sessaonormal = sessaonormal;
        this.horario = horario;
    }

    public Sessao(int id, String sessaonormal, String horario) {
        this.id = id;
        this.sessaonormal = sessaonormal;
        this.horario = horario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSessaonormal() {
        return sessaonormal;
    }

    public void setSessaonormal(String sessaonormal) {
        this.sessaonormal = sessaonormal;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }
}