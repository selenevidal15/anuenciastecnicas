import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Usuario} from '../model/usuario';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {Proveedor} from '../model/proveedor';

@Injectable({
  providedIn: 'root'
})
export class ProveedorService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(proveedor: Proveedor): Observable<Proveedor> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<Proveedor>(Config.API_ENDPOINT + '/api/proveedor/' , proveedor , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


  actualizar(proveedor: Proveedor): Observable<Proveedor> {
    return this.http.put<Proveedor>(Config.API_ENDPOINT + '/api/proveedor/' + proveedor.id , proveedor , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<Proveedor> {
    return this.http.get<Proveedor>(Config.API_ENDPOINT + '/api/proveedor/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


  search(textoBuscar: string): Observable<any> {

    return this.http.get<Proveedor>(Config.API_ENDPOINT  + '/api/proveedor/search', {
      headers: this.header,
      params: new HttpParams().set('textoBuscar', textoBuscar)
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


  list(): Observable<Proveedor[]> {
    return this.http.get<Proveedor[]>(Config.API_ENDPOINT + '/api/proveedor/' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


}
