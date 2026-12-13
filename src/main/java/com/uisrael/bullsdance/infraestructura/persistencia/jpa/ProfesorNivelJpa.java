package com.uisrael.bullsdance.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "profesor_nivel")
public class ProfesorNivelJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private ProfesorNivelId id;

    @ManyToOne
    @MapsId("idProfesor")
    @JoinColumn(name = "id_profesor")
    private ProfesorJpa profesor;

    @ManyToOne
    @MapsId("idNivel")
    @JoinColumn(name = "id_nivel")
    private NivelJpa nivel;

}