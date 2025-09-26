import {Anuencia} from './anuencia';
import {AnuenciaObservacion} from './anuencia-observacion';

export class ParamObservacion {
  modulo: string;
  columna: string;
  idEntidadGenerica: number;
  datoInicial: string;
  anuencia: Anuencia = new Anuencia();
  eventoPivote: string;
  observacion: AnuenciaObservacion;
}
