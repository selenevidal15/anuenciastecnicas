package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Entity;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "eventotipo")
@SequenceGenerator(name = "seqGen", sequenceName = "eventotipo_id_seq", allocationSize = 1)
public class EventoTipo extends Catalogo {
	public static final String EVENTO_INICIO = "EVENTO_INICIO";
	public static final String EVENTO_FIN = "EVENTO_FIN";
}
