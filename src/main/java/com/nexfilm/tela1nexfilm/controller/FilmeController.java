package com.nexfilm.tela1nexfilm.controller;

import com.nexfilm.tela1nexfilm.entities.Filme;
import com.nexfilm.tela1nexfilm.repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/filmes")
public class FilmeController {

    @Autowired
    private FilmeRepository repository;

    @GetMapping
    public List<Filme> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public Filme criar(@RequestBody Filme nexfilm) {
        return repository.save(nexfilm);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }
}