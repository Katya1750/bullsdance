package com.uisrael.bullsdance.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.bullsdance.aplicacion.casosuso.entradas.HorarioService;
import com.uisrael.bullsdance.dominio.entidades.Horario;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/horarios")
@RequiredArgsConstructor
public class HorarioController {

    private final HorarioService service;

    @GetMapping
    public List<Horario> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Horario buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Horario guardar(@RequestBody Horario horario) {
        return service.guardar(horario);
    }

    @PutMapping("/{id}")
    public Horario actualizar(@PathVariable Integer id,
                              @RequestBody Horario horario) {

        horario.setIdHorario(id);
        return service.guardar(horario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}