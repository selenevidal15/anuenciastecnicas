import { Proveedor } from './proveedor';

export class AnuenciaDocumento {
  id: number;
  nombreDocumento: string;
  idAnuencia: number;
  idDocRequerido: number;
  rutaDocumento: string;
  descripcionDocumento: string;
  fechaDocumento: any;
  descTipoDocumento: string;
  proveedor: Proveedor;
  requiereProveedor: boolean;
  hashDocumento: string;
  numeroCertificado: string;
  selloDigital: string;
  numeroCertificadoOficio: string;
  selloDigitalOficio: string; 
}
