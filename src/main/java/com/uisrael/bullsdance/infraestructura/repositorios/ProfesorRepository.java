package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.ProfesorJpa;

public interface ProfesorRepository extends JpaRepository<ProfesorJpa, Integer> {

}