import { CatalogoImagenes } from './catalogo-imagenes';

export class CatalogoEntidadesDto {
  id: number;
  codigo: string;
  formatoSalida: string;
  rfc: string;
  descripcionTipoEntidad: string;
  idTipoEntidad: number;
  descripcion: string;
  activo: boolean;  
  logotipo: CatalogoImagenes;
  formatoSalidaHtml: string;
  leyendaAnual: boolean;
  ebsOracle: string;
}
