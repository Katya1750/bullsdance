package com.uisrael.bullsdance.aplicacion.casosuso.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.EventoService;
import com.uisrael.bullsdance.dominio.entidades.Evento;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.EventoJpa;
import com.uisrael.bullsdance.infraestructura.repositorios.EventoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventoServiceImpl implements EventoService {

    private final EventoRepository repository;

    @Override
    public List<Evento> listar() {
        List<Evento> eventos = new ArrayList<>();

        repository.findAll().forEach(e ->
            eventos.add(new Evento(
                e.getIdEvento(),
                e.getNombreEvento(),
                e.getTipo(),
                e.getFecha(),
                e.getHora(),
                e.getLugar()
            ))
        );

        return eventos;
    }

    @Override
    public Evento buscarPorId(Integer id) {
        EventoJpa e = repository.findById(id).orElse(null);

        if (e == null) {
            return null;
        }

        return new Evento(
            e.getIdEvento(),
            e.getNombreEvento(),
            e.getTipo(),
            e.getFecha(),
            e.getHora(),
            e.getLugar()
        );
    }

    @Override
    public Evento guardar(Evento evento) {
        EventoJpa entidad = new EventoJpa();

        entidad.setIdEvento(evento.getIdEvento());
        entidad.setNombreEvento(evento.getNombreEvento());
        entidad.setTipo(evento.getTipo());
        entidad.setFecha(evento.getFecha());
        entidad.setHora(evento.getHora());
        entidad.setLugar(evento.getLugar());

        EventoJpa e = repository.save(entidad);

        return new Evento(
            e.getIdEvento(),
            e.getNombreEvento(),
            e.getTipo(),
            e.getFecha(),
            e.getHora(),
            e.getLugar()
        );
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}