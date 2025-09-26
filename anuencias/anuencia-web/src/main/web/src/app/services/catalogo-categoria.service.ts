import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {Categoria} from '../model/categoria';
import {Partida} from '../model/partida';

@Injectable({
  providedIn: 'root'
})
export class CatalogoCategoriaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(categoria: Categoria): Observable<Categoria> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<Categoria>(Config.API_ENDPOINT + '/api/catalogoCategoria' , categoria , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(categoria: Categoria): Observable<Categoria> {
    return this.http.put<Categoria>(Config.API_ENDPOINT + '/api/catalogoCategoria/' + categoria.id , categoria , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<Categoria> {
    return this.http.get<Categoria>(Config.API_ENDPOINT + '/api/catalogoCategoria/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(Config.API_ENDPOINT + '/api/catalogoCategoria' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  deleteImagen(categoria: Categoria): Observable<Categoria> {
    return this.http.delete<Categoria>(Config.API_ENDPOINT + '/api/catalogoCategoria/eliminarImagen/' + categoria.id, {
      headers: this.header
    }).pipe(
      catchError( e =>{
        return throwError(e);
      }

      )
    )
  }
}
