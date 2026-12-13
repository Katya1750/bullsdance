package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.ProfesorEventoJpa;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.ProfesorEventoId;

public interface ProfesorEventoRepository extends JpaRepository<ProfesorEventoJpa, ProfesorEventoId> {

}