package com.uisrael.bullsdance.dominio.entidades;

import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Horario {

    private Integer idHorario;
    private Clase clase;
    private Profesor profesor;
    private Sala sala;
    private Integer diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private Integer duracion;

}