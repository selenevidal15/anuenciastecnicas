import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import { CatalogoAreaAdministrativaDto } from '../model/catalogo-area-administrativa-dto';
import { Observable, throwError } from 'rxjs';


@Injectable({
  providedIn: 'root'
})
export class CatalogoAreaAdministrativaService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
});

  constructor(private http: HttpClient, private router: Router) { }

  guardar(catalogoAreaAdministrativaDto: CatalogoAreaAdministrativaDto): Observable<CatalogoAreaAdministrativaDto> {
    return this.http.post<CatalogoAreaAdministrativaDto>(Config.API_ENDPOINT + '/api/catalogoAreaAdministrativa', catalogoAreaAdministrativaDto, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizar(catalogoAreaAdministrativaDto: CatalogoAreaAdministrativaDto): Observable<CatalogoAreaAdministrativaDto> {
    return this.http.put<CatalogoAreaAdministrativaDto>(Config.API_ENDPOINT + "/api/catalogoAreaAdministrativa/" + catalogoAreaAdministrativaDto.id, catalogoAreaAdministrativaDto, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e)
      })
    );
  }

  get(id: number): Observable<CatalogoAreaAdministrativaDto> {
    return this.http.get<CatalogoAreaAdministrativaDto>(Config.API_ENDPOINT + '/api/catalogoAreaAdministrativa/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<CatalogoAreaAdministrativaDto[]> {
    return this.http.get<CatalogoAreaAdministrativaDto[]>(Config.API_ENDPOINT + '/api/catalogoAreaAdministrativa' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listAll(): Observable<CatalogoAreaAdministrativaDto[]> {
    return this.http.get<CatalogoAreaAdministrativaDto[]>(Config.API_ENDPOINT + '/api/catalogoAreaAdministrativa/listAll' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  cambiarEstadoAreaAdministrativa(areaAdministrativa: CatalogoAreaAdministrativaDto, estado: boolean): Observable<CatalogoAreaAdministrativaDto> {
    return this.http.put<CatalogoAreaAdministrativaDto>(Config.API_ENDPOINT + '/api/catalogoAreaAdministrativa/' + areaAdministrativa.id + '/status', areaAdministrativa, {
      headers: this.header,
      params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerAreasAdminPorEntidad(idEntidad: number): Observable<CatalogoAreaAdministrativaDto[]> {

    return this.http.get<CatalogoAreaAdministrativaDto[]>(Config.API_ENDPOINT + '/api/catalogoAreaAdministrativa/catAreaAdminByEntidad/' + idEntidad, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

}
