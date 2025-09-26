package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cat_rol_area_administrativa")
public class CatRolAreaAdministrativa  {
	
	/**
	 * Identificador unico del rol area administrativa
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_rol_area_administrativa_cve_seq", allocationSize = 1)
	@Column(name = "cve_rol_area_administrativa")
	private Long id;
	
	/**
	 * Codigo unico que identifica para cat_rol_area_administrativa.
	 */
	@Column(name = "codigo_rol_area_administrativa", nullable = false, unique = true, updatable = false)
	private String codigo;
	
	/*
	 * descripción del rol area administrativa
	 */
	@Column(name = "desc_rol_area_administrativa", nullable = false)
	private String descripcion;



}
