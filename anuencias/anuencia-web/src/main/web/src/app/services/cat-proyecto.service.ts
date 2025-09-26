import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {PlantillaOficio} from '../model/plantilla-oficio';
import {Observable, throwError} from 'rxjs';
import {PlantillaCopiaOficio} from '../model/plantilla-copia-oficio';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {Proyecto} from '../model/proyecto';
import {Ejercicio} from '../model/ejercicio';

@Injectable({
  providedIn: 'root'
})
export class CatProyectoService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(proyecto: Proyecto): Observable<Proyecto> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<Proyecto>(Config.API_ENDPOINT + '/api/proyecto' , proyecto , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(proyecto: Proyecto): Observable<Proyecto> {
    return this.http.put<Proyecto>(Config.API_ENDPOINT + '/api/proyecto/' + proyecto.id , proyecto , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<Proyecto> {
    return this.http.get<Proyecto>(Config.API_ENDPOINT + '/api/proyecto/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<Proyecto[]> {
    return this.http.get<Proyecto[]>(Config.API_ENDPOINT + '/api/proyecto' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

    getEjercicioVigente(): Observable<Ejercicio> {
        return this.http.get<Ejercicio>(Config.API_ENDPOINT + '/api/proyecto/ejercicio-vigente', {
            headers: this.header
        }).pipe(
            catchError(e => {
                return throwError(e);
            })
        );
    }
}
