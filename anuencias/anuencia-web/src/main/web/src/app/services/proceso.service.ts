import { Injectable } from '@angular/core';
import { HttpHeaders, HttpClient, HttpParams } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Proceso } from '../model/proceso';
import { ProcesoNodo } from '../model/proceso-nodo';
import { Config } from '../config/config';
import { Nodo } from '../model/nodo';

@Injectable({
  providedIn: 'root'
})
export class ProcesoService {
  private urlEndPoint = 'http://localhost:8080/api/proceso';
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {

  }

  crear(proceso: Proceso): Observable<Proceso> {
    return this.http.post<Proceso>(Config.API_ENDPOINT + '/api/proceso', proceso,
      {
        headers: this.header
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      )
  }

  realizarActividad(actividad: ProcesoNodo, usuario: string): Observable<Proceso> {
    return this.http.put<Proceso>(Config.API_ENDPOINT + '/api/proceso/realizarActividad', actividad,
      {
        headers: this.header,
        params: new HttpParams().append('codigoUsuario', usuario)
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      )
  }

  creaProcesoNodoDesValida(proceso:Proceso, observacion: string, usuario: string): Observable<Proceso> {
    return this.http.put<Proceso>(Config.API_ENDPOINT + '/api/proceso/creaProcesoNodoDesvalida',  proceso,
      {
        headers: this.header,
        params: new HttpParams().append('observacion',observacion)
                                .append('codigoUsuario', usuario)
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      )
  }

  validarCompuertaExclusiva(compuerta: ProcesoNodo, codigo: string, usuario: string): Observable<Proceso> {
    return this.http.put<Proceso>(Config.API_ENDPOINT + '/api/proceso/validarCompuertaExclusiva', compuerta,
      {
        headers: this.header,
        params: new HttpParams().append('codigoUsuario', usuario).append('codigoValidar', codigo)
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      )
  }

  validarCompuertaEvento(compuerta: ProcesoNodo, evento: string, usuario: string): Observable<Proceso> {
    return this.http.put<Proceso>(Config.API_ENDPOINT + '/api/proceso/validarCompuertaEvento', compuerta,
      {
        headers: this.header,
        params: new HttpParams().append('codigoUsuario', usuario).append('codigoEvento', evento)
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      )
  }

  getEventosCompuerta(compuerta: ProcesoNodo): Observable<Nodo[]> {
    return this.http.get<Nodo[]>(Config.API_ENDPOINT + '/api/flujo/getEventosCompuerta',
      {
        headers: this.header,
        params: new HttpParams().append('compuerta', compuerta.id.toString())
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      )
  }
}
