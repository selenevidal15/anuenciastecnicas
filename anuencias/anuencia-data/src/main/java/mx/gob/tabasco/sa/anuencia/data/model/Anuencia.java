package mx.gob.tabasco.sa.anuencia.data.model;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.SecondaryTable;
import javax.persistence.SecondaryTables;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@DynamicUpdate
@Inheritance(strategy = InheritanceType.JOINED)
@SecondaryTables(@SecondaryTable(name = "anuencia_complemento", pkJoinColumns = @PrimaryKeyJoinColumn(name = "cve_anuencia", referencedColumnName = "cve_anuencia")))

@Getter
@Setter
@Table(name = "anuencias")
public class Anuencia implements Cloneable {
	
	public static final String ENTIDAD_ANUENCIA = "ANUENCIA";

	/**
	 * Identificador unico de la Anuencia
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "anuencias_cve_seq", allocationSize = 1)
	@Column(name = "cve_anuencia")
	private Long id;

	/*
	 * descripci�n de la anuencia
	 */
	@Column(name = "desc_anuencia", nullable = false)
	private String descripcion;

	/*
	 * Justificaci�n de la anuencia
	 */
	@Column(name = "justificacion_anuencia", nullable = false)
	private String justificacion;

	/*
	 * Fecha de la solicitud
	 */
	@Column(name = "fecha_solicitud_anuencia", nullable = false)
	private Date fechaSolicitud;

	/*
	 * Numero de solicitud de la anuencia
	 */
	@Column(name = "num_solicitud_anuencia")
	private String numeroSolicitud;

	/*
	 * Numero de requisicion de la solicitud
	 */
	@Column(name = "folio_interno_solicitud_entidad", nullable = false)
	private String folioInternoSolicitud;

	/*
	 * Relacion unica con el proceso
	 */
	@OneToOne
	@JoinColumn(name = "id_proceso", nullable = false)
	private Proceso proceso;

	/*
	 * Relacion unica con el estatus de la anuencia
	 */
	@ManyToOne
	@JoinColumn(name = "cve_estatus_anuencia", nullable = false)
	private EstatusAnuencia estatusAnuencia;

	/*
	 * Relacion unica con el tipo de anuencia
	 */
	@ManyToOne
	@JoinColumn(name = "cve_tipo_anuencia", nullable = false)
	private TipoAnuencia tipoAnuencia;

	/*
	 * Relacion unica con la entidad solicitante
	 */
	@ManyToOne
	@JoinColumn(name = "cve_entidad_solicitante", nullable = false)
	private CatalogoEntidades catalogoEntidade; 

	/*
	 * Relacion unica con el area administrativa solicitante
	 */
	@ManyToOne
	@JoinColumn(name = "cve_area_admin_solicitamte", nullable = false)
	private CatalogoAreaAdministrativa catalogoAreaAdministrativa;

	/*
	 * Relacion unica con el usuario de enlace
	 */
	@ManyToOne
	@JoinColumn(name = "cve_usuario_enlace")
	private User usuarioEnlace;

	/*
	 * Relacion unica con el usuario solicitante
	 */
	@ManyToOne
	@JoinColumn(name = "cve_usuario_solicitante", nullable = false)
	private User usuarioSolicitante;

	/*
	 * Relacion unica con el usuario que autoriza la anuecia
	 */
	@ManyToOne
	@JoinColumn(name = "cve_usuario_autoriza_anuencia")
	private User usuarioAutorizaAnuencia;

	/*
	 * Relacion unica con el usuario que firma el dictamen de la anuencia
	 */
	@ManyToOne
	@JoinColumn(name = "cve_usuario_firma_dictamen")
	private User usuarioFirmaDictamen;
	
	/*
	 * Relacion unica con el usuario que valida la anuencia para firma  
	 */
	
	@ManyToOne
	@JoinColumn(name = "cve_usuario_valida_firma_anuencia")
	private User usuarioValidaFirma;

	/*
	 * Relacion unica con el usuario que valida la anuencia
	 */
	@ManyToOne
	@JoinColumn(name = "cve_usuario_valida_anuencia")
	private User usuarioValidaAnuencia;

	
	/**
	 * Indica si la anuencia cumple con los lineamientos
	 */
	@Column(name = "pre_validacion")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean preValidacion;

	/**
	 * Indica si el la anuencia esta finalizada o no. Los valores aceptados son:
	 * True o False
	 */
	@Column(name = "finalizada_anuencia", nullable = true)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean finalizada;

	/**
	 * Monto total de la anuencia
	 */
	@Column(name = "monto_anuencia")
	private BigDecimal montoTotalAnuencia;

	/**
	 * Numero de lotes que pertenecen a la anuencia
	 */
	@Column(name = "numero_lote_anuencia")
	private Integer cantidadLotesAnuencia;
	
	/** 
	 * Fecha de ultimo movimiento de la anuencia 
	 **/
	@Column(name= "fecha_ultimo_movimiento")
	private Date fechaUltimoMovimiento;
	
	/**
	 * Ruta del archivo donde se encuentra alojado el dictamen.
	 */
	@Column(name= "ruta_dictamen")
	private String rutaDictamen;
	
	/**
	 * Ruta del archivo donde se encuentra alojado el oficio.
	 */
	@Column(name="ruta_oficio")
	private String rutaOficio;

	/**
	 * Numero de la anuencia
	 */
	@Column(name="numero_anuencia")
	private Long numeroAnuencia;
	
	@Column(nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;	
	
	/**
	 * Personas a las que se marca copia de los oficios heredados de UsuarioConCopia
	 */
	@OneToMany(mappedBy = "anuencia", cascade = CascadeType.ALL)
	Set<AnuenciaConCopia> conCopias;

	/**********************************************************
	 * CAMPOS DE LA TABLA ADJUNTA: anuencia_complemento. *****
	 * ********************************************************
	 */

	/*
	 * Fecha que se recibe el oficio de la solicitud.
	 */
	@Column(table = "anuencia_complemento", name = "fecha_recepcion_oficio_solicitud")
	private Date fechaRecepcionOfiSolicitud;

	/*
	 * Fecha que se crea el oficio de la solicitud.
	 */
	@Column(table = "anuencia_complemento", name = "fecha_oficio_solicitud")
	private Date fechaOficioSolicitud;

	/*
	 * Numero de oficio de la solicitud.
	 */
	@Column(table = "anuencia_complemento", name = "num_oficio_solicitud")
	private String numeroOficioSolicitud;

	/*
	 * Campos del reporte de la solicitud
	 */
	@Column(table = "anuencia_complemento", name = "direccion_oficio_solicitud")
	private String direccionOficioSolicitud;

	@Column(table = "anuencia_complemento", name = "telefono_oficio_solicitud")
	private String telefonoOficioSolicitud;

	@Column(table = "anuencia_complemento", name = "nombre_destinatario_solicitud")
	private String nombreDestinatarioSolicitud;

	@Column(table = "anuencia_complemento", name = "nombre_destinatario_atencion_solicitud")
	private String nombreDestinatarioAtencionSolicitud;

	@Column(table = "anuencia_complemento", name = "puesto_destinatario_solicitud")
	private String puestoDestinatarioSolicitud;

	@Column(table = "anuencia_complemento", name = "puesto_destinatario_atencion_solicitud")
	private String puestoDestinatarioAtencionSolicitud;

	@Column(table = "anuencia_complemento", name = "num_autorizacion_anuencia")
	private String numeroAutorizacionAnuencia;

	/*
	 * Campos de Requisicion.
	 */
	@Column(table = "anuencia_complemento", name = "num_requisicion", nullable = true)
	private String numeroRequisicion;

	@Column(table = "anuencia_complemento", name = "num_solicitud_requisicion")
	private String numeroSolicitudRequisicion;

	/*
	 * Fecha de autorizacion de la anuecia.
	 */
	@Column(table = "anuencia_complemento", name = "fecha_autorizacion_anuencia")
	private Date fechaAutorizacionAnuencia;

	/*
	 * Numero de oficio del dictamen de la anuencia.
	 */
	@Column(table = "anuencia_complemento", name = "num_oficio_respuesta_anuencia")
	private String numeroOficioRespuestaAnuencia;

	/*
	 * Fecha de oficio del dictamen de la anuencia.
	 */
	@Column(table = "anuencia_complemento", name = "fecha_oficio_respuesta_anuencia")
	private Date fechaOficioRespuestaAnuencia;

	/*
	 * Fecha de entrega del oficio de dictamen.
	 */
	@Column(table = "anuencia_complemento", name = "fecha_entrega_oficio_respuesta_anuencia")
	private Date fechaEntregaOficioRespuestaAnuencia;

	/*
	 * Numeros de envios a revision.
	 */
	@Column(table = "anuencia_complemento", name = "num_envios_revision")
	private String numeroEnviosRevision;

	/*
	 * Descripcion del puesto del solicitante.
	 */
	@Column(table = "anuencia_complemento", name = "desc_puesto_solicitante")
	private String descripcionPuestoSoli;

	/*
	 * Numero de telefono del solicitante.
	 */
	@Column(table = "anuencia_complemento", name = "num_telefono_solicitante")
	private String numeroTelSolicitante;

	/*
	 * Numero de extension del solicitante.
	 */
	@Column(table = "anuencia_complemento", name = "num_extesion_tel_solicitante")
	private String numeroExtensionTelSolicitante;

	/*
	 * Numero de celular del solicitante.
	 */
	@Column(table = "anuencia_complemento", name = "num_telefono_celular_solicitante")
	private String numeroCelularSolicitante;

	/*
	 * Direccion de correo electronico del solicitante.
	 */
	@Column(table = "anuencia_complemento", name = "correo_electronico_solicitante")
	private String correoSolicitante;

	/*
	 * Descripcion del puesto del enlace.
	 */
	@Column(table = "anuencia_complemento", name = "desc_puesto_enlace")
	private String descripcionPuestoEnlace;

	/*
	 * Numero de extension del enlace.
	 */
	@Column(table = "anuencia_complemento", name = "num_extesion_tel_enlace")
	private String numeroExtensionTelEnlace;

	/*
	 * Numero de celular del enlace.
	 */
	@Column(table = "anuencia_complemento", name = "num_telefono_celular_enlace")
	private String numeroCelularEnlace;

	/*
	 * Correo electronico del enlace.
	 */
	@Column(table = "anuencia_complemento", name = "correo_electronico_enlace")
	private String correoEnlace;

	/**
	 * Indica si la anuencia cumple con los documentos
	 */
	@Column(table = "anuencia_complemento", name = "cumple_documentos")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean cumpleDocumentos;

	/**
	 * Indica si la anuencia cumple con los lineamientos
	 */
	@Column(table = "anuencia_complemento", name = "cumple_lineamientos")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean cumpleLineamientos;

	/**
	 * Indica si la anuencia cumple con los precios del mercado
	 */
	@Column(table = "anuencia_complemento", name = "cumple_precio_mercado")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean cumplePrecioMercado;

	/**
	 * Indica si la anuencia cumple el analidid de factibilidad
	 */
	@Column(table = "anuencia_complemento", name = "cumple_analisis_factibilidad")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean cumpleFactibilidad;

	/**
	 * Relacion con la anuencia observacion.
	 */
	@OneToMany(mappedBy = "anuencia", cascade = CascadeType.ALL)
	@OrderBy("numero_lote")
	private Set<AnuenciaLote> lotes;

	/**
	 * Campos de logos de los 4 tipos de reportes
	 */
	@Column(table = "anuencia_complemento", name = "logo_oficio_vb")
	private String logoOficioVb;

	@Column(table = "anuencia_complemento", name = "logo_oficio_dictamen")
	private String logoOficioDictamen;

	@Column(table = "anuencia_complemento", name = "logo_dictamen")
	private String logoDictamen;

	@Column(table = "anuencia_complemento", name = "logo_visto_bueno")
	private String logoVistoBueno;

	/**
	 * encabezado de los 4 reportes
	 */

	@Column(table = "anuencia_complemento", name = "usuario_encabezado_oficio_dictamen")
	private String usuarioEncabezadoOficioDictamen;

	@Column(table = "anuencia_complemento", name = "usuario_encabezado_oficio_visto_bueno")
	private String usuarioEncabezadoOficioVistoBueno;

	@Column(table = "anuencia_complemento", name = "usuario_encabezado_dictamen")
	private String usuarioEncabezadoDictamen;

	@Column(table = "anuencia_complemento", name = "usuario_encabezado_visto_bueno")
	private String usuarioEncabezadoVistoBueno;

	/**
	 * Direcccion de los 4 reportes
	 */

	@Column(table = "anuencia_complemento", name = "direccion_oficio_visto_bueno")
	private String direccionOficioVistoBueno;

	@Column(table = "anuencia_complemento", name = "direccion_oficio_dictamen")
	private String direccionOficioDictamen;

	@Column(table = "anuencia_complemento", name = "direccion_dictamen")
	private String direccionDictamen;

	@Column(table = "anuencia_complemento", name = "direccion_visto_bueno")
	private String direccionVistoBueno;

	/**
	 * Telefono de los 4 reportes.
	 */

	@Column(table = "anuencia_complemento", name = "telefono_oficio_visto_bueno")
	private String telefonoOficioVistoBueno;

	@Column(table = "anuencia_complemento", name = "telefono_oficio_dictamen")
	private String telefonoOficioDictamen;

	@Column(table = "anuencia_complemento", name = "telefono_dictamen")
	private String telefonoDictamen;

	@Column(table = "anuencia_complemento", name = "telefono_visto_bueno")
	private String telefonoVistoBueno;

	/**
	 * Numero exterior de los 4 reportes
	 */

	@Column(table = "anuencia_complemento", name = "numero_ext_oficio_visto_bueno")
	private String numeroExtOficioVistoBueno;

	@Column(table = "anuencia_complemento", name = "numero_ext_oficio_dictamen")
	private String numeroExtOficioDictamen;

	@Column(table = "anuencia_complemento", name = "numero_ext_dictamen")
	private String numeroExtDictamen;

	@Column(table = "anuencia_complemento", name = "numero_ext_visto_bueno")
	private String numeroExtVistoBueno;

	/**
	 * Campos puesto que apareceran en los 4 reportes
	 */

	@Column(table = "anuencia_complemento", name = "puesto_usuario_oficio_visto_bueno")
	private String puestoUsuarioOficioVistoBueno;

	@Column(table = "anuencia_complemento", name = "puesto_usuario_oficio_dictamen")
	private String puestoUsuarioOficioDictamen;

	@Column(table = "anuencia_complemento", name = "puesto_usuario_visto_bueno")
	private String puestoUsuarioVistoBueno;

	@Column(table = "anuencia_complemento", name = "puesto_usuario_dictamen")
	private String puestoUsuarioDictamen;

	/**
	 * Contenido plantilla de los 2 reportes oficios
	 */
	@Column(table = "anuencia_complemento", name = "contenido_plantilla_oficio_visto_bueno")
	private String contenidoPlantillaOficioVistoBueno;

	@Column(table = "anuencia_complemento", name = "contenido_plantilla_oficio_dictamen")
	private String contenidoPlantillaOficioDictamen;

	/**
	 * Fundamento legal
	 */
	@Column(table = "anuencia_complemento", name = "fundamento_legal_dictamen")
	private String fundamentoLegalDictamen;

	@Column(table = "anuencia_complemento", name = "fundamento_legal_visto_bueno")
	private String fundamentoLegalVistoBueno;

	/**
	 * Pie del reporte de dictamen y visto bueno.
	 */
	@Column(table = "anuencia_complemento", name = "pie_plantilla_dictamen")
	private String piePlantillaDictamen;

	@Column(table = "anuencia_complemento", name = "pie_plantilla_visto_bueno")
	private String piePlantillaVistoBueno;

	@Column(table = "anuencia_complemento", name = "dictamen_plantilla_dictamen")
	private String dictamenPlantillaDictamen;

	@Column(table = "anuencia_complemento", name = "dictamen_plantilla_visto_bueno")
	private String dictamenPlantillaVistoBueno;

	/**
	 * Nota del reporte de dictamen y visto bueno.
	 */
	@Column(table = "anuencia_complemento", name = "nota_plantilla_visto_bueno")
	private String notaPlantillaVistoBueno;

	@Column(table = "anuencia_complemento", name = "nota_plantilla_dictamen")
	private String notaPlantillaDictamen;

	@Column(table = "anuencia_complemento", name = "cuerpo_plantilla_solicitud_dictamen")
	private String cuerpoPlantillaSolicitudDictamen;

	@Column(table = "anuencia_complemento", name = "cuerpo_plantilla_solicitud_visto_bueno")
	private String cuerpoPlantillaSolicitudVb;

	@Column(table = "anuencia_complemento", name = "nota_plantilla_solicitud_dictamen")
	private String notaPlantillaSolicitudDictamen;

	@Column(table = "anuencia_complemento", name = "nota_plantilla_solicitud_visto_bueno")
	private String notaPlantillaSolicitudVb;

	@Column(table = "anuencia_complemento", name = "observacion_autorizacion")
	private String observacionAutorizacion;

	@Column(table = "anuencia_complemento", name = "autorizacion_presupuesto")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean autorizacionPresupuesto;	 

    @Column(table = "anuencia_complemento", name = "anuencia_oficio_respuesta_con_copia")
    private String anuenciaOficioRespuestaConCopia;
  
	//PLANTILLA -SOLICITUD
  	@Column(table = "anuencia_complemento", name = "anuencia_con_copia_solicitud")
  	private String anuenciaConCopiaSolicitud;
  	
  	@Column(table = "anuencia_complemento", name = "usuario_encabezado_solicitud")
	private String usuarioEncabezadoSolicitud;
  	
  	@Column(table = "anuencia_complemento", name = "usuario_encabezado_puesto_solicitud")
	private String usuarioEncabezadoPuestoSolicitud;
	
  	@Column(table = "anuencia_complemento", name = "logo_solicitud")
  	private String logoSolicitud;

	// OFICIO DICTAMEN Y VISTO BUENO
	@Column(table = "anuencia_complemento", name = "usuario_nombre_completo_oficio_dictamen_vb")
	private String usuarioNombreCompletoOficioDictamenVb;
	
	@Column(table = "anuencia_complemento", name = "usuario_encabezado_puesto_oficio_dictamen_vb")
	private String usuarioEncabezadoPuestoOficioDictamenVb;
	
	@Column(table = "anuencia_complemento", name = "entidad_formato_salida_oficio_dictamen_vb")
	private String entidadFormatoSalidaOficioDictamenVb;

	//DICTAMEN Y VISTO BUENO
	@Column(table = "anuencia_complemento", name = "usuario_nombre_completo_dictamen_vb")
	private String usuarioNombreCompletoDictamenVb;
	
	@Column(table = "anuencia_complemento", name = "usuario_puesto_dictamen_vb")
	private String usuarioPuestoDictamenVb;
	
	@Column(table = "anuencia_complemento", name = "entidad_formato_salida_dictamen_vb")
	private String entidadFormatoSalidaDictamenVb;
	
	@Column(table = "anuencia_complemento", name = "folio_oficio_respuesta")
	private String folioOficioRespuesta;
	
	@Column(table = "anuencia_complemento", name = "leyenda_solicitud")
	private String leyendaSolicitud;
	
	@Transient
	private Integer cantidadLotes;

	@Transient
	private BigDecimal totalLotes;
	
	@Column(table="anuencia_complemento", name = "sello_digital_anuencia")
	private String selloDigital;
	
	@Column(table="anuencia_complemento", name = "sello_digital_oficio_anuencia")
	private String selloDigitalOficio;
	
	@Column(table="anuencia_complemento", name="cadena_original")
	private String cadenaOriginal;
	
	@Column(table="anuencia_complemento", name="hash_cadena_original")
	private String hashCadenaOriginal;
	
	@Column(table="anuencia_complemento", name="numero_certificado")
	private String numeroCertificado;
	
	@Column(table="anuencia_complemento", name="cadena_original_oficio")
	private String cadenaOriginalOficio;
	
	@Column(table="anuencia_complemento", name="hash_cadena_original_oficio")
	private String hashCadenaOriginalOficio;
	
	@Column(table="anuencia_complemento", name="numero_certificado_oficio")
	private String numeroCertificadoOficio;
	
	@Column(table="anuencia_complemento", name="uuid_sello_digital_anuencia")
	private String uuidSelloDigital;
	
	@Column(table="anuencia_complemento", name="uuid_sello_digital_oficio_anuencia")
	private String uuidSelloDigitalOficio;
	
	@Column(table = "anuencia_complemento", name = "leyenda_dictamen")
	private String leyendaDictamen;
	
	@Column(table = "anuencia_complemento", name = "leyenda_oficio")
	private String leyendaOficio;
	
	@Override
	public Object clone() {
		Anuencia anuencia = null;
		try {
			anuencia = (Anuencia) super.clone();
		} catch (CloneNotSupportedException e) {
			anuencia = new Anuencia();
		}

		anuencia.lotes = this.lotes.stream().map(lote -> {
			return (AnuenciaLote) lote.clone();
		}).collect(Collectors.toSet());

		anuencia.conCopias = this.conCopias.stream().map(ccp -> {
			return (AnuenciaConCopia) ccp.clone();
		}).collect(Collectors.toSet());
		
		anuencia.tipoAnuencia = (TipoAnuencia) this.tipoAnuencia.clone();

		return anuencia;
	}
	
	@Transient
	private String folioTemp;
	
	public String getFolioTemp() {
		String folio = "";
		 if(numeroOficioRespuestaAnuencia != null && numeroOficioRespuestaAnuencia != "") {
			 String folioCambio = numeroOficioRespuestaAnuencia;
			 
			 folio = folioCambio.replace("/DGEITIC", "");
		 }else {
				
				return "";
		 }
	
		return folio;
	}
	
	@Transient
	private String cadenaOriginalTemp; 
	
	@Transient
	private String cadenaOriginalOficioTemp;
	
	public String getCadenaOriginalTemp() {
		String cadena = "";
		String cadenaLotes = "";
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MMM/yyyyHH:mm:ss");
				
		//cadena = "||1.0|"+id+'|'+tipoAnuencia.getCodigo()+'|'+numeroOficioSolicitud+'|'+formatter.format(fechaAutorizacionAnuencia)+'|'+numeroOficioRespuestaAnuencia+'|'+catalogoEntidade.getCodigo();
		//se quitan: 
		//numeroOficioSolicitud
		//fechaAutorizacion
		//numeroOficioRespuesta
		cadena = "||1.0|"+id+'|'+tipoAnuencia.getCodigo()+'|'+catalogoEntidade.getCodigo();
				
		Iterator <AnuenciaLote> it = lotes.iterator();	
		while (it.hasNext()) {
			AnuenciaLote lote = it.next();
			cadenaLotes = cadenaLotes+'|'+lote.getNumeroLote();
			cadenaLotes = cadenaLotes+'|'+lote.getProyecto().getPrograma().getCodigo();
			cadenaLotes = cadenaLotes+'|'+lote.getProyecto().getAreaAdministrativa().getCodigo();
			cadenaLotes = cadenaLotes+'|'+lote.getPartida().getCodigo();
			if (lote.getArticulo() != null) {
				cadenaLotes = cadenaLotes+'|'+lote.getArticulo().getCodigoArticulo();
			}else {
				cadenaLotes = cadenaLotes+'|';
			}
			if (lote.getArticulo() != null) {
				cadenaLotes = cadenaLotes+'|'+lote.getCantidad();
			}else {
				cadenaLotes = cadenaLotes+'|';
			}
			
			cadenaLotes = cadenaLotes+'|'+lote.getUnidadMedida().getDescripcion();		
		}
		cadena = cadena +cadenaLotes;//+"||";
		return cadena;
	}
	
	public String getCadenaOriginalOficioTemp() {
		String cadena = "";		
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MMM/yyyyHH:mm:ss");
		
		//cadena = "||1.0|"+id+'|'+tipoAnuencia.getCodigo()+'|'+numeroOficioSolicitud+'|'+formatter.format(fechaAutorizacionAnuencia)+'|'+catalogoEntidade.getCodigo();
		//se quitan:
		//numeroOficioSolicitud
		//fechaAutorizacion
		cadena = "||1.0|"+id+'|'+tipoAnuencia.getCodigo()+'|'+catalogoEntidade.getCodigo();
		cadena = cadena +'|'+usuarioSolicitante.getAreaAdministrativa().getCodigo()+'|'+usuarioSolicitante.getNombreCompleto().trim();//+"||";
				
		return cadena;
	}
	
	
}
