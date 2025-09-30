package com.seuescola.agendamentoeventos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.seuescola.agendamentoeventos.model.Evento;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
}
