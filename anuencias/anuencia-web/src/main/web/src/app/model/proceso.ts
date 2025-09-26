import { ProcesoNodo } from './proceso-nodo';

export class Proceso {
  id: number;
  codigoFlujo: string;
  codigoUsuario: string;
  fechaRegistro: any;
  procesoNodos: ProcesoNodo[];
}
