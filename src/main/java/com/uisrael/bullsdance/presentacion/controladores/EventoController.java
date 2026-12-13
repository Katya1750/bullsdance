package com.uisrael.bullsdance.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.EventoService;
import com.uisrael.bullsdance.dominio.entidades.Evento;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/eventos")
@RequiredArgsConstructor
public class EventoController {

    private final EventoService service;

    @GetMapping
    public List<Evento> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Evento buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Evento guardar(@RequestBody Evento evento) {
        return service.guardar(evento);
    }

    @PutMapping("/{id}")
    public Evento actualizar(@PathVariable Integer id,
                             @RequestBody Evento evento) {

        evento.setIdEvento(id);
        return service.guardar(evento);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}