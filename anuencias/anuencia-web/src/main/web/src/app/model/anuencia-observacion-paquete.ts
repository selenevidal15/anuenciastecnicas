import {ProcesoNodo} from './proceso-nodo';
import {Proceso} from './proceso';

export class AnuenciaObservacionPaquete {
    id: number;
    estatusPaquete: string;
    formatoSalidaEstatus: string;
    fechaRegistro: string;
    usuarioRegistro: string;
    fechaSolventa: string;
    usuarioSolventa: string;
    fechaEnvio: string;
    usuarioEnvio: string;
    fechaAprueba: string;
    usuarioAprueba: string;
    idAnuencia: number;
    cambioEstatus: string;

    proceso: Proceso = new Proceso();
    compuerta: ProcesoNodo = new ProcesoNodo();
    codigoEvento: string;

    nombreUsuarioRegistro: string;
    nombreUsuarioEnvio: string;
    nombreAprueba: string;
    nombreSolventa: string;
}
