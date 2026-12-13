package com.uisrael.bullsdance.aplicacion.casosuso.entradas;

import java.util.List;
import com.uisrael.bullsdance.dominio.entidades.Nivel;

public interface NivelService {

    List<Nivel> listar();

    Nivel buscarPorId(Integer id);

    Nivel guardar(Nivel nivel);

    void eliminar(Integer id);

}