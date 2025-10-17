package com.logistiflex.sistema.model;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name= "proyectos")
public class Proyecto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 50)
	private String referencia;
	
	@Column(length = 255)
	private String descripcion;
	
	@JsonFormat(pattern = "HH:mm")
	@Column(name= "fecha_inicio", nullable=false)
	private LocalTime fechaInicio;
	
	@Column(name = "dias_presupuestado")
	private Integer diasPresupuesto;
	
	@Column(length = 30)
	private String estado;
	
	

}
