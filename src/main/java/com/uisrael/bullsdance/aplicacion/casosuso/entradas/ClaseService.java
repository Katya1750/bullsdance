package com.uisrael.bullsdance.aplicacion.casosuso.entradas;

import java.util.List;
import com.uisrael.bullsdance.dominio.entidades.Clase;

public interface ClaseService {

    List<Clase> listar();

    Clase buscarPorId(Integer id);

    Clase guardar(Clase clase);

    void eliminar(Integer id);

}