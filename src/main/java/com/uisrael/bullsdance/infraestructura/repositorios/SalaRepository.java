package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.SalaJpa;

public interface SalaRepository extends JpaRepository<SalaJpa, Integer> {

}