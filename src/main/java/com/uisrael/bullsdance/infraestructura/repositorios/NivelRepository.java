package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.NivelJpa;

public interface NivelRepository extends JpaRepository<NivelJpa, Integer> {

}