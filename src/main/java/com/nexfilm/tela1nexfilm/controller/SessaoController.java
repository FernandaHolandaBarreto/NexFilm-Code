package com.nexfilm.tela1nexfilm.controller;

import com.nexfilm.tela1nexfilm.entities.Filme;
import com.nexfilm.tela1nexfilm.entities.Sessao;
import com.nexfilm.tela1nexfilm.repositories.FilmeRepository;
import com.nexfilm.tela1nexfilm.repositories.SessaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/sessao")
public class SessaoController {
    @Autowired
    private SessaoRepository repository;

    @GetMapping
    public List<Sessao> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public Sessao criar(@RequestBody Sessao nexfilm) {
        return repository.save(nexfilm);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }
}

