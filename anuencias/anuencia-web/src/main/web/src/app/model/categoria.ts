import {CatalogoColores} from './catalogo-colores';
import {CatalogoImagenes} from './catalogo-imagenes';

export class Categoria {
  id: number;
  descripcion: string;
	orden: number;
	color: string;
	idImagen: number;
    colorDto: CatalogoColores;
    imagenDto: CatalogoImagenes;
    activo: boolean;
}
