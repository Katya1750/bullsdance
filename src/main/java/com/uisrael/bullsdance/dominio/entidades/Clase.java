package com.uisrael.bullsdance.dominio.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Clase {

    private Integer idClase;
    private String nombreClase;
    private Nivel nivel;
    private String subdivision;
    private Profesor profesor;

}