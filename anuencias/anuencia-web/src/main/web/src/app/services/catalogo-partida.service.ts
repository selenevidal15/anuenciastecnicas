import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {ProyectoPartida} from '../model/proyecto-partida';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {Partida} from '../model/partida';
import {Ejercicio} from '../model/ejercicio';

@Injectable({
  providedIn: 'root'
})
export class CatalogoPartidaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  partidaByCodigo(codigo: string): Observable<Partida> {
    return this.http.get<Partida>(Config.API_ENDPOINT + '/api/partida/byCodigo/' + codigo, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  partidaByCodigoList(codigo: string): Observable<Partida[]> {
    return this.http.get<Partida[]>(Config.API_ENDPOINT + '/api/partida/byCodigoList/' + codigo, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listPartida(): Observable<Partida[]> {
    return this.http.get<Partida[]>(Config.API_ENDPOINT + '/api/partida' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<Partida> {
    return this.http.get<Partida>(Config.API_ENDPOINT + '/api/partida/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getEjercicioVigente(): Observable<Ejercicio> {
      return this.http.get<Ejercicio>(Config.API_ENDPOINT + '/api/proyecto/ejercicio-vigente', {
          headers: this.header
      }).pipe(
          catchError(e => {
              return throwError(e);
          })
      );
  }

  guardar(partida: Partida): Observable<Partida> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<Partida>(Config.API_ENDPOINT + '/api/partida' , partida , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(partida: Partida): Observable<Partida> {
    return this.http.put<Partida>(Config.API_ENDPOINT + '/api/partida/' + partida.id , partida , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

}
