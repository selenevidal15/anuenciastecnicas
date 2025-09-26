import { Injectable } from '@angular/core';
import {Router} from '@angular/router';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {catchError} from 'rxjs/internal/operators/catchError';
import {Observable, throwError} from 'rxjs';
import {Rol} from '../model/rol';
import {RolDetalle} from '../model/rol-detalle';
import {Config} from '../config/config';

@Injectable({
  providedIn: 'root'
})
export class RolService {
  private urlEndPoint = 'http://localhost:8080/api/rol';

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardarRol(rolDetalle: RolDetalle): Observable<RolDetalle> {

    return this.http.post<RolDetalle>(Config.API_ENDPOINT + '/api/rol', rolDetalle, { headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizarRol(rolDetalle: RolDetalle): Observable<RolDetalle> {

    return this.http.put<RolDetalle>(Config.API_ENDPOINT + '/api/rol/' + rolDetalle.rolDto.id  , rolDetalle, { headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerRoles(): Observable<Rol[]> {

    return this.http.get<Rol[]>(Config.API_ENDPOINT + '/api/rol' , {headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  ActivarDesactivarRol(rol: Rol, estado: boolean): Observable<Rol> {

    return this.http.put<Rol>(Config.API_ENDPOINT + '/api/rol/' + rol.id + '/status'   , rol, { headers: this.header, params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerRol(idRol: number): Observable <Rol> {

    return this.http.get<Rol>(Config.API_ENDPOINT + '/api/rol/' + idRol , {headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  eliminarRol(idRol: number): Observable <Rol> {

    return this.http.delete<Rol>(Config.API_ENDPOINT + '/api/rol/' + idRol , {headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
}
