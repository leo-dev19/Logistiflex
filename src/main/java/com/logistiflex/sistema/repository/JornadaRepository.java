package com.logistiflex.sistema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.logistiflex.sistema.model.Jornada;

@Repository
public interface JornadaRepository extends JpaRepository<Jornada, Long> {
	
	List<Jornada> findByProyectoId(Long proyectoid);

}
