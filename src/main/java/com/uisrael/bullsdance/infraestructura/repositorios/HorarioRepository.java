package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.HorarioJpa;

public interface HorarioRepository extends JpaRepository<HorarioJpa, Integer> {

}