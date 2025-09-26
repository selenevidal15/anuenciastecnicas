import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Usuario} from '../model/usuario';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {PlantillaCopiaOficio} from '../model/plantilla-copia-oficio';

@Injectable({
  providedIn: 'root'
})
export class PlantillaCcpService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

guardar(plantillaOficio: PlantillaCopiaOficio): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<PlantillaCopiaOficio>(Config.API_ENDPOINT + '/api/plantillaCopiaOficio' , plantillaOficio , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  eliminar(id: number): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.delete<PlantillaCopiaOficio>(Config.API_ENDPOINT + '/api/plantillaCopiaOficio/' + id  , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(idAnuencia: number, tipo: string): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaCopiaOficio>(Config.API_ENDPOINT + '/api/plantillaCopiaOficio/' + idAnuencia.toString() , {
      headers: this.header,
        params: new HttpParams().set('tipo', tipo)
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
