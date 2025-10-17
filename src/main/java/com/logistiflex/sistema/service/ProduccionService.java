package com.logistiflex.sistema.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.logistiflex.sistema.model.Jornada;
import com.logistiflex.sistema.model.Produccion;
import com.logistiflex.sistema.repository.JornadaRepository;
import com.logistiflex.sistema.repository.ProduccionRepository;


@Service
public class ProduccionService {
	
	
	@Autowired
	private ProduccionRepository repo;
	
	@Autowired
    private JornadaRepository jornadaRepository;
	
	
	public List<Produccion> listarProduccion(){
		return repo.findAll();
	}
	
	public List<Produccion> obtenerProduccionPorJornada(Long jornadaId) {
        return repo.findAllByJornadaId(jornadaId);
    }

    
    public Produccion guardarProduccion(Long jornadaId, Produccion produccion) {
        // Validamos que la jornada exista
        Jornada jornada = jornadaRepository.findById(jornadaId)
                .orElseThrow(() -> new RuntimeException("Error: No se encontró la jornada con ID: " + jornadaId));
        
        // Asociamos la jornada al registro de producción
        produccion.setJornada(jornada);
        
        return repo.save(produccion);
    }

}
