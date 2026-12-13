package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.EstudianteClaseJpa;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.EstudianteClaseId;

public interface EstudianteClaseRepository extends JpaRepository<EstudianteClaseJpa, EstudianteClaseId> {

}