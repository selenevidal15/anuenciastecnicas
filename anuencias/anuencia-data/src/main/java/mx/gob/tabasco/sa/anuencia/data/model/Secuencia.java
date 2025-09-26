package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "secuencia")
public class Secuencia {
	/**
	 * Identificador unico de la secuencia
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "secuencia_id_seq", allocationSize = 1)
	private Long id;

	private String nombre;

	@ManyToOne
	@JoinColumn(name = "idnodoorigen", nullable = false)
	@JsonBackReference("outgoing")
	private Nodo nodoOrigen;

	@ManyToOne
	@JoinColumn(name = "idnododestino", nullable = false)
	@JsonBackReference("incoming")
	private Nodo nodoDestino;
}
