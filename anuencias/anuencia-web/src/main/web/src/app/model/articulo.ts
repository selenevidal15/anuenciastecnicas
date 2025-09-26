import {Partida} from './partida';
import {UnidadMedida} from './unidad_medida';


export class Articulo {
  id: number;
  codigoArticulo: string;
  nombreArticulo: string;
  idPartida: number;
  idUnidadMedida: number;
  activo: boolean;

  partida: Partida;
  unidadMedida: UnidadMedida;

  //campos retornar mensajes
  mensaje: string;
  codigoUnidad: string;
}
