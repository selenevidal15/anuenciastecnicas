import {Injectable} from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {TipoObservacion} from '../model/tipo-observacion';

@Injectable({
  providedIn: 'root'
})
export class TipoObservacionService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(tipoObservacion: TipoObservacion): Observable<TipoObservacion> {
    return this.http.post<TipoObservacion>(Config.API_ENDPOINT + '/api/tipoObservacion' , tipoObservacion , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(tipoObservacion: TipoObservacion): Observable<TipoObservacion> {
    return this.http.put<TipoObservacion>(Config.API_ENDPOINT + '/api/tipoObservacion/' + tipoObservacion.id , tipoObservacion , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<TipoObservacion> {
    return this.http.get<TipoObservacion>(Config.API_ENDPOINT + '/api/tipoObservacion/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<any> {
    return this.http.get<TipoObservacion>(Config.API_ENDPOINT + '/api/tipoObservacion', {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listAll(): Observable<any> {
    return this.http.get<TipoObservacion>(Config.API_ENDPOINT + '/api/tipoObservacion/listAll', {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

}
