import { Injectable } from '@angular/core';
import { HttpHeaders, HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { CatalogoColores } from '../model/catalogo-colores';
import { catchError } from 'rxjs/operators';
import { Config } from '../config/config';

@Injectable({
  providedIn: 'root'
})
export class CatalogoColoresService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  guardar(catalogoColores: CatalogoColores): Observable<CatalogoColores> {
    return this.http.post<CatalogoColores>(Config.API_ENDPOINT + '/api/catalogoColores', catalogoColores, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizar(catalogoColores: CatalogoColores): Observable<CatalogoColores> {
    return this.http.put<CatalogoColores>(Config.API_ENDPOINT + '/api/catalogoColores/' + catalogoColores.id, catalogoColores, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getById(id: number): Observable<CatalogoColores> {
    return this.http.get<CatalogoColores>(Config.API_ENDPOINT + '/api/catalogoColores/' + id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  list(): Observable<CatalogoColores[]> {
    return this.http.get<CatalogoColores[]>(Config.API_ENDPOINT + '/api/catalogoColores', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  listAll(): Observable<CatalogoColores[]> {
    return this.http.get<CatalogoColores[]>(Config.API_ENDPOINT + '/api/catalogoColores/listAll', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
}
