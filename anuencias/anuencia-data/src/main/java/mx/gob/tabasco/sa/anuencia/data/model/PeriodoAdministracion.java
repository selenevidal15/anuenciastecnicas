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
@Table(name = "periodo_administracion")
public class PeriodoAdministracion {
	/**
     * Identificador unico del periodo de administracion
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "periodo_administracion_cve_seq", allocationSize = 1)
	@Column(name = "cve_periodo_administracion")
	private Long id;
	
	/*
	 * descripción del periodo de administracion
	 */
	@Column(name = "desc_periodo_administracion", nullable = false)
	private String descripcion;
	
	/**
     * Fecha de inicio del periodo de administracion.
     */
    @Column(name = "fecha_inicio_vigencia_periodo_administracion", nullable = false)
    private Date fechaInicio;
    
    /**
     * Fecha de fin del periodo de administracion.
     */
    @Column(name = "fecha_fin_vigencia_periodo_administracion", nullable = false)
    private Date fechaFin;
    
    /**
	 * Identificador de la relacion con el catalogo de imagenes.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_imagen_header_periodo_administracion")
	private CatalogoImagenes imagenHeader;
	
	/**
	 * Identificador de la relacion con el catalogo de imagenes.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_imagen_footer_periodo_administracion")
	private CatalogoImagenes imagenFooter;
	
	/**
	 * Identificador de la relacion con el catalogo de imagenes.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_imagen_login_periodo_administracion")
	private CatalogoImagenes imagenLogin;
	
	/**
	 * Identificador de la relacion con el catalogo de imagenes.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_logotipo_entidad_periodo_administracion")
	private CatalogoImagenes logotipoEntidad;
	
	/**
	 * Identificador de la relacion con el catalogo de imagenes.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_logotipo_estado_periodo_administracion")
	private CatalogoImagenes logotipoEstado;
	
	/*
	 * Número de telefono de la entidad
	 */
	@Column(name = "numero_telefono_periodo_administracion", nullable = false)
	private String numeroTelefono;
	
	/*
	 * Extension telefonica de la entidad
	 */
	@Column(name = "extension_periodo_administracion", nullable = false)
	private String extensionTelefonica;
	
	/*
	 * Dirección de la ubicacion de la entidad
	 */
	@Column(name = "direccion_periodo_administracion", nullable = false)
	private String direccion;
	
	/**
	 * Identificador de la relacion con el usuario.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_usuario_director_general")
	private User directorGeneral;
	
	private String certificado;
	
	@Column(name = "llave_publica")
	private String llavePublica;
    /**
     * Bandera booleana que indica si el periodo_administracion  esta activo.
     */
    @Column(name = "activo_periodo_administracion", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
	
	
	@Column(name = "llave_privada")
	private String llavePrivada;
}
