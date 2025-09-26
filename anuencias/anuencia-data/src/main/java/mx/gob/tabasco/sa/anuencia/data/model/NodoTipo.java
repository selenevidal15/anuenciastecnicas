package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Entity;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "nodotipo")
@SequenceGenerator(name = "seqGen", sequenceName = "nodotipo_id_seq", allocationSize = 1)
public class NodoTipo extends Catalogo {

	public static final String EVENTO = "EVENTO";
	public static final String ACTIVIDAD = "ACTIVIDAD";
	public static final String COMPUERTA = "COMPUERTA";
}
