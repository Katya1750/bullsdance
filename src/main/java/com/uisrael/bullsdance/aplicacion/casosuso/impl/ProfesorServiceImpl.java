package com.uisrael.bullsdance.aplicacion.casosuso.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.ProfesorService;
import com.uisrael.bullsdance.dominio.entidades.Profesor;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.ProfesorJpa;
import com.uisrael.bullsdance.infraestructura.repositorios.ProfesorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfesorServiceImpl implements ProfesorService {

    private final ProfesorRepository repository;

    @Override
    public List<Profesor> listar() {
        List<Profesor> profesores = new ArrayList<>();

        repository.findAll().forEach(p ->
            profesores.add(new Profesor(
                p.getIdProfesor(),
                p.getNombre(),
                p.getTelefono(),
                p.getActivo()
            ))
        );

        return profesores;
    }

    @Override
    public Profesor buscarPorId(Integer id) {
        ProfesorJpa p = repository.findById(id).orElse(null);

        if (p == null) {
            return null;
        }

        return new Profesor(
            p.getIdProfesor(),
            p.getNombre(),
            p.getTelefono(),
            p.getActivo()
        );
    }

    @Override
    public Profesor guardar(Profesor profesor) {
        ProfesorJpa entidad = new ProfesorJpa();

        entidad.setIdProfesor(profesor.getIdProfesor());
        entidad.setNombre(profesor.getNombre());
        entidad.setTelefono(profesor.getTelefono());
        entidad.setActivo(profesor.getActivo());

        ProfesorJpa p = repository.save(entidad);

        return new Profesor(
            p.getIdProfesor(),
            p.getNombre(),
            p.getTelefono(),
            p.getActivo()
        );
    }

    @Override
    public void eliminar(Integer id) {
        ProfesorJpa p = repository.findById(id).orElse(null);

        if (p != null) {
            p.setActivo(false);
            repository.save(p);
        }
    }
}