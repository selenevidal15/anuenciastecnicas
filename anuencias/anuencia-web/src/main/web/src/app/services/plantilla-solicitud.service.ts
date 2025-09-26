import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {PlantillaSolicitud} from '../model/plantilla-solicitud';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {PlantillaOficioRespuestaConCopia} from '../model/plantilla-oficio-respuesta-con-copia';

@Injectable({
  providedIn: 'root'
})
export class PlantillaSolicitudService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(plantillaSolicitud: PlantillaSolicitud): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<PlantillaSolicitud>(Config.API_ENDPOINT + '/api/plantillaSolicitud' , plantillaSolicitud , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(plantillaSolicitud: PlantillaSolicitud): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.put<PlantillaSolicitud>(Config.API_ENDPOINT + '/api/plantillaSolicitud/' + plantillaSolicitud.id , plantillaSolicitud , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<any> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaSolicitud>(Config.API_ENDPOINT + '/api/plantillaSolicitud/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<any> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaSolicitud>(Config.API_ENDPOINT + '/api/plantillaSolicitud' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

    listDefaultConCopia(id: number): Observable<any> {
        // tslint:disable-next-line:max-line-length jsdoc-format
        return this.http.get<PlantillaOficioRespuestaConCopia[]>(Config.API_ENDPOINT + '/api/plantillaSolicitud/copia-solicitud/' + id , {
            headers: this.header
        }).pipe(
            catchError(e => {
                return throwError(e);
            })
        );
    }
}
