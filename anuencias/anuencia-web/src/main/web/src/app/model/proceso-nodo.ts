import { Nodo } from './nodo';

export class ProcesoNodo {
  id: number;
  idProceso: number;
  nodoDto: Nodo;
  fechaRegistro: any;

  //Atributos que corresponden a las actividades
  codigoAccion: string;
  codigoUsuarioRealiza: string;
  fechaRealiza: any;
  observacion: string;
  codigoTipoActividad: string;

  //Atributos de las compuertas
  codigoUsuarioValida: string;
  fechaValida: any;
  codigoTipoCompuerta: string;
  nombreSecuenciaSalida: string
}
