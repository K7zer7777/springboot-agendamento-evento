package com.seuescola.agendamentoeventos.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_evento", referencedColumnName = "id")
    private Evento evento;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_espaco", referencedColumnName = "id")
    private Espaco espaco;

    private LocalDate data;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFim;

    private ReservaStatusTipo status;
}
