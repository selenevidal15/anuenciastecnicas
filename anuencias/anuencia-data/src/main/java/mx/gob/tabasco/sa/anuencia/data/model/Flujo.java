package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "flujo")
@SequenceGenerator(name = "seqGen", sequenceName = "flujo_id_seq", allocationSize = 1)
public class Flujo extends Catalogo {
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "flujo")
	@JsonManagedReference("flujonodos")
	private Set<Nodo> nodos;

}
