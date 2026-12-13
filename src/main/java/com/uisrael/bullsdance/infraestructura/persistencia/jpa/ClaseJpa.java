package com.uisrael.bullsdance.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "clase")
public class ClaseJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_clase")
    private Integer idClase;

    @Column(name = "nombre_clase")
    private String nombreClase;

    @ManyToOne
    @JoinColumn(name = "id_nivel")
    private NivelJpa nivel;

    @Column(name = "subdivision")
    private String subdivision;

    @ManyToOne
    @JoinColumn(name = "id_profesor")
    private ProfesorJpa profesor;

}