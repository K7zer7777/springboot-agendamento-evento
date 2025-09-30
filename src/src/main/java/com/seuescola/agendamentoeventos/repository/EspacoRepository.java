package com.seuescola.agendamentoeventos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.seuescola.agendamentoeventos.model.Espaco;

@Repository
public interface EspacoRepository extends JpaRepository<Espaco, Long> {
}
