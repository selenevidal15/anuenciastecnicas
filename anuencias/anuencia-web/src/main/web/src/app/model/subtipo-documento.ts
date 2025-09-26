import { TipoDocumento } from './tipo-documento';
import { CatalogoImagenes } from './catalogo-imagenes';
import { CatalogoColores } from './catalogo-colores';

export class SubtipoDocumento {
  id: number;
	descripcion: string;
	orden: number;
	tipoDocumento: TipoDocumento;
	color: CatalogoColores;
	imagen: CatalogoImagenes;
  activo: boolean;
}
