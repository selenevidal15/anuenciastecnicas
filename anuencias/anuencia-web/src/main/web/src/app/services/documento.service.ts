import { Injectable } from '@angular/core';
import { HttpHeaders, HttpClient, HttpParams } from '@angular/common/http';
import { Documento } from '../model/documento';
import { Config } from '../config/config';
import { Observable } from 'rxjs/internal/Observable';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DocumentoService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  guardar(documento: Documento): Observable<Documento> {
    return this.http.post<Documento>(Config.API_ENDPOINT + '/api/documento/guardar', documento, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizar(documento: Documento): Observable<Documento> {
    return this.http.put<Documento>(Config.API_ENDPOINT + '/api/documento/actualizar/' + documento.id, documento, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  cambiarEstado(documento: Documento, estado: boolean): Observable<Documento> {
    return this.http.put<Documento>(Config.API_ENDPOINT + '/api/documento/cambiarEstado/' + documento.id, documento, {
      headers: this.header,
      params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getById(id: number): Observable<Documento> {
    return this.http.get<Documento>(Config.API_ENDPOINT + '/api/documento/getById/' + id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  list(): Observable<Documento[]> {
    return this.http.get<Documento[]>(Config.API_ENDPOINT + '/api/documento/list', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  listaActivos(): Observable<Documento[]> {
    return this.http.get<Documento[]>(Config.API_ENDPOINT + '/api/documento/listaActivos', {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
