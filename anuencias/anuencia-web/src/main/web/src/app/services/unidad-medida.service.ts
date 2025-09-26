import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {UnidadMedida} from '../model/unidad_medida';
@Injectable({
  providedIn: 'root'
})
export class UnidadMedidaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) {
  }

  guardar(unidadMedida: UnidadMedida): Observable<UnidadMedida> {
    return this.http.post<UnidadMedida>(Config.API_ENDPOINT + '/api/unidadMedida' , unidadMedida , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(unidadMedida: UnidadMedida): Observable<UnidadMedida> {
    return this.http.put<UnidadMedida>(Config.API_ENDPOINT + '/api/unidadMedida/' + unidadMedida.id , unidadMedida , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<UnidadMedida> {
    return this.http.get<UnidadMedida>(Config.API_ENDPOINT + '/api/unidadMedida/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<UnidadMedida[]> {
    return this.http.get<UnidadMedida[]>(Config.API_ENDPOINT + '/api/unidadMedida' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listAll(): Observable<UnidadMedida[]> {
    return this.http.get<UnidadMedida[]>(Config.API_ENDPOINT + '/api/unidadMedida/listAll' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
