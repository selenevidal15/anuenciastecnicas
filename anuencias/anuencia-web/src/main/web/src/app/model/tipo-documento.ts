import { CatalogoImagenes } from './catalogo-imagenes';
import { CatalogoColores } from './catalogo-colores';

export class TipoDocumento {
  id: number;
	descripcion: string;
  orden: number;
  color: CatalogoColores;
  imagen: CatalogoImagenes;
  codigo: string;
  activo: boolean;

}
