import{AnuenciaDocumento} from './anuencia-documento'
import{TipoAnuenciaDto} from './tipo-anuencia-dto'

export class AnuenciaDocumentoRequeridoDto {
  id:number;
  opcional: any;
  codigo: string;
  descripcion: string;
  requiereProveedor: boolean;
  nombreArchivo: string;
  anuenciaDocumentoDtos: AnuenciaDocumento [];
  tipoAnuenciaDto: TipoAnuenciaDto;
  idDocumento: number;
  activo: boolean;
  tipoDocumento: string;
}
