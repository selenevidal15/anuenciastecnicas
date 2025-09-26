import Big from 'big.js';
import { UnidadMedida } from './unidad_medida';
import { SubCategoria } from './sub-categoria';
import { Categoria } from './categoria';
import { Proyecto } from './proyecto';
import { Partida } from './partida';
import { Articulo } from './articulo';

export class AnuenciaLote {
  id: number;
	idAnuencia: number;
	numeroLote: number;
	cantidad: number;
  precioUnitario: Big;
  valorUnitario: Big;
	baseCalculoIva: Big;
	iva: Big;
	precioFinal: Big;
	monto: Big;
  descripcionLote: string;
  activo: boolean;
  proyecto: Proyecto = new Proyecto();
  partida: Partida = new Partida();
  articulo: Articulo = new Articulo();
  categoria: Categoria = new Categoria();
  subCategoria: SubCategoria = new SubCategoria();
  descripcionCategoria: string;
  descripcionSubCategoria: string;
  unidadMedidaDto: UnidadMedida = new UnidadMedida();
  descripcionLoteAbrev: string;

}
