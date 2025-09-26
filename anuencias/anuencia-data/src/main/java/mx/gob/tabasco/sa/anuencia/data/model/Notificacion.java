package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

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
@Table(name = "notificacion")
public class Notificacion {

	/**
	 * Identificador unico para el registro de la notificacion
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "notificacion_id_seq", allocationSize = 1)
	private Long id;
	
	/**
	 * Identificador del usuario que realiza la actividad.
	 */
	@ManyToOne
	@JoinColumn(name = "idremitente", nullable = false)
	private User remitente;
	/**
	 * Fecha de realización de la operacion.
	 */
	@Column(nullable = true)
	private Date fechaRegistro;
	
	/**
	 * Identificador del usuario que realiza la actividad.
	 */
	@ManyToOne
	@JoinColumn(name = "iddestinatario", nullable = false)
	private User destinatario;

	/**
	 * Fecha de realización de la operacion.
	 */
	@Column(nullable = true)
	private Date fechaLectura;
	
	private String mensaje;
	
	/**
	 * Estatus de la anuencia en el momento de la alta de la notificacion.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_estatus_anuencia", nullable = false)
	private EstatusAnuencia estatusAnuencia;
	
	/**
	 * Anuencia a la que hace referencia la notificacion.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_anuencia", nullable = false)
	private Anuencia anuencia;
}
