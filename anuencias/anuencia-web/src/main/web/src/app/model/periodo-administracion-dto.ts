import {Usuario} from './Usuario';

export class PeriodoAdministracionDto {
  id: number;
  descripcion: string;
  fechaInicio: any;
  fechaFin: any;
  nombreImagenHeader: string;
  nombreImagenFooter: string;
  nombreImagenLogin: string;
  nombreLogotipoEntidad: string;
  nombreLogotipoEstado: string;
  numeroTelefono: string;
  extensionTelefonica: string;
  direccion: string;
  usuarioDto: Usuario;
  activo: boolean;
}
