package com.nexfilm.tela1nexfilm.controller;

import com.nexfilm.tela1nexfilm.entities.Assentos;
import com.nexfilm.tela1nexfilm.entities.Filme;
import com.nexfilm.tela1nexfilm.repositories.AssentosRepository;
import com.nexfilm.tela1nexfilm.repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/assentos")
public class AssentosController {

    @Autowired
    private AssentosRepository repository;

    @GetMapping
    public List<Assentos> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public Assentos criar(@RequestBody Assentos nexfilm) {
        return repository.save(nexfilm);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }
}

