import {Proyecto} from './proyecto';
import {Partida} from './partida';

export class ProyectoPartida {
    id: number;
    proyecto: Proyecto;
    partida: Partida;
    activo: boolean;
}
