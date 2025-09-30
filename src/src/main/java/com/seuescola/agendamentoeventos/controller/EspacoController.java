package com.seuescola.agendamentoeventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.seuescola.agendamentoeventos.model.Espaco;
import com.seuescola.agendamentoeventos.service.EspacoService;

import java.util.List;

@RestController
@RequestMapping("/espaco")
public class EspacoController {

    @Autowired
    private EspacoService service;

    @GetMapping("/all")
    public List<Espaco> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Espaco buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Espaco adicionar(@RequestBody Espaco espaco) {
        return service.adicionar(espaco);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
