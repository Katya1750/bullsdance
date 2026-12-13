package com.uisrael.bullsdance.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.SalaService;
import com.uisrael.bullsdance.dominio.entidades.Sala;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/salas")
@RequiredArgsConstructor
public class SalaController {

    private final SalaService service;

    @GetMapping
    public List<Sala> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Sala buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Sala guardar(@RequestBody Sala sala) {
        return service.guardar(sala);
    }

    @PutMapping("/{id}")
    public Sala actualizar(@PathVariable Integer id,
                           @RequestBody Sala sala) {

        sala.setIdSala(id);
        return service.guardar(sala);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}