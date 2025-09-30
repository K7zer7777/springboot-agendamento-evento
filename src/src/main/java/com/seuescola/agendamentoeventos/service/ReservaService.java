package com.seuescola.agendamentoeventos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.seuescola.agendamentoeventos.model.Reserva;
import com.seuescola.agendamentoeventos.repository.ReservaRepository;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository repository;

    public List<Reserva> listar() {
        return repository.findAll();
    }
    
    public Reserva buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public Reserva adicionar(@RequestBody Reserva reserva) {
        return repository.save(reserva);
    }
    
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
