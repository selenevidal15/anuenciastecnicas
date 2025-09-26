package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

import lombok.Getter;
import lombok.Setter;

@Entity
@DynamicUpdate
@Getter
@Setter
@Table(name = "procesoactividad")
public class ProcesoActividad extends ProcesoNodo {
	/**
	 * Identificador del usuario que realiza la actividad.
	 */
	@ManyToOne
	@JoinColumn(name = "idusuariorealiza", nullable = true)
	private User usuarioRealiza;

	/**
	 * Fecha de realización de la actividad.
	 */
	@Column(nullable = true)
	private Date fechaRealiza;
	
	/**
	 * Observacion de la actividad 
	 */
	@Column(nullable = true)
	private String observacion;
}
