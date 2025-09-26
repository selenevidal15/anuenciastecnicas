import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from "@angular/common/http";
import { Router } from "@angular/router";
import { Observable, throwError } from "rxjs";
import { catchError } from 'rxjs/operators';
import { Config } from '../config/config';
import { UsuarioFirmante } from "../model/usuario-firmante";

@Injectable({
  providedIn: 'root'
})
export class UsuarioFirmanteService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');
  urlFirmante: string = `${Config.API_ENDPOINT}/api/usuarioFirmante`;

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) { }

  obtenerFirmantes(): Observable<UsuarioFirmante[]> {
    return this.http.get<UsuarioFirmante[]>(`${this.urlFirmante}/findAll`, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerFirmante(id: number): Observable<UsuarioFirmante> {
    return this.http.get<UsuarioFirmante>(`${this.urlFirmante}/findById/${id}`, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  guardarFirmante(usuarioFirmante: UsuarioFirmante): Observable<UsuarioFirmante> {
    return this.http.post<UsuarioFirmante>(`${this.urlFirmante}/save`, usuarioFirmante, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizarFirmante(usuarioFirmante: UsuarioFirmante): Observable<UsuarioFirmante> {
    return this.http.put<UsuarioFirmante>(`${this.urlFirmante}/update`, usuarioFirmante, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  activarDesactivarFirmante(firmante: UsuarioFirmante, estado: boolean): Observable<UsuarioFirmante> {
    return this.http.put<UsuarioFirmante>(`${this.urlFirmante}/${firmante.id}/status`, firmante, {
      headers: this.header, params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
