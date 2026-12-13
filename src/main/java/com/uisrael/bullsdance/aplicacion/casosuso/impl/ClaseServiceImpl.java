package com.uisrael.bullsdance.aplicacion.casosuso.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.ClaseService;
import com.uisrael.bullsdance.dominio.entidades.*;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.*;
import com.uisrael.bullsdance.infraestructura.repositorios.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClaseServiceImpl implements ClaseService {

    private final ClaseRepository repository;
    private final NivelRepository nivelRepository;
    private final ProfesorRepository profesorRepository;

    @Override
    public List<Clase> listar() {
        List<Clase> clases = new ArrayList<>();

        repository.findAll().forEach(c ->
            clases.add(convertir(c))
        );

        return clases;
    }

    @Override
    public Clase buscarPorId(Integer id) {
        return repository.findById(id)
                .map(this::convertir)
                .orElse(null);
    }

    @Override
    public Clase guardar(Clase clase) {
        ClaseJpa entidad = new ClaseJpa();

        entidad.setIdClase(clase.getIdClase());
        entidad.setNombreClase(clase.getNombreClase());
        entidad.setSubdivision(clase.getSubdivision());

        NivelJpa nivel = nivelRepository
                .findById(clase.getNivel().getIdNivel())
                .orElseThrow();

        ProfesorJpa profesor = profesorRepository
                .findById(clase.getProfesor().getIdProfesor())
                .orElseThrow();

        entidad.setNivel(nivel);
        entidad.setProfesor(profesor);

        return convertir(repository.save(entidad));
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    private Clase convertir(ClaseJpa c) {

        Nivel nivel = new Nivel(
            c.getNivel().getIdNivel(),
            c.getNivel().getNombre()
        );

        Profesor profesor = new Profesor(
            c.getProfesor().getIdProfesor(),
            c.getProfesor().getNombre(),
            c.getProfesor().getTelefono(),
            c.getProfesor().getActivo()
        );

        return new Clase(
            c.getIdClase(),
            c.getNombreClase(),
            nivel,
            c.getSubdivision(),
            profesor
        );
    }
}