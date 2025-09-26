import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {CatalogoEntidadesDto} from '../model/catalogo-entidades-dto';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';


@Injectable({
  providedIn: 'root'
})
export class CatalogoEntidadService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(catalogoEntidades: CatalogoEntidadesDto): Observable<CatalogoEntidadesDto> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<CatalogoEntidadesDto>(Config.API_ENDPOINT + '/api/catalogoEntidades' , catalogoEntidades , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(catalogoEntidades: CatalogoEntidadesDto): Observable<CatalogoEntidadesDto> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.put<CatalogoEntidadesDto>(Config.API_ENDPOINT + '/api/catalogoEntidades/' + catalogoEntidades.id , catalogoEntidades , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<CatalogoEntidadesDto> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<CatalogoEntidadesDto>(Config.API_ENDPOINT + '/api/catalogoEntidades/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<CatalogoEntidadesDto[]> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<CatalogoEntidadesDto[]>(Config.API_ENDPOINT + '/api/catalogoEntidades' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listAll(): Observable<CatalogoEntidadesDto[]> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<CatalogoEntidadesDto[]>(Config.API_ENDPOINT + '/api/catalogoEntidades/listAll' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  cambiarEstado(entidad: CatalogoEntidadesDto, estado: boolean): Observable<CatalogoEntidadesDto> {
    return this.http.put<CatalogoEntidadesDto>(Config.API_ENDPOINT + '/api/catalogoEntidades/cambiarEstado/' + entidad.id, entidad, {
      headers: this.header,
      params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  deleteImagen(entidad: CatalogoEntidadesDto): Observable<CatalogoEntidadesDto> {
    return this.http.delete<CatalogoEntidadesDto>(Config.API_ENDPOINT + '/api/catalogoEntidades/eliminarImagen/' + entidad.id, {
      headers: this.header
    }).pipe(
      catchError( e =>{
        return throwError(e);
      }

      )
    )
  }
}
