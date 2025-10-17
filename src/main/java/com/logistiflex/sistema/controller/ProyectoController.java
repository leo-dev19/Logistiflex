package com.logistiflex.sistema.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.logistiflex.sistema.model.Proyecto;
import com.logistiflex.sistema.service.ProyectoService;


@RestController
@RequestMapping("/api/proyecto")
public class ProyectoController {
	
	@Autowired
	private ProyectoService pService;
	
	@GetMapping
	public List<Proyecto> listartodo(){
		return pService.listarProyecto();
	}
	
	

}
