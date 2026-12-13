package com.uisrael.bullsdance.aplicacion.casosuso.entradas;

import java.util.List;
import com.uisrael.bullsdance.dominio.entidades.Profesor;

public interface ProfesorService {

    List<Profesor> listar();

    Profesor buscarPorId(Integer id);

    Profesor guardar(Profesor profesor);

    void eliminar(Integer id);

}