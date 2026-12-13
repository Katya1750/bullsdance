package com.uisrael.bullsdance.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.EstudianteService;
import com.uisrael.bullsdance.dominio.entidades.Estudiante;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/estudiantes")
@RequiredArgsConstructor
public class EstudianteController {

    private final EstudianteService service;

    @GetMapping
    public List<Estudiante> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Estudiante buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Estudiante guardar(@RequestBody Estudiante estudiante) {
        return service.guardar(estudiante);
    }

    @PutMapping("/{id}")
    public Estudiante actualizar(@PathVariable Integer id,
                                 @RequestBody Estudiante estudiante) {

        estudiante.setIdEstudiante(id);
        return service.guardar(estudiante);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}