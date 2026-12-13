package com.uisrael.bullsdance.dominio.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Profesor {

    private Integer idProfesor;
    private String nombre;
    private String telefono;
    private Boolean activo;

}