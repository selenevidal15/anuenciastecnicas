import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Articulo} from '../model/articulo';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';


@Injectable({
  providedIn: 'root'
})
export class CatalogoArticuloService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  get(id: number): Observable<Articulo> {
    return this.http.get<Articulo>(Config.API_ENDPOINT + '/api/articulo/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  guardar(articulo: Articulo):Observable<Articulo>{
    return this.http.post<Articulo>(Config.API_ENDPOINT + '/api/articulo/' , articulo , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(articulo: Articulo):Observable<Articulo>{
    return this.http.put<Articulo>(Config.API_ENDPOINT + '/api/articulo/' + articulo.id , articulo , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listAll(): Observable<Articulo[]> {
    return this.http.get<Articulo[]>(Config.API_ENDPOINT + '/api/articulo/listAll' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  cambiarEstado(articulo: Articulo, estado: boolean): Observable<Articulo> {
    return this.http.put<Articulo>(Config.API_ENDPOINT + '/api/articulo/cambiarEstado/' + articulo.id, articulo, {
      headers: this.header,
      params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  subirArchivo(formartFile: FormData): Observable<any> {

    return this.http.post<any>(Config.API_ENDPOINT + '/api/articulo/subirArchivo/', formartFile,{headers: this.header}).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }


}
