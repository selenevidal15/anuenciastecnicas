import {TipoObservacion} from './tipo-observacion';

export class AnuenciaObservacion {
  id: number ;
  idPaqueteObservacion: number;
  idTablaColumna: number;
  idAnuencia: number;
  idAnuenciaLote: number;
  idAnuenciaDocumento: number;
  idSubCatDocumento: number;
  observacion: string;
  justificacion: string;
  datoInicial: string;
  datoFinal: string;
  fechaRegistro: string;
  usuarioRegistro: string;
  modulo: string;
  nombreColumna: string;
  etiquetaColumna: string;
  usuarioDatoFinal: string;
  fechaDatoFinal: string;
  pivoteTipoObservacion: string;
  tipoObservacion: TipoObservacion;
  pivoteIdLote: number;
  codigoEstatusObservacion: string;
  salidaEstatusObservacion: string;
  usuarioApruebaRechaza: string;
  fechaApruebaRechaza: string;

  nombreUsuarioRegistro: string;
  nombreDatoFinal: string;
  nombreApruebaRechaza: string;
}

