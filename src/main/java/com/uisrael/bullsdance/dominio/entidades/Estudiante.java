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
public class Estudiante {

    private Integer idEstudiante;
    private String cedula;
    private String nombre;
    private String telefono;
    private LocalDate fechaNacimiento;
    private Nivel nivel;
    private LocalDate fechaIngreso;
    private Boolean activo;

}