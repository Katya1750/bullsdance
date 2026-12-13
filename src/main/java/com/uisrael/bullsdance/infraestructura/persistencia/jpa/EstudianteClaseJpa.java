package com.uisrael.bullsdance.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "estudiante_clase")
public class EstudianteClaseJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private EstudianteClaseId id;

    @ManyToOne
    @MapsId("idEstudiante")
    @JoinColumn(name = "id_estudiante")
    private EstudianteJpa estudiante;

    @ManyToOne
    @MapsId("idClase")
    @JoinColumn(name = "id_clase")
    private ClaseJpa clase;

    @Column(name = "fecha_inscripcion")
    private LocalDate fechaInscripcion;

}