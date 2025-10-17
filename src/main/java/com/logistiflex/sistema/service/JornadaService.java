package com.logistiflex.sistema.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.logistiflex.sistema.model.Jornada;
import com.logistiflex.sistema.model.Proyecto;
import com.logistiflex.sistema.repository.JornadaRepository;
import com.logistiflex.sistema.repository.ProyectoRepository;


@Service
public class JornadaService {
	
	@Autowired
	private JornadaRepository repo;
	
	@Autowired
	private ProyectoRepository ProyectoRepo;
	
	public List<Jornada> listar() {
		return repo.findAll();
	}
	
	public Jornada guardarJornada(Long proyectoId, Jornada jornada) {
        // 1. Buscamos el proyecto para asegurar que existe
        Proyecto proyecto = ProyectoRepo.findById(proyectoId)
                .orElseThrow(() -> new RuntimeException("Error: No se encontró el proyecto con ID: " + proyectoId));
        
        // 2. Asociamos el proyecto encontrado a la nueva jornada
        jornada.setProyecto(proyecto);
        
        // 3. Guardamos la jornada en la base de datos
        return repo.save(jornada);
    }
	
	public Jornada buscarPorId(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	public void eliminarJornada(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Error: No se encontró la jornada con ID: " + id);
        }
        repo.deleteById(id);
    }

}
