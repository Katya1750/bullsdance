package com.uisrael.bullsdance.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.bullsdance.infraestructura.persistencia.jpa.UsuarioJpa;

public interface UsuarioRepository extends JpaRepository<UsuarioJpa, Integer> {

}