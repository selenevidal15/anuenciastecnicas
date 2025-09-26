import { UnidadMedida } from "./unidad_medida";
import { SubCategoria } from "./sub-categoria";

export class SubCategoriaUnidadMedida{
  id: number;
  subCategoriaDto: SubCategoria;
  unidadMedidaDto: UnidadMedida;
	activo: boolean;

}
