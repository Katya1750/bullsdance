package com.uisrael.bullsdance.dominio.entidades;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteClase {

    private Estudiante estudiante;
    private Clase clase;
    private LocalDate fechaInscripcion;

}