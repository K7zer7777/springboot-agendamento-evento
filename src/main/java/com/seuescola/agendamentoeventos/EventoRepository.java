package com.seuescola.agendamentoeventos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.seuescola.agendamentoeventos.model.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}
