package com.uisrael.bullsdance.aplicacion.casosuso.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.SalaService;
import com.uisrael.bullsdance.dominio.entidades.Sala;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.SalaJpa;
import com.uisrael.bullsdance.infraestructura.repositorios.SalaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SalaServiceImpl implements SalaService {

    private final SalaRepository repository;

    @Override
    public List<Sala> listar() {

        List<Sala> salas = new ArrayList<>();

        repository.findAll().forEach(sala ->
            salas.add(new Sala(
                sala.getIdSala(),
                sala.getNombre()
            ))
        );

        return salas;
    }

    @Override
    public Sala buscarPorId(Integer id) {

        SalaJpa sala = repository.findById(id).orElse(null);

        if (sala == null) {
            return null;
        }

        return new Sala(
            sala.getIdSala(),
            sala.getNombre()
        );
    }

    @Override
    public Sala guardar(Sala sala) {

        SalaJpa entidad = new SalaJpa();

        entidad.setIdSala(sala.getIdSala());
        entidad.setNombre(sala.getNombre());

        SalaJpa guardado = repository.save(entidad);

        return new Sala(
            guardado.getIdSala(),
            guardado.getNombre()
        );
    }

    @Override
    public void eliminar(Integer id) {

        repository.deleteById(id);

    }
}