package com.seuescola.agendamentoeventos.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import org.springframework.ui.Model;

import com.seuescola.agendamentoeventos.service.EventoService;

@Controller
public class EventoViewController {

    @Autowired
    private EventoService service;

    @GetMapping("/eventos")
    public String renderizarTabelaEventos(Model model) {

        model.addAttribute("eventos", service.listar());
        return "eventos";
    }

}
