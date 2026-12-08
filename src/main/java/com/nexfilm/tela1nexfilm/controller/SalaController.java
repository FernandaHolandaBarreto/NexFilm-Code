package com.nexfilm.tela1nexfilm.controller;

import com.nexfilm.tela1nexfilm.entities.Filme;
import com.nexfilm.tela1nexfilm.entities.Ingresso;
import com.nexfilm.tela1nexfilm.entities.Sala;
import com.nexfilm.tela1nexfilm.repositories.FilmeRepository;
import com.nexfilm.tela1nexfilm.repositories.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/sala")
public class SalaController {
    @Autowired
    private SalaRepository repository;

    @GetMapping
    public List<Sala> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public Sala criar(@RequestBody Sala nexfilm) {
        return repository.save(nexfilm);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }
}

