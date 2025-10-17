package com.logistiflex.sistema.model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "jornadas")
public class Jornada {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	private Long id;
	
	@Column(nullable = false)
	private LocalDate fecha;
	
	@Column(name = "hora_llegada")
	private LocalTime horaLlegada;
	
	@Column(name = "hora_inicio")
	private LocalTime horaInicio;
	
	@Column(name = "detalle_demora", columnDefinition = "TEXT")
	private String detalleDemora;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "proyecto_id", nullable = false)
	private Proyecto proyecto;
	
	
	public Duration getTiempoEspera() {
		if(horaLlegada != null && horaInicio != null) {
			return Duration.between(horaLlegada, horaInicio);
		}
		return Duration.ZERO;
	}
	

}
