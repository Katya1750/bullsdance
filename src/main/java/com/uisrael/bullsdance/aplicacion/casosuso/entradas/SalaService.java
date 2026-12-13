package com.uisrael.bullsdance.aplicacion.casosuso.entradas;

import java.util.List;
import com.uisrael.bullsdance.dominio.entidades.Sala;

public interface SalaService {

    List<Sala> listar();

    Sala buscarPorId(Integer id);

    Sala guardar(Sala sala);

    void eliminar(Integer id);

}