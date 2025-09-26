package mx.gob.tabasco.sa.anuencia.data.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnuenciaDto {
	private Long id;
	private String descripcion;
	private String justificacion;
	private Date fechaSolicitud;
	private String numeroSolicitud;
	private String folioInternoSolicitud;
	private ProcesoDto proceso;
	private EstatusAnuenciaDto estatusAnuenciaDto;
	private TipoAnuenciaDto tipoAnuenciaDto;
	private CatalogoEntidadesDto catalogoEntidadesDto;
	private CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto;
	private String usuarioEnlace;
	private String usuarioSolicitante;
	private String usuarioAutorizaAnuencia;
	private String usuarioFirmaDictamen;
	private String usuarioValidaFirma;
	private String ususarioValidaAnuencia;
	private Boolean preValidacion;
	private Boolean finalizada;
	private BigDecimal montoTotalAnuencia;
	private Integer cantidadLotesAnuencia;
	private Date fechaUltimoMovimiento;
	private String rutaDictamen;
	private String rutaOficio;
	private Long numeroAnuencia; 
	private Boolean activo;

	/* Complemento */
	private Date fechaRecepcionOfiSolicitud;
	private Date fechaOficioSolicitud;
	private String numeroOficioSolicitud;
	private String numeroRequisicion;
	private String numeroSolicitudRequisicion;
	private String numeroAutorizacionAnuencia;
	private Date fechaAutorizacionAnuencia;
	private String numeroOficioRespuestaAnuencia;
	private Date fechaOficioRespuestaAnuencia;
	private Date fechaEntregaOficioRespuestaAnuencia;
	private String numeroEnviosRevision;
	private String descripcionPuestoSoli;
	private String numeroTelSolicitante;
	private String numeroExtensionTelSolicitante;
	private String numeroCelularSolicitante;
	private String correoSolicitante;
	private String descripcionPuestoEnlace;
	private String numeroExtensionTelEnlace;
	private String numeroCelularEnlace;
	private String correoEnlace;
	private Boolean cumpleDocumentos;
	private Boolean cumpleLineamientos;
	private Boolean cumplePrecioMercado;
	private Boolean cumpleFactibilidad;
	private String observacionAutorizacion;
	private Boolean autorizacionPresupuesto;

	/**
	 * Campos para reporte.
	 */
	private String logoOficioVb;
	private String logoOficioDictamen;
	private String logoDictamen;
	private String logoVistoBueno;

	private String usuarioEncabezadoOficioDictamen;
	private String usuarioEncabezadoOficioVistoBueno;
	private String usuarioEncabezadoDictamen;
	private String usuarioEncabezadoVistoBueno;

	private String direccionOficioVistoBueno;
	private String direccionOficioDictamen;
	private String direccionDictamen;
	private String direccionVistoBueno;

	private String telefonoOficioVistoBueno;
	private String telefonoOficioDictamen;
	private String telefonoDictamen;
	private String telefonoVistoBueno;

	private String numeroExtOficioVistoBueno;
	private String numeroExtOficioDictamen;
	private String numeroExtDictamen;
	private String numeroExtVistoBueno;

	private String puestoUsuarioOficioVistoBueno;
	private String puestoUsuarioOficioDictamen;
	private String puestoUsuarioVistoBueno;
	private String puestoUsuarioDictamen;

	private String contenidoPlantillaOficioVistoBueno;
	private String contenidoPlantillaOficioDictamen;

	private String fundamentoLegalDictamen;
	private String fundamentoLegalVistoBueno;

	private String piePlantillaDictamen;
	private String piePlantillaVistoBueno;

	private String notaPlantillaVistoBueno;
	private String notaPlantillaDictamen;

	private String dictamenPlantillaDictamen;
	private String dictamenPlantillaVistoBueno;

	private String cuerpoPlantillaSolicitudDictamen;
	private String cuerpoPlantillaSolicitudVb;
	private String notaPlantillaSolicitudDictamen;
	private String notaPlantillaSolicitudVb;

	// Oficio de solicitud
	private String direccionOficioSolicitud;
	private String telefonoOficioSolicitud;
	private String nombreDestinatarioSolicitud;
	private String nombreDestinatarioAtencionSolicitud;
	private String puestoDestinatarioSolicitud;
	private String puestoDestinatarioAtencionSolicitud;
	
	private String anuenciaOficioRespuestaConCopia;

	// Atributos transient
	private Integer cantidadLotes;
	private BigDecimal totalLotes;

	// PLANTILLA -SOLICITUD CAMPOS NUEVOS.
	private String anuenciaConCopiaSolicitud;
	private String usuarioEncabezadoSolicitud;
	private String usuarioEncabezadoPuestoSolicitud;
	private String logoSolicitud;

	// OFICIO DICTAMEN Y VISTO BUENO CAMPOS NUEVOS.
	private String usuarioNombreCompletoOficioDictamenVb;
	private String entidadFormatoSalidaOficioDictamenVb;
	private String usuarioEncabezadoPuestoOficioDictamenVb;

	// DICTAMEN Y VISTO BUENO CAMPOS NUEVOS.
	private String usuarioNombreCompletoDictamenVb;
	private String usuarioPuestoDictamenVb;
	private String entidadFormatoSalidaDictamenVb;
	private String folioOficioRespuesta;
	private String leyendaSolicitud;
	private String selloDigital;
	private String selloDigitalOficio;
	
	private String cadenaOriginal;
	private String hashCadenaOriginal; 
	private String numeroCertificado;
	private String cadenaOriginalOficio;
	private String hashCadenaOriginalOficio; 
	private String numeroCertificadoOficio;
	
	private String uuidSelloDigital;
	private String uuidSelloDigitalOficio;
	
	private String leyendaDictamen;
	private String leyendaOficio;

}
