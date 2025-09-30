package com.seuescola.agendamentoeventos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.seuescola.agendamentoeventos.model.Usuario;
import com.seuescola.agendamentoeventos.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public List<Usuario> listar() {
        return repository.findAll();
    }
    
    public Usuario buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public Usuario adicionar(@RequestBody Usuario usuario) {
        return repository.save(usuario);
    }
    
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
