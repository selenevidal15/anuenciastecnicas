import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import {ModuloAccion} from '../model/modulo-accion';
import {Config} from '../config/config';

@Injectable({
  providedIn: 'root'
})
export class ModuloaccionService {
  private urlEndPoint = 'http://localhost:8080/api/modulo';

  constructor(private http: HttpClient, private router: Router) {
  }

  obtenerModuloAcciones(codigorol: string): Observable<any> {
    let authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

    const header: HttpHeaders = new HttpHeaders({
      'Authorization': authorization
    });
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<ModuloAccion[]>(Config.API_ENDPOINT + '/api/modulo' , {
      headers: header,
      params: new HttpParams().append('codigo_rol', codigorol.toString())
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
}
