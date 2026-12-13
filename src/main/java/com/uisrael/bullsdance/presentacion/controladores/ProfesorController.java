package com.uisrael.bullsdance.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.ProfesorService;
import com.uisrael.bullsdance.dominio.entidades.Profesor;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/profesores")
@RequiredArgsConstructor
public class ProfesorController {

    private final ProfesorService service;

    @GetMapping
    public List<Profesor> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Profesor buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Profesor guardar(@RequestBody Profesor profesor) {
        return service.guardar(profesor);
    }

    @PutMapping("/{id}")
    public Profesor actualizar(@PathVariable Integer id,
                               @RequestBody Profesor profesor) {

        profesor.setIdProfesor(id);
        return service.guardar(profesor);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}