package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.ProfesorNivelJpa;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.ProfesorNivelId;

public interface ProfesorNivelRepository extends JpaRepository<ProfesorNivelJpa, ProfesorNivelId> {

}