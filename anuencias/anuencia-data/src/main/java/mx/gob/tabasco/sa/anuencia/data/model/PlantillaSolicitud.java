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

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "plantilla_solicitud")
public class PlantillaSolicitud {
	public static final String SOLICITUD_DICTAMEN = "SOLICITUD_DICTAMEN";

	public static final String SOLICITUD_VISTOBUENO = "SOLICITUD_VISTOBUENO";

	/**
     * Identificador unico de la plantilla.
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "plantilla_solicitud_cve_seq", allocationSize = 1)
	@Column(name = "cve_plantilla_solicitud")
	private Long id;
	
	/**
	 * Usuario clave de usuario del encabezado.
	 */
	@ManyToOne
	@JoinColumn(name="cve_usuario_destinatario")
	private User usuarioDestinatario;
	
	/**
	 * Usuario clave de usuario del encabezado.
	 */
	@ManyToOne
	@JoinColumn(name="cve_usuario_destinatario_atencion")
	private User usuarioDestinatarioAtencion;
	
	/*
	 * Contenido de la plantilla.
	 */
	@Column(name = "cuerpo_solicitud")
	private String cuerpoPlantilla;

	/**
	 * Nota de la plantilla
	 */
	@Column(name = "nota")
	private String nota;
	
	/**
	 * Fecha de inicio de vigencia de la plantilla.
	 */
    @Column(name = "fecha_inicio_vigencia")
    private Date fechaInicioVigencia;
    
	/*
	 *Tipo de oficio
	 */
	@Column(name = "tipo_plantilla", nullable = false)
	private String tipo; 

	
	@Column(name = "leyenda")
	private String leyenda;
	
	/**
	 * Estado de la entidad plantilla_solicitud.
	 */
	
	@Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
}
