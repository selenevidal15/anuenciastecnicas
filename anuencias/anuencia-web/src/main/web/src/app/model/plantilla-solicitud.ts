import {Usuario} from './usuario';

export class PlantillaSolicitud {
    id: number;
    usuarioDestinatario: Usuario;
    usuarioDestinatarioAtencion: Usuario;
    cuerpoPlantilla: string;
    fechaInicioVigencia: string;    
    tipo: string;
    nota: string;
    leyenda: string;
    activo: boolean;
}
