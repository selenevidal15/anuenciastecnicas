package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name= "validadores")
public class Validador {
	
	/**
	 * Identificador unico del validador.
	 */	
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "validadores_cve_seq", allocationSize = 1)
	@Column(name = "cve_validador")
	private Long id;

	
	/*
	 * Relacion unica con el usuario validador
	 */
	@ManyToOne
	@JoinColumn(name = "cve_usuario_validador", nullable = false)
	private User usuarioValidador;

}
