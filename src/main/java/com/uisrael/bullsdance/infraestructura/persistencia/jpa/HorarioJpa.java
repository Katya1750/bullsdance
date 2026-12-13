package com.uisrael.bullsdance.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "horario")
public class HorarioJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_horario")
    private Integer idHorario;

    @ManyToOne
    @JoinColumn(name = "id_clase")
    private ClaseJpa clase;

    @ManyToOne
    @JoinColumn(name = "id_profesor")
    private ProfesorJpa profesor;

    @ManyToOne
    @JoinColumn(name = "id_sala")
    private SalaJpa sala;

    @Column(name = "dia_semana")
    private Integer diaSemana;

    @Column(name = "hora_inicio")
    private LocalTime horaInicio;

    @Column(name = "hora_fin")
    private LocalTime horaFin;

    @Column(name = "duracion",
            insertable = false,
            updatable = false)
    private Integer duracion;

}