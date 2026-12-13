package com.uisrael.bullsdance.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "estudiante_evento")
public class EstudianteEventoJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private EstudianteEventoId id;

    @ManyToOne
    @MapsId("idEstudiante")
    @JoinColumn(name = "id_estudiante")
    private EstudianteJpa estudiante;

    @ManyToOne
    @MapsId("idEvento")
    @JoinColumn(name = "id_evento")
    private EventoJpa evento;

}