package com.uisrael.bullsdance.dominio.entidades;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Evento {

    private Integer idEvento;
    private String nombreEvento;
    private String tipo;
    private LocalDate fecha;
    private LocalTime hora;
    private String lugar;

}