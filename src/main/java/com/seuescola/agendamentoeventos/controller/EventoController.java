package com.seuescola.agendamentoeventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.seuescola.agendamentoeventos.EventoRepository;
import com.seuescola.agendamentoeventos.model.Evento;

import java.util.List;

@RestController
@RequestMapping("/eventos") // localhost:8080/eventos
public class EventoController {

    @Autowired
    private EventoRepository repository;

    
    @GetMapping
    public List<Evento> listar() {
        return repository.findAll();
    }

    
    @GetMapping("/{id}")
    public Evento buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    
    @PostMapping
    public Evento adicionar(@RequestBody Evento evento) {
        return repository.save(evento);
    }

    
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
