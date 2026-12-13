package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.EstudianteJpa;

public interface EstudianteRepository extends JpaRepository<EstudianteJpa, Integer> {

}