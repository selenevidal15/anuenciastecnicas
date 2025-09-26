import { Injectable } from '@angular/core';
import { HttpHeaders, HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Config } from '../config/config';
import { DominioValido } from '../model/dominio-valido';

@Injectable({
  providedIn: 'root'
})

export class DominioValidoService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }
  
  listValido(correo: string): Observable<DominioValido[]> {
    return this.http.get<DominioValido[]>(Config.API_ENDPOINT + '/api/dominioValido/dominio/'+ correo, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  listActivos(): Observable<DominioValido[]> {
    return this.http.get<DominioValido[]>(Config.API_ENDPOINT + '/api/dominioValido', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
