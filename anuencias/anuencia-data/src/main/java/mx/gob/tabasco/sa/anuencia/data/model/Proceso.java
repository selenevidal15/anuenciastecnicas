package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "proceso")
public class Proceso {
	/**
	 * Identificador unico del proceso
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "proceso_id_seq", allocationSize = 1)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "idflujo", nullable = false)
	private Flujo flujo;

	/**
	 * Identificador del usuario que registra el proceso.
	 */
	@ManyToOne
	@JoinColumn(name = "idusuario", nullable = false, updatable = false)
	private User usuario;

	/**
	 * Fecha de registro del proceso.
	 */
	@Column(nullable = false, updatable = false)
	private Date fechaRegistro;
	
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "proceso")
	@JsonManagedReference("procesonodos")
	@OrderBy("id")
	private Set<ProcesoNodo> procesoNodos;

}
