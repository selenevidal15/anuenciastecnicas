import {Usuario} from './usuario';

export class PlantillaOficio {
    id: number;
    nombreLogo: string;
    usuario: Usuario;
    contenidoPlantilla: string;
    fechaInicioVigencia: string;
    tipo: string;
    idLogo: number;
    activo: boolean;
    leyenda: string;
}
