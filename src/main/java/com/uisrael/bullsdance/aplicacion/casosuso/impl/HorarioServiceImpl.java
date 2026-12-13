package com.uisrael.bullsdance.aplicacion.casosuso.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.HorarioService;
import com.uisrael.bullsdance.dominio.entidades.*;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.*;
import com.uisrael.bullsdance.infraestructura.repositorios.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HorarioServiceImpl implements HorarioService {

    private final HorarioRepository repository;
    private final ClaseRepository claseRepository;
    private final ProfesorRepository profesorRepository;
    private final SalaRepository salaRepository;

    @Override
    public List<Horario> listar() {
        List<Horario> horarios = new ArrayList<>();

        repository.findAll().forEach(h ->
            horarios.add(convertir(h))
        );

        return horarios;
    }

    @Override
    public Horario buscarPorId(Integer id) {
        return repository.findById(id)
                .map(this::convertir)
                .orElse(null);
    }

    @Override
    public Horario guardar(Horario horario) {

        HorarioJpa entidad = new HorarioJpa();

        entidad.setIdHorario(horario.getIdHorario());
        entidad.setDiaSemana(horario.getDiaSemana());
        entidad.setHoraInicio(horario.getHoraInicio());
        entidad.setHoraFin(horario.getHoraFin());

        ClaseJpa clase = claseRepository
                .findById(horario.getClase().getIdClase())
                .orElseThrow();

        ProfesorJpa profesor = profesorRepository
                .findById(horario.getProfesor().getIdProfesor())
                .orElseThrow();

        SalaJpa sala = salaRepository
                .findById(horario.getSala().getIdSala())
                .orElseThrow();

        entidad.setClase(clase);
        entidad.setProfesor(profesor);
        entidad.setSala(sala);

        return convertir(repository.save(entidad));
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    private Horario convertir(HorarioJpa h) {

        ClaseJpa c = h.getClase();

        Nivel nivel = new Nivel(
            c.getNivel().getIdNivel(),
            c.getNivel().getNombre()
        );

        Profesor profesorClase = new Profesor(
            c.getProfesor().getIdProfesor(),
            c.getProfesor().getNombre(),
            c.getProfesor().getTelefono(),
            c.getProfesor().getActivo()
        );

        Clase clase = new Clase(
            c.getIdClase(),
            c.getNombreClase(),
            nivel,
            c.getSubdivision(),
            profesorClase
        );

        Profesor profesor = new Profesor(
            h.getProfesor().getIdProfesor(),
            h.getProfesor().getNombre(),
            h.getProfesor().getTelefono(),
            h.getProfesor().getActivo()
        );

        Sala sala = new Sala(
            h.getSala().getIdSala(),
            h.getSala().getNombre()
        );

        return new Horario(
            h.getIdHorario(),
            clase,
            profesor,
            sala,
            h.getDiaSemana(),
            h.getHoraInicio(),
            h.getHoraFin(),
            h.getDuracion()
        );
    }
}