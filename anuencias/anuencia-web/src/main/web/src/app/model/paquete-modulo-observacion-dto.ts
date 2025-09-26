import {Observacion} from './observacion';
import {AnuenciaObservacionPaquete} from './anuencia-observacion-paquete';

export class PaqueteModuloObservacionDto {
    paquete: AnuenciaObservacionPaquete = new AnuenciaObservacionPaquete();
    listaAnuencia: Observacion[] = [];
    listaLote: Observacion[];
    listaAnuenciaDocumento: Observacion[] = [];
    listaSubCatDocumento: Observacion[] = [];
}
