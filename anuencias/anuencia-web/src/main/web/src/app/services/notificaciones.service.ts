import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {Notificaciones} from '../model/Notificaciones';

@Injectable({
  providedIn: 'root'
})
export class AdminNotificacionesService{
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(notificacion: Notificaciones): Observable<Notificaciones> {
    return this.http.post<Notificaciones>(Config.API_ENDPOINT + '/api/adminNotificaciones' , notificacion , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(notificacion: Notificaciones): Observable<Notificaciones> {
    return this.http.put<Notificaciones>(Config.API_ENDPOINT + '/api/adminNotificaciones/' + notificacion.id , notificacion , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<Notificaciones> {
    return this.http.get<Notificaciones>(Config.API_ENDPOINT + '/api/adminNotificaciones/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<Notificaciones[]> {
    return this.http.get<Notificaciones[]>(Config.API_ENDPOINT + '/api/adminNotificaciones' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

}
