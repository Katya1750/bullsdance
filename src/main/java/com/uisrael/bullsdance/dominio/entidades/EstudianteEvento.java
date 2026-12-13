package com.uisrael.bullsdance.dominio.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteEvento {

    private Estudiante estudiante;
    private Evento evento;

}