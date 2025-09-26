import {CatalogoEntidadesDto} from './catalogo-entidades-dto';

export class CatalogoAreaAdministrativaDto {
  id: number;
  codigo: string;
  descripcion: string;
  formatoSalida: string;
  activo: boolean;
  titulo_titular: string;
  titular: string;
  puesto: string;
  curp_titular: string;
  rfc_titular: string;
  calle: string;
  numero: string;
  colonia: string;
  localidad: string;
  codigoPostal: string;
  telefonoOficina: string;
  extension: string;
  idEntidad: number;
  formatoSalidaEntidad: string;
  codigoEntidad: string;
  catalogoEntidadesDto: CatalogoEntidadesDto;
  idMunicipio: number;
  descripcionMunicipio: string;
  codigoMunicipio: string;
  idEntidadFederativa: number;
  descripcionEntidadFederativa: string;
  codigoEntidadFederativa: string;
  formatoSalidaHtml: string;
  nivel: number;
  actualizado: boolean;
}
