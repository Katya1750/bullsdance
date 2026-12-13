package com.uisrael.bullsdance.aplicacion.casosuso.entradas;

import java.util.List;
import com.uisrael.bullsdance.dominio.entidades.Estudiante;

public interface EstudianteService {

    List<Estudiante> listar();

    Estudiante buscarPorId(Integer id);

    Estudiante guardar(Estudiante estudiante);

    void eliminar(Integer id);

}