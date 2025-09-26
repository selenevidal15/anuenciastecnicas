import {Categoria} from './categoria';
import {Partida} from './partida';
import {SubCategoria} from './sub-categoria';

export class PartidaCategoria {
    id: number;
    categoriaDto: Categoria;
    partidaDto: Partida;
    subCategoriaDto: SubCategoria;
    activo: boolean;
}
