import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Proyecto} from '../model/proyecto';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {ProyectoPartida} from '../model/proyecto-partida';

@Injectable({
  providedIn: 'root'
})
export class ProyectoPartidaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(proyectoPartida: ProyectoPartida): Observable<ProyectoPartida> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<ProyectoPartida>(Config.API_ENDPOINT + '/api/proyectoPartida' , proyectoPartida , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(proyectoPartida: ProyectoPartida): Observable<ProyectoPartida> {
    return this.http.put<ProyectoPartida>(Config.API_ENDPOINT + '/api/proyectoPartida/' + proyectoPartida.id , proyectoPartida , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listPorProyecto(id: number): Observable<ProyectoPartida[]> {
    return this.http.get<ProyectoPartida[]>(Config.API_ENDPOINT + '/api/proyectoPartida/' + id , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
