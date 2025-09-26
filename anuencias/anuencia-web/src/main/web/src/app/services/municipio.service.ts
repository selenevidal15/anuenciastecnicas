import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { MunicipioDto } from '../model/municipio-dto';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Config } from '../config/config';
import { catchError } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class MunicipioService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');
  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  list(): Observable<MunicipioDto[]> {
    return this.http.get<MunicipioDto[]>(Config.API_ENDPOINT + '/api/municipio/list', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getByEntidadFederativa(idEntidadFederativa: number): Observable<MunicipioDto[]> {
    return this.http.get<MunicipioDto[]>(Config.API_ENDPOINT + '/api/municipio/getByEntidadFederativa/' + idEntidadFederativa, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getById(idMunicipio: number): Observable<MunicipioDto> {
    return this.http.get<MunicipioDto>(Config.API_ENDPOINT + '/api/municipio/getById/' + idMunicipio, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
