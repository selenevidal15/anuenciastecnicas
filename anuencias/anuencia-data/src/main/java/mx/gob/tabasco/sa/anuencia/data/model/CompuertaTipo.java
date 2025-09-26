package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Entity;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "compuertatipo")
@SequenceGenerator(name = "seqGen", sequenceName = "compuertatipo_id_seq", allocationSize = 1)
public class CompuertaTipo extends Catalogo {
	public static final String EXCLUSIVA = "EXCLUSIVA";
	public static final String BASADA_EVENTO = "BASADA_EVENTOS";
}
