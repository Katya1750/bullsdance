package com.uisrael.bullsdance.aplicacion.casosuso.entradas;

import java.util.List;
import com.uisrael.bullsdance.dominio.entidades.Horario;

public interface HorarioService {

    List<Horario> listar();

    Horario buscarPorId(Integer id);

    Horario guardar(Horario horario);

    void eliminar(Integer id);

}