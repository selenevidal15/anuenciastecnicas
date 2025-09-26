package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "nodo")
@SequenceGenerator(name = "seqGen", sequenceName = "nodo_id_seq", allocationSize = 1)
@Inheritance(strategy = InheritanceType.JOINED)
public class Nodo extends Catalogo {
	
	public static final String NODO_DES_VALIDAR = "DES_VALIDAR";
	public static final String DES_VALIDACION = "DES_VALIDACION";

	@ManyToOne
	@JoinColumn(name = "idnodotipo", nullable = false)
	private NodoTipo nodoTipo;

	@ManyToOne
	@JoinColumn(name = "idflujo", nullable = false)
	@JsonBackReference("flujonodos")
	private Flujo flujo;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "nodoOrigen")
	@JsonManagedReference("outgoing")
	private Set<Secuencia> salidas;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "nodoDestino")
	@JsonManagedReference("incoming")
	private Set<Secuencia> entradas;
}
