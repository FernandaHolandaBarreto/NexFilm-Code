package com.nexfilm.tela1nexfilm.controller;

import com.nexfilm.tela1nexfilm.entities.Filme;
import com.nexfilm.tela1nexfilm.entities.Login;
import com.nexfilm.tela1nexfilm.repositories.FilmeRepository;
import com.nexfilm.tela1nexfilm.repositories.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/login")
public class LoginController {
    @Autowired
    private LoginRepository repository;

    @GetMapping
    public List<Login> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public Login criar(@RequestBody Login nexfilm) {
        return repository.save(nexfilm);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }
}


