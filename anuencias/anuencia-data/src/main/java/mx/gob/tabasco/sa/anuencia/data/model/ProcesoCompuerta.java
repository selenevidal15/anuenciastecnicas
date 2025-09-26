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
@Table(name = "procesocompuerta")
public class ProcesoCompuerta extends ProcesoNodo {
	/**
	 * Identificador del usuario que valida la compuerta
	 */
	@ManyToOne
	@JoinColumn(name = "idusuariovalida", nullable = true)
	private User usuarioValida;

	/**
	 * Fecha de validacion de la compuerta
	 */
	@Column(nullable = true)
	private Date fechaValida;
	
	/**
	 * Secuencia de salida de la compuerta 
	 */
	@ManyToOne
	@JoinColumn(name = "idsecuenciasalida", nullable = true)
	private Secuencia secuenciaSalida;
}
