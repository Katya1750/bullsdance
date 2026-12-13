package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.EventoJpa;

public interface EventoRepository extends JpaRepository<EventoJpa, Integer> {

}