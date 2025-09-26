import { Usuario } from "./usuario";

export class UsuarioFirmante {
  //idUsuarioFirmante: number;
  id: number;
  //cveUsuario: number;
  usuario: string;
  //nombreUsuario: string;
  nombre: string;
  tituloUsuario: string;
  archivoCerPem: string;
  archivoKeyPem: string;
  archivoPfx: string;
  cerOriginal: string;
  keyOriginal: string;
  contraseniaSat: string;
  cargoUsuarioFirmante: string;
  firmaAsignada: string;
  numCertificado: string;
  vigenciaCertificado: string;
  fechaValidacion: string;
  activo: number;
  catalogoTipoFirma: number;

  descripcionTipoFirma: string;
}
