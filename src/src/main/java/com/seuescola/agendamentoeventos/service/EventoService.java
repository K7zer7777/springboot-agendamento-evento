package com.seuescola.agendamentoeventos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.seuescola.agendamentoeventos.model.Evento;
import com.seuescola.agendamentoeventos.repository.EventoRepository;

@Service
public class EventoService {

    @Autowired
    private EventoRepository repository;

    public List<Evento> listar() {
        return repository.findAll();
    }
    
    public Evento buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public Evento adicionar(@RequestBody Evento evento) {
        return repository.save(evento);
    }
    
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
