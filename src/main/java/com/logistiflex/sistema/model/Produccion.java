package com.logistiflex.sistema.model;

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
@Table(name = "produccion_diaria")
public class Produccion {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "tipo_producto", nullable=false, length = 50)
	private String tipoProducto;
	
	@Column(nullable= false)
	private Integer cantidad;
	
	@ManyToOne(fetch =  FetchType.LAZY)
	@JoinColumn(name = "jornada_id", nullable = false)
	private Jornada jornada;

}
