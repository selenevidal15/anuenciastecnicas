package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "estatus_observacion")
public class EstatusObservacion {
	public static final String REGISTRADA = "REGISTRADA";
	public static final String ENVIADA = "ENVIADA";
	public static final String SOLVENTADA = "SOLVENTADA";
	public static final String REVISADA = "REVISADA";
	public static final String RECHAZADA = "RECHAZADA";
	public static final String AUTORIZADA = "AUTORIZADA";
	
	public static final String OBSERVADO = "OBSERVADO";
	public static final String REOBSERVADO = "REOBSERVADO";
	public static final String MODIFICADO = "MODIFICADO";
	/**
	 * Identificador unico para el tipo del estatus_observacion
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "tabla_cve_estatus_observacion_seq", allocationSize = 1)
	@Column(name = "cve_estatus_observacion")
	private Long id;

	/**
	 * Codigo unico que identifica para estatus_observacion.
	 */
	@Column(name = "codigo_estatus_observacion", nullable = false, unique = true, updatable = false)
	private String codigo;

	/**
	 * Descripcion del estatus_observacion.
	 */
	@Column(name = "desc_estatus_observacion", nullable = false)
	private String descripcion;

	/**
	 * Formato de salida del estatus.
	 */
	@Column(name = "formatosalida_estatus_observacion", nullable = false)
	private String formatoSalida;

	/**
	 * Indica si el estatus_observacion esta activo. Los valores aceptados son: True o False
	 */
	@Column(name = "activo_estatus_observacion", nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
}
