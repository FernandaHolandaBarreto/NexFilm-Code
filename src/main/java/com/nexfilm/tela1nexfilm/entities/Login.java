package com.nexfilm.tela1nexfilm.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Login {

    // login //
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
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

    public Login(){}

    public Login(String usuario, int cpf, int ddd, int celular, String email, String senha, String mesaniversario, int diaaniversario, int cep) {
        this.usuario = usuario;
        this.cpf = cpf;
        this.ddd = ddd;
        this.celular = celular;
        this.email = email;
        this.senha = senha;
        this.mesaniversario = mesaniversario;
        this.diaaniversario = diaaniversario;
        this.cep = cep;
    }

    public Login(int id, String usuario, int cpf, int ddd, int celular, String email, String senha, String mesaniversario, int diaaniversario, int cep) {
        this.id = id;
        this.usuario = usuario;
        this.cpf = cpf;
        this.ddd = ddd;
        this.celular = celular;
        this.email = email;
        this.senha = senha;
        this.mesaniversario = mesaniversario;
        this.diaaniversario = diaaniversario;
        this.cep = cep;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
}