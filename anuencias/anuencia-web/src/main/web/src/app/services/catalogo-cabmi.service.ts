import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {CatalogoCabmi} from '../model/catalogo-cabmis';

@Injectable({
  providedIn: 'root'
})
export class CatalogoCabmiService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  //QA
  url:string='http://10.111.24.48:8000';
  //PRE
  //url:string='https://enlace-pre.tabasco.gob.mx/';

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(cabmi: CatalogoCabmi):Observable<CatalogoCabmi>{
    return this.http.post<CatalogoCabmi>(Config.API_ENDPOINT + '/api/catalogoCabmi/' , cabmi , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  migrarCabmi(): Observable<any>{
    return this.http.get<any>(`${this.url}/apicabmi/` , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  merge(lstCabmi: any): Observable<any>{
    return this.http.post<any>(Config.API_ENDPOINT + '/api/catalogoCabmi/merge', lstCabmi , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<CatalogoCabmi[]> {
    return this.http.get<CatalogoCabmi[]>(Config.API_ENDPOINT + '/api/catalogoCabmi/' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  cambiarEstado(cabmi: CatalogoCabmi, estado: boolean): Observable<CatalogoCabmi> {
    return this.http.put<CatalogoCabmi>(Config.API_ENDPOINT + '/api/catalogoCabmi/cambiarEstado/' + cabmi.id, cabmi, {
      headers: this.header,
      params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
