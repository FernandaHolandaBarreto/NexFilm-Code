package com.nexfilm.tela1nexfilm.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class NexFilmTela1 {

    // login //
    private String usuario;
    private int cpf;
    private int ddd;
    private int celular;
    private String email;
    private String senha;
    private String mesaniversario;
    private int diaaniversario;
    private int cep;
    // login //

    //Filme//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    private String filme;
    private String classificacaoFilme;
    private String descricaofilme;
    private String generoFilme;
    private int duracaoFilme;
    private String prevendaFilme;
    //Filme//

    //sessões//
    private String sessoes;
    //sessões//

    //salas//
    private String salas;
    private int numeroDaSala;
    //salas//

    //assentos/
    private String assentos;
    //assentos/

    //ingresso//
    private String ingresso;
    //ingresso//

    public NexFilmTela1 (){}



    public NexFilmTela1(String usuario, int cpf, int ddd, int celular, String email, String senha, String mesaniversario, int diaaniversario, int cep,String filme, String classificacaoFilme, String descricaofilme, String generoFilme, int duracaoFilme, String prevendaFilme, String sessoes, String salas, int numeroDaSala, String assentos, String ingresso) {
        this.usuario = usuario;
        this.cpf = cpf;
        this.ddd = ddd;
        this.celular = celular;
        this.email = email;
        this.senha = senha;
        this.mesaniversario = mesaniversario;
        this.diaaniversario = diaaniversario;
        this.cep = cep;
        this.filme = filme;
        this.classificacaoFilme = classificacaoFilme;
        this.descricaofilme = descricaofilme;
        this.generoFilme = generoFilme;
        this.duracaoFilme = duracaoFilme;
        this.prevendaFilme = prevendaFilme;
        this.sessoes = sessoes;
        this.salas = salas;
        this.numeroDaSala = numeroDaSala;
        this.assentos = assentos;
        this.ingresso = ingresso;
    }



    public NexFilmTela1(String usuario, int cpf, int ddd, int celular, String email, String senha, String mesaniversario, int diaaniversario, int cep, String id, String filme, String classificacaoFilme, String descricaofilme, String generoFilme, int duracaoFilme, String prevendaFilme, String sessoes, String salas, int numeroDaSala, String assentos, String ingresso) {
        this.usuario = usuario;
        this.cpf = cpf;
        this.ddd = ddd;
        this.celular = celular;
        this.email = email;
        this.senha = senha;
        this.mesaniversario = mesaniversario;
        this.diaaniversario = diaaniversario;
        this.cep = cep;
        this.id = id;
        this.filme = filme;
        this.classificacaoFilme = classificacaoFilme;
        this.descricaofilme = descricaofilme;
        this.generoFilme = generoFilme;
        this.duracaoFilme = duracaoFilme;
        this.prevendaFilme = prevendaFilme;
        this.sessoes = sessoes;
        this.salas = salas;
        this.numeroDaSala = numeroDaSala;
        this.assentos = assentos;
        this.ingresso = ingresso;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getCpf() {
        return cpf;
    }

    public void setCpf(int cpf) {
        this.cpf = cpf;
    }

    public int getDdd() {
        return ddd;
    }

    public void setDdd(int ddd) {
        this.ddd = ddd;
    }

    public int getCelular() {
        return celular;
    }

    public void setCelular(int celular) {
        this.celular = celular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getMesaniversario() {
        return mesaniversario;
    }

    public void setMesaniversario(String mesaniversario) {
        this.mesaniversario = mesaniversario;
    }

    public int getDiaaniversario() {
        return diaaniversario;
    }

    public void setDiaaniversario(int diaaniversario) {
        this.diaaniversario = diaaniversario;
    }

    public int getCep() {
        return cep;
    }

    public void setCep(int cep) {
        this.cep = cep;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFilme() {
        return filme;
    }

    public void setFilme(String filme) {
        this.filme = filme;
    }

    public String getClassificacaoFilme() {
        return classificacaoFilme;
    }

    public void setClassificacaoFilme(String classificacaoFilme) {
        this.classificacaoFilme = classificacaoFilme;
    }

    public String getDescricaofilme() {
        return descricaofilme;
    }

    public void setDescricaofilme(String descricaofilme) {
        this.descricaofilme = descricaofilme;
    }

    public String getGeneroFilme() {
        return generoFilme;
    }

    public void setGeneroFilme(String generoFilme) {
        this.generoFilme = generoFilme;
    }

    public int getDuracaoFilme() {
        return duracaoFilme;
    }

    public void setDuracaoFilme(int duracaoFilme) {
        this.duracaoFilme = duracaoFilme;
    }

    public String getPrevendaFilme() {
        return prevendaFilme;
    }

    public void setPrevendaFilme(String prevendaFilme) {
        this.prevendaFilme = prevendaFilme;
    }

    public String getSessoes() {
        return sessoes;
    }

    public void setSessoes(String sessoes) {
        this.sessoes = sessoes;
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

    public String getAssentos() {
        return assentos;
    }

    public void setAssentos(String assentos) {
        this.assentos = assentos;
    }

    public String getIngresso() {
        return ingresso;
    }

    public void setIngresso(String ingresso) {
        this.ingresso = ingresso;
    }
}
