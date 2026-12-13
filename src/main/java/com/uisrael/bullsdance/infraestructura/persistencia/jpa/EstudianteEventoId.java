package com.uisrael.bullsdance.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class EstudianteEventoId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "id_estudiante")
    private Integer idEstudiante;

    @Column(name = "id_evento")
    private Integer idEvento;

}