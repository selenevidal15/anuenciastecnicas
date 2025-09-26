import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from "@angular/common/http";
import { Router } from "@angular/router";
import { Observable, throwError } from "rxjs";
import { catchError } from 'rxjs/operators';
import { Config } from '../config/config';

import { TipoFirmante } from '../model/tipo-firmante';

@Injectable({
  providedIn: 'root'
})
export class TipoFirmanteService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');
  urlFirmante: string = `${Config.API_ENDPOINT}/api/tipoFirmante`;

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  obtenerTiposFirmantes(): Observable<TipoFirmante[]> {
    return this.http.get<TipoFirmante[]>(`${this.urlFirmante}/findAll`, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerTipoFirmante(id: number): Observable<TipoFirmante> {
    return this.http.get<TipoFirmante>(`${this.urlFirmante}/findById/${id}`, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
}
