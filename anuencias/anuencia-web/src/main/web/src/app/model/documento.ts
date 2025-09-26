import { TipoDocumento } from './tipo-documento';
import { SubtipoDocumento } from './subtipo-documento';

export class Documento {
  id: number;
	codigo: string;
  descripcion: string;
	tipo: TipoDocumento;	
	activo: boolean;
	requiereProveedor: boolean;
	subtipoDocumento: SubtipoDocumento;
}
