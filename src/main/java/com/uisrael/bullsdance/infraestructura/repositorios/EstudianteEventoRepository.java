package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.EstudianteEventoJpa;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.EstudianteEventoId;

public interface EstudianteEventoRepository extends JpaRepository<EstudianteEventoJpa, EstudianteEventoId> {

}