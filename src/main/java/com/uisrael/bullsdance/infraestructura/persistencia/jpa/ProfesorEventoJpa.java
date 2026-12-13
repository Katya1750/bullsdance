package com.uisrael.bullsdance.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "profesor_evento")
public class ProfesorEventoJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private ProfesorEventoId id;

    @ManyToOne
    @MapsId("idProfesor")
    @JoinColumn(name = "id_profesor")
    private ProfesorJpa profesor;

    @ManyToOne
    @MapsId("idEvento")
    @JoinColumn(name = "id_evento")
    private EventoJpa evento;

}