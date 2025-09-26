import { Proceso } from './proceso';
import { EstatusAnuenciaDto } from './estatus-anuencia-dto';
import { TipoAnuenciaDto } from './tipo-anuencia-dto';
import { CatalogoEntidadesDto } from './catalogo-entidades-dto';
import { CatalogoAreaAdministrativaDto } from './catalogo-area-administrativa-dto';
import { Big } from 'big.js';
import { Mtto } from './mtto';

export class Anuencia {
  id: number;
  descripcion: string;
  justificacion: string;
  fechaSolicitud: any;
  numeroSolicitud: string;
  folioInternoSolicitud: string;
  proceso: Proceso;
  estatusAnuenciaDto: EstatusAnuenciaDto = new EstatusAnuenciaDto();
  tipoAnuenciaDto: TipoAnuenciaDto;
  catalogoEntidadesDto: CatalogoEntidadesDto;
  catalogoAreaAdministrativaDto: CatalogoAreaAdministrativaDto;
  usuarioEnlace: string;
  usuarioSolicitante: string;
  nombreCompletoUsuarioSolicitante: string;
  usuarioAutorizaAnuencia: string;
  usurioFirmaDictmen: string;
  usuarioValidaFirma: string;
  ususarioValidaAnuencia: string;
  fechaRecepcionOfiSolicitud: any;
  fechaOficioSolicitud: any;
  numeroOficioSolicitud: string;
  numeroRequisicion: string;
  numeroSolicitudRequisicion: string;
  numeroAutorizacionAnuencia: string;
  fechaAutorizacionAnuencia: any;
  numeroOficioRespuestaAnuencia: string;
  fechaOficioRespuestaAnuencia: any;
  fechaEntregaOficioRespuestaAnuencia: any;
  numeroEnviosRevision: string;
  descripcionPuestoSoli: string;
  numeroTelSolicitante: string;
  numeroExtensionTelSolicitante: string;
  numeroCelularSolicitante: string;
  correoSolicitante: String;
  descripcionPuestoEnlace: String;
  numeroExtensionTelEnlace: string;
  numeroCelularEnlace: string;
  correoEnlace: string;
  cumpleDocumentos: boolean;
  cumpleLineamientos: boolean;
  cumplePrecioMercado: boolean;
  cumpleFactibilidad: boolean;
  observacionAutorizacion: string;
  finalizada: boolean;
  montoTotalAnuencia: Big;
  cantidadLotesAnuencia: number;

// CAMPOS PARA Bandeja
  codigoEstatusAnuencia: string;
  formatoSalidaEstatusAnuencia: String;
  fechaMovimiento: any;
  cuentaObservacion: any;
// CAMPOS PARA REPORTE.

  logoOficioVb: string;
  logoOficioDictamen: string;
  logoDictamen: string;
  logoVistoBueno: string;

  usuarioEncabezadoOficioDictamen: string;
  usuarioEncabezadoOficioVistoBueno: string;
  usuarioEncabezadoDictamen: string;
  usuarioEncabezadoVistoBueno: string;

  direccionOficioVistoBueno: string;
  direccionOficioDictamen: string;
  direccionDictamen: string;
  direccionVistoBueno: string;


  telefonoOficioVistoBueno: string;
  telefonoOficioDictamen: string;
  telefonoDictamen: string;
  telefonoVistoBueno: string;

  numeroExtOficioVistoBueno: string;
  numeroExtOficioDictamen: string;
  numeroExtDictamen: string;
  numeroExtVistoBueno: string;

  puestoUsuarioOficioVistoBueno: string;
  puestoUsuarioOficioDictamen: string;
  puestoUsuarioVistoBueno: string;
  puestoUsuarioDictamen: string;

  contenidoPlantillaOficioVistoBueno: string;
  contenidoPlantillaOficioDictamen: string;

  fundamentoLegalDictamen: string;
  fundamentoLegalVistoBueno: string;

  piePlantillaDictamen: string;
  piePlantillaVistoBueno: string;

  notaPlantillaVistoBueno: string;
  notaPlantillaDictamen: string;

  dictamenPlantillaDictamen: string;
  dictamenPlantillaVistoBueno: string;

  cuerpoPlantillaSolicitudDictamen: string;
  cuerpoPlantillaSolicitudVb: string;
  notaPlantillaSolicitudDictamen: string;
  notaPlantillaSolicitudVb: string;

  fechaPlantillaSolicitudDictamen: string;
  fechaPlantillaSolicitudVistoBueno: string;
  fechaPlantillaDictamen: string;
  fechaPlantillaVistoBueno: string;
  fechaPlantillaOficioDictamen: string;
  fechaPlantillaOficioVistoBueno: string;

  totalLotes: Big;
  cantidadLotes: number;

  direccionOficioSolicitud: string;
  telefonoOficioSolicitud: string;
  nombreDestinatarioSolicitud: string;
  nombreDestinatarioAtencionSolicitud: string;
  puestoDestinatarioSolicitud: string;
  puestoDestinatarioAtencionSolicitud: string;
  anuenciaOficioRespuestaConCopia: string;
  preValidacion: boolean;
  autorizacionPresupuesto: boolean;

  // PLANTILLA -SOLICITUD.
  anuenciaConCopiaSolicitud: string;
  usuarioEncabezadoSolicitud: string;
  usuarioEncabezadoPuestoSolicitud: string;
  logoSolicitud: string;

  // OFICIO DICTAMEN Y VISTO BUENO.
  usuarioNombreCompletoOficioDictamenVb: string;
  entidadFormatoSalidaOficioDictamenVb: string;
  usuarioEncabezadoPuestoOficioDictamenVb: string;

  // DICTAMEN Y VISTO BUENO.
  usuarioNombreCompletoDictamenVb: string;
  usuarioPuestoDictamenVb: string;
  entidadFormatoSalidaDictamenVb: string;
  folioOficioRespuesta: string;
  leyendaSolicitud: string;
  selloDigital:string;
  selloDigitalOficio: string;

  cadenaOriginal: string;
  hashCadenaOriginal: string;
  numeroCertificado: string;

  cadenaOriginalOficio: string;
  hashCadenaOriginalOficio: string;
  numeroCertificadoOficio: string;
  rutaDictamen: string;
  rutaOficio: string;
  numeroAnuencia: number;
  activo: boolean;
  uuidSelloDigital: string;
  uuidSelloDigitalOficio: string;
}
