import { SubCategoriaDocumentoDto } from './sub-categoria-documento';
import {SubCategoria} from './sub-categoria';

export class SubCategoriaDocumentoRequerido {
  id: number;
  opcional: boolean;
  codigoDocumento: string;
  descripcionDocumento:string;
  requiereProveedor: boolean;
  subCategoriaDocumentoDtos: SubCategoriaDocumentoDto [];
  subCategoria: SubCategoria;
  idDocumento: number;
  activo: boolean;
}
