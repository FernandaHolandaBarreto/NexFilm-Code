package com.nexfilm.tela1nexfilm.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Filme {
    //Filme//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String filme;
    private String classificacaoFilme;
    private String descricaofilme;
    private String generoFilme;
    private String duracaoFilme;
    private String prevendaFilme;
    //Filme//

    public Filme(){}

    public Filme(String filme, String classificacaoFilme, String descricaofilme, String generoFilme, String duracaoFilme, String prevendaFilme) {
        this.filme = filme;
        this.classificacaoFilme = classificacaoFilme;
        this.descricaofilme = descricaofilme;
        this.generoFilme = generoFilme;
        this.duracaoFilme = duracaoFilme;
        this.prevendaFilme = prevendaFilme;
    }

    public Filme(int id, String filme, String classificacaoFilme, String descricaofilme, String generoFilme, String duracaoFilme, String prevendaFilme) {
        this.id = id;
        this.filme = filme;
        this.classificacaoFilme = classificacaoFilme;
        this.descricaofilme = descricaofilme;
        this.generoFilme = generoFilme;
        this.duracaoFilme = duracaoFilme;
        this.prevendaFilme = prevendaFilme;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getDuracaoFilme() {
        return duracaoFilme;
    }

    public void setDuracaoFilme(String duracaoFilme) {
        this.duracaoFilme = duracaoFilme;
    }

    public String getPrevendaFilme() {
        return prevendaFilme;
    }

    public void setPrevendaFilme(String prevendaFilme) {
        this.prevendaFilme = prevendaFilme;
    }
}
