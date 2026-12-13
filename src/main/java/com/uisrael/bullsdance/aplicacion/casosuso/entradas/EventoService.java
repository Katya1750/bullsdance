package com.uisrael.bullsdance.aplicacion.casosuso.entradas;

import java.util.List;
import com.uisrael.bullsdance.dominio.entidades.Evento;

public interface EventoService {

    List<Evento> listar();

    Evento buscarPorId(Integer id);

    Evento guardar(Evento evento);

    void eliminar(Integer id);

}