import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { Notificacion } from '../model/notificacion';
import { Usuario } from '../model/usuario';

@Injectable({
  providedIn: 'root'
})
export class SharedDataService {
  /*Atributos para el transporte de el estatus de la anuencia como filtro de busqueda*/
  private stateSource = new BehaviorSubject('');
  currentState = this.stateSource.asObservable();

  /*Atributos para el transporte de el estatus de la anuencia como filtro de busqueda*/
  private notifySource = new BehaviorSubject<Notificacion[]>([]);
  currentNotify= this.notifySource.asObservable();

  /*Atributos para el transporte de el estatus de la anuencia como filtro de busqueda*/
  private idAnuenciaSource = new BehaviorSubject<number>(null);
  currentIdAnuencia= this.idAnuenciaSource.asObservable();

  /*Atributos para el transporte de el usuario de la sesion como filtro de busqueda*/
  private username = new BehaviorSubject<Usuario>(null);
  currentUsername= this.username.asObservable();

  constructor() { }

  setState(state: string) {
    this.stateSource.next(state)
  }

  setNotify(notificaciones: Notificacion[]) {
    this.notifySource.next(notificaciones);
  }

  setidAnuencia(idAnuencia: number) {
    this.idAnuenciaSource.next(idAnuencia);
  }

  setUsuario(usuario: Usuario){
    this.username.next(usuario);
  }
}
