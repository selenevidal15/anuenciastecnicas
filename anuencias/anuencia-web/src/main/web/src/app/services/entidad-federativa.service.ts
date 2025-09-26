import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, throwError } from 'rxjs';
import { EntidadFederativaDto } from '../model/entidad-federativa-dto';
import { Config } from '../config/config';
import { catchError } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class EntidadFederativaService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) { }

  list(): Observable<EntidadFederativaDto[]> {
    return this.http.get<EntidadFederativaDto[]>(Config.API_ENDPOINT + '/api/entidadFederativa' , {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getById(idEntidadFederativa: number): Observable<EntidadFederativaDto> {
    return this.http.get<EntidadFederativaDto>(Config.API_ENDPOINT + "/api/entidadFederativa/getById/" + idEntidadFederativa, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
