import {SubCategoriaDocumentoRequerido} from './sub-categoria-documento-requerido';
import {UnidadMedida} from './unidad_medida';
import {Categoria} from './categoria';
import {CatalogoColores} from './catalogo-colores';
import {CatalogoImagenes} from './catalogo-imagenes';

export class SubCategoria {
	id: number;
	descripcion: string;
	orden: number;
	color: CatalogoColores;
	imagen: CatalogoImagenes;
	categoria: string;
	documentosRequeridos: SubCategoriaDocumentoRequerido[];
	idCategoria: number;
	unidadMedida: UnidadMedida;
	activo: boolean;
}
