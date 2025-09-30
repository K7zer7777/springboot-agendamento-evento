package com.seuescola.agendamentoeventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.seuescola.agendamentoeventos.model.Usuario;
import com.seuescola.agendamentoeventos.service.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    
    @GetMapping("/all")
    public List<Usuario> listar() {
        return service.listar();
    }

    
    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    
    @PostMapping
    public Usuario adicionar(@RequestBody Usuario usuario) {
        return service.adicionar(usuario);
    }

    
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
