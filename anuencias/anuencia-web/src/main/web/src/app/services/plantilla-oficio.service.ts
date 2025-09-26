import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {PlantillaCopiaOficio} from '../model/plantilla-copia-oficio';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {PlantillaOficio} from '../model/plantilla-oficio';

@Injectable({
  providedIn: 'root'
})
export class PlantillaOficioService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(plantillaOficio: PlantillaOficio): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<PlantillaCopiaOficio>(Config.API_ENDPOINT + '/api/plantillaOficio' , plantillaOficio , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(plantillaOficio: PlantillaOficio): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.put<PlantillaOficio>(Config.API_ENDPOINT + '/api/plantillaOficio/' + plantillaOficio.id , plantillaOficio , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<any> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaOficio>(Config.API_ENDPOINT + '/api/plantillaOficio/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<any> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaOficio>(Config.API_ENDPOINT + '/api/plantillaOficio' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
