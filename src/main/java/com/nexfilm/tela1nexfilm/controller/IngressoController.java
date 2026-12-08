package com.nexfilm.tela1nexfilm.controller;

import com.nexfilm.tela1nexfilm.entities.Filme;
import com.nexfilm.tela1nexfilm.entities.Ingresso;
import com.nexfilm.tela1nexfilm.repositories.FilmeRepository;
import com.nexfilm.tela1nexfilm.repositories.IngressoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/ingresso")
public class IngressoController {

    @Autowired
    private IngressoRepository repository;

    @GetMapping
    public List<Ingresso> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public Ingresso criar(@RequestBody Ingresso nexfilm) {
        return repository.save(nexfilm);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }
}

