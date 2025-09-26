import { Proveedor } from './proveedor';

export class SubCategoriaDocumentoDto {
    id: number;
    idDocumentoRequerido: number;
    idAnuenciaLote: number;
    descripcion: string;
    nombre: string;
    ruta: string;
    fecha: any;
    proveedor: Proveedor;
    requiereProveedor: boolean;
    hashDocumento: string;
    numeroCertificado: string;
    selloDigital: string;
    numeroCertificadoOficio: string;
    selloDigitalOficio: string; 
}
