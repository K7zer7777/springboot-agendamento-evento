package com.seuescola.agendamentoeventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.seuescola.agendamentoeventos.model.Evento;
import com.seuescola.agendamentoeventos.service.EventoService;

import java.util.List;

@RestController
@RequestMapping("/evento")
public class EventoController {

    @Autowired
    private EventoService service;

    @GetMapping("/all")
    public List<Evento> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Evento buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Evento adicionar(@RequestBody Evento evento) {
        return service.adicionar(evento);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
