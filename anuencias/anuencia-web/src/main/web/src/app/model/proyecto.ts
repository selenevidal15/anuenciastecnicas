import {CatalogoAreaAdministrativaDto} from './catalogo-area-administrativa-dto';
import {CatalogoPrograma} from './catalogo-programa';
import {CatalogoEntidadesDto} from './catalogo-entidades-dto';

export class Proyecto {
  id: number;
  codigo: string;
  nombre: string;
  codigoEntidad: string;
  ejercicio: number;
  formatoSalida: string;
  idPrograma: number;
  idAreaAdministrativa: number;
  idEntidad: number;
  gastoCorriente: boolean;

  unidadAdministrativa: CatalogoAreaAdministrativaDto;
  entidad: CatalogoEntidadesDto;
  programa: CatalogoPrograma;
}
