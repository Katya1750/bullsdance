package com.uisrael.bullsdance.dominio.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorEvento {

    private Profesor profesor;
    private Evento evento;

}