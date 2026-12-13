package com.uisrael.bullsdance.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.NivelService;
import com.uisrael.bullsdance.dominio.entidades.Nivel;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/niveles")
@RequiredArgsConstructor
public class NivelController {

    private final NivelService service;

    @GetMapping
    public List<Nivel> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Nivel buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Nivel guardar(@RequestBody Nivel nivel) {
        return service.guardar(nivel);
    }

    @PutMapping("/{id}")
    public Nivel actualizar(@PathVariable Integer id,
                            @RequestBody Nivel nivel) {

        nivel.setIdNivel(id);
        return service.guardar(nivel);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}