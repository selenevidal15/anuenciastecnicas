import {TablaColumna} from './tabla-columna';
import {AnuenciaObservacion} from './anuencia-observacion';
import {AnuenciaObservacionPaquete} from './anuencia-observacion-paquete';

export class Observacion {
  tablaColumna: TablaColumna = new TablaColumna();
  anuenciaObservacion: AnuenciaObservacion = new AnuenciaObservacion();
  observacionPaquete: AnuenciaObservacionPaquete = new AnuenciaObservacionPaquete();
  checked =  false;
}
