import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { ClasificacionEntidad } from '../model/clasificacion-entidad';
import { Config } from '../config/config';
import { catchError } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class ClasificacionEntidadService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  list(): Observable<ClasificacionEntidad[]> {
    return this.http.get<ClasificacionEntidad[]>(Config.API_ENDPOINT + '/api/clasificacionEntidad/list', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
