import {Accion} from './accion';

export class ModuloAccion {
  id: number;
  codigo: string;
  descripcion: string ;
  formatoSalida: string;
  url: string;
  logo: string;
  orden: string;
  listaAccionDto: Accion [];
}
