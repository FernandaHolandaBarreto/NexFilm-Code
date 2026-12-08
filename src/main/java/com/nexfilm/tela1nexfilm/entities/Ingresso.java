package com.nexfilm.tela1nexfilm.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ingresso {
    //ingresso//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nomeDoFilme;
    private String horarioDaSessao;
    private String tipoDoIngresso;
    private String pipocaOpicional;
    private String valorTotalPagamento;
    //ingresso//

    public Ingresso(){}


    public Ingresso(String nomeDoFilme, String horarioDaSessao, String tipoDoIngresso, String pipocaOpicional, String valorTotalPagamento) {
        this.nomeDoFilme = nomeDoFilme;
        this.horarioDaSessao = horarioDaSessao;
        this.tipoDoIngresso = tipoDoIngresso;
        this.pipocaOpicional = pipocaOpicional;
        this.valorTotalPagamento = valorTotalPagamento;
    }

    public Ingresso(int id, String nomeDoFilme, String horarioDaSessao, String tipoDoIngresso, String pipocaOpicional, String valorTotalPagamento) {
        this.id = id;
        this.nomeDoFilme = nomeDoFilme;
        this.horarioDaSessao = horarioDaSessao;
        this.tipoDoIngresso = tipoDoIngresso;
        this.pipocaOpicional = pipocaOpicional;
        this.valorTotalPagamento = valorTotalPagamento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeDoFilme() {
        return nomeDoFilme;
    }

    public void setNomeDoFilme(String nomeDoFilme) {
        this.nomeDoFilme = nomeDoFilme;
    }

    public String getHorarioDaSessao() {
        return horarioDaSessao;
    }

    public void setHorarioDaSessao(String horarioDaSessao) {
        this.horarioDaSessao = horarioDaSessao;
    }

    public String getTipoDoIngresso() {
        return tipoDoIngresso;
    }

    public void setTipoDoIngresso(String tipoDoIngresso) {
        this.tipoDoIngresso = tipoDoIngresso;
    }

    public String getPipocaOpicional() {
        return pipocaOpicional;
    }

    public void setPipocaOpicional(String pipocaOpicional) {
        this.pipocaOpicional = pipocaOpicional;
    }

    public String getValorTotalPagamento() {
        return valorTotalPagamento;
    }

    public void setValorTotalPagamento(String valorTotalPagamento) {
        this.valorTotalPagamento = valorTotalPagamento;
    }
}