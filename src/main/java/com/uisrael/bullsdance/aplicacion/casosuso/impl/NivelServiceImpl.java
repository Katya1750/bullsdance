package com.uisrael.bullsdance.aplicacion.casosuso.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.NivelService;
import com.uisrael.bullsdance.dominio.entidades.Nivel;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.NivelJpa;
import com.uisrael.bullsdance.infraestructura.repositorios.NivelRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NivelServiceImpl implements NivelService {

    private final NivelRepository repository;

    @Override
    public List<Nivel> listar() {

        List<Nivel> niveles = new ArrayList<>();

        repository.findAll().forEach(nivel ->
            niveles.add(new Nivel(
                nivel.getIdNivel(),
                nivel.getNombre()
            ))
        );

        return niveles;
    }

    @Override
    public Nivel buscarPorId(Integer id) {

        NivelJpa nivel = repository.findById(id).orElse(null);

        if (nivel == null) {
            return null;
        }

        return new Nivel(
            nivel.getIdNivel(),
            nivel.getNombre()
        );
    }

    @Override
    public Nivel guardar(Nivel nivel) {

        NivelJpa entidad = new NivelJpa();

        entidad.setIdNivel(nivel.getIdNivel());
        entidad.setNombre(nivel.getNombre());

        NivelJpa guardado = repository.save(entidad);

        return new Nivel(
            guardado.getIdNivel(),
            guardado.getNombre()
        );
    }

    @Override
    public void eliminar(Integer id) {

        repository.deleteById(id);

    }
}