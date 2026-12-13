package com.uisrael.bullsdance.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.ClaseService;
import com.uisrael.bullsdance.dominio.entidades.Clase;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/clases")
@RequiredArgsConstructor
public class ClaseController {

    private final ClaseService service;

    @GetMapping
    public List<Clase> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Clase buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Clase guardar(@RequestBody Clase clase) {
        return service.guardar(clase);
    }

    @PutMapping("/{id}")
    public Clase actualizar(@PathVariable Integer id,
                            @RequestBody Clase clase) {

        clase.setIdClase(id);
        return service.guardar(clase);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}