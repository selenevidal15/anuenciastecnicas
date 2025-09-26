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
@Table(name = "actividad")
public class Actividad extends Nodo {

	public static final String ENVIO_SOLICITUD = "ENVIAR_SOLICITUD_S.A.I.G.";
	public static final String ENVIO_SOLICITUD_VALIDADOR = "ENVIAR_SOLICITUD_VALIDADOR";
	public static final String RECEPCION_SOLICITUD = "RECIBIR_SOLICITUD_C.M.A.I.G.";
	public static final String VALIDACION_SOLICITUD = "RECIBIR_SOLICITUD_VALIDADOR";
	public static final String REVISAR_VALIDACION = "REVISAR_VALIDACION";
	
	@ManyToOne
	@JoinColumn(name = "idactividadtipo", nullable = false)
	ActividadTipo actividadTipo;

	@ManyToOne
	@JoinColumn(name = "idaccion", nullable = false)
	Accion accion;
}
