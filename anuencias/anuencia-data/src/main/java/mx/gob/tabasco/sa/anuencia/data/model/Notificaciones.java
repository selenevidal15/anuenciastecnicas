package mx.gob.tabasco.sa.anuencia.data.model;


import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "notificaciones")
public class Notificaciones {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "notificaciones_cve_seq", allocationSize = 1)	
	@Column(name = "cve_notificacion")
	private Long id;
	
	/**
	 * Fecha de inicio de la notificacion.
	 */
	@Column(name="fecha_inicio", nullable = false)
	private Date fechaInicio;
	
	/**
	 * Fecha de fin de la notificacion.
	 */
	@Column(name="fecha_fin", nullable = false)
	private Date fechaFin;
	
	/**
	 * Descripción detallada del catalogo.
	 */
	@Column(name="notificacion_abreviada", nullable = false)
	private String notificacionAbreviada;
	
	
	/**
	 * Descripción detallada del catalogo.
	 */
	@Column(name="notificacion", nullable = false)
	private String notificacion;
	
	
	@Column(name="activo", nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
	
	
}
