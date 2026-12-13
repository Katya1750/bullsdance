package com.uisrael.bullsdance.aplicacion.casosuso.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.EstudianteService;
import com.uisrael.bullsdance.dominio.entidades.Estudiante;
import com.uisrael.bullsdance.dominio.entidades.Nivel;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.*;
import com.uisrael.bullsdance.infraestructura.repositorios.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository repository;
    private final NivelRepository nivelRepository;

    @Override
    public List<Estudiante> listar() {
        List<Estudiante> estudiantes = new ArrayList<>();

        repository.findAll().forEach(e ->
            estudiantes.add(convertir(e))
        );

        return estudiantes;
    }

    @Override
    public Estudiante buscarPorId(Integer id) {
        return repository.findById(id)
                .map(this::convertir)
                .orElse(null);
    }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        EstudianteJpa entidad = new EstudianteJpa();

        entidad.setIdEstudiante(estudiante.getIdEstudiante());
        entidad.setCedula(estudiante.getCedula());
        entidad.setNombre(estudiante.getNombre());
        entidad.setTelefono(estudiante.getTelefono());
        entidad.setFechaNacimiento(estudiante.getFechaNacimiento());
        entidad.setFechaIngreso(estudiante.getFechaIngreso());
        entidad.setActivo(estudiante.getActivo());

        NivelJpa nivel = nivelRepository
                .findById(estudiante.getNivel().getIdNivel())
                .orElseThrow();

        entidad.setNivel(nivel);

        return convertir(repository.save(entidad));
    }

    @Override
    public void eliminar(Integer id) {
        EstudianteJpa e = repository.findById(id).orElse(null);

        if (e != null) {
            e.setActivo(false);
            repository.save(e);
        }
    }

    private Estudiante convertir(EstudianteJpa e) {

        Nivel nivel = new Nivel(
            e.getNivel().getIdNivel(),
            e.getNivel().getNombre()
        );

        return new Estudiante(
            e.getIdEstudiante(),
            e.getCedula(),
            e.getNombre(),
            e.getTelefono(),
            e.getFechaNacimiento(),
            nivel,
            e.getFechaIngreso(),
            e.getActivo()
        );
    }
}