package com.logistiflex.sistema.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.logistiflex.sistema.model.Proyecto;
import com.logistiflex.sistema.repository.ProyectoRepository;

@Service
public class ProyectoService {
	
	@Autowired
	private ProyectoRepository repo;
	
	
	public List<Proyecto> listarProyecto(){
		return repo.findAll();
	}
	
	public Proyecto obtenerPorId(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	public Proyecto guardarProyecto(Proyecto proyecto) {
		return repo.save(proyecto);
	}
	
	public void eliminar(Long id) {
		repo.deleteById(id);
	}
	
}
