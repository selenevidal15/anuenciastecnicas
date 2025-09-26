import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from "@angular/common/http";
import { Router } from "@angular/router";
import { Observable, throwError } from "rxjs";
import { catchError } from 'rxjs/operators';
import { Config } from '../config/config';
import { Programa } from "../model/programa";

@Injectable({
  providedIn: 'root'
})
export class ProgramaService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');
  urlPrograma: string = `${Config.API_ENDPOINT}/api/catalogoPrograma`;

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) { }

  obtenerProgramas(): Observable<Programa[]> {
    return this.http.get<Programa[]>(`${this.urlPrograma}`, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerPrograma(id: number): Observable<Programa> {
    return this.http.get<Programa>(`${this.urlPrograma}/${id}`, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  guardarPrograma(programa: Programa): Observable<Programa> {
    return this.http.post<Programa>(`${this.urlPrograma}/save`, programa, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizarPrograma(programa: Programa): Observable<Programa> {
    return this.http.put<Programa>(`${this.urlPrograma}/update`, programa, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  activarDesactivarPrograma(programa: Programa, estado: boolean): Observable<Programa> {
    return this.http.put<Programa>(`${this.urlPrograma}/activar-desactivar/${programa.id}`, programa, {
      headers: this.header, params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
