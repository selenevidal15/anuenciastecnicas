package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "compuertaexclusiva")
public class CompuertaExclusiva extends Compuerta {

	/**
	 * Secuencia para valor verdadero
	 */
	@ManyToOne
	@JoinColumn(name = "idsecuenciaverdadero", nullable = false)
	private Secuencia secuenciaVerdadero;
	
	/**
	 * Secuencia para valor verdadero
	 */
	@ManyToOne
	@JoinColumn(name = "idsecuenciafalso", nullable = false)
	private Secuencia secuenciaFalso;
	
	private String codigoEstado;
}
