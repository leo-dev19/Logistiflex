package com.logistiflex.sistema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.logistiflex.sistema.model.Produccion;


@Repository
public interface ProduccionRepository extends JpaRepository<Produccion, Long>{
	
	List<Produccion> findAllByJornadaId(Long jornadaid);

}
