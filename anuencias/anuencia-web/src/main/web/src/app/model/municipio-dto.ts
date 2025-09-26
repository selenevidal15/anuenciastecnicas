import{EntidadFederativaDto} from './entidad-federativa-dto';

export class MunicipioDto {
  id: number;
  codigo: string;
  descripcion: string;
  activo: any;
  entidadFederativaDto: EntidadFederativaDto;
}
