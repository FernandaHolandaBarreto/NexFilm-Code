package com.nexfilm.tela1nexfilm.controller;

import com.nexfilm.tela1nexfilm.entities.NexFilmTela1;
import com.nexfilm.tela1nexfilm.repositories.NexFilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nexfilm")
public class NexFilmController {

    @Autowired
    private NexFilmRepository repository;

    @GetMapping
    public List<NexFilmTela1> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public NexFilmTela1 criar(@RequestBody NexFilmTela1 nexfilm) {
        return repository.save(nexfilm);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }
}