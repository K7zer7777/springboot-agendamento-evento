package com.seuescola.agendamentoeventos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.seuescola.agendamentoeventos.model.Espaco;
import com.seuescola.agendamentoeventos.repository.EspacoRepository;

@Service
public class EspacoService {

    @Autowired
    private EspacoRepository repository;

    public List<Espaco> listar() {
        return repository.findAll();
    }

    public Espaco buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    public Espaco adicionar(@RequestBody Espaco espaco) {
        return repository.save(espaco);
    }

    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
