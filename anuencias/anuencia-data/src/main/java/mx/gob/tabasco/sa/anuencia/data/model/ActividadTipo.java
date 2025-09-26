package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Entity;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "actividadtipo")
@SequenceGenerator(name = "seqGen", sequenceName = "actividadtipo_id_seq", allocationSize = 1)
public class ActividadTipo extends Catalogo{
	public static final String TAREA_USUARIO = "TAREA_USUARIO";
	public static final String TAREA_ENVIAR = "TAREA_ENVIAR";
	public static final String TAREA_RECIBIR = "TAREA_RECIBIR";
	public static final String TAREA_MANUAL = "TAREA_MANUAL";
}
