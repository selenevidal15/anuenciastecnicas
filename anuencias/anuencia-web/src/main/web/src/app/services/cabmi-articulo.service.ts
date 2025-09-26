import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {CabmiArticulo} from '../model/cabmi-articulo';

@Injectable({
  providedIn: 'root'
})
export class CabmiArticuloService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(cabmiArticulo: CabmiArticulo): Observable<CabmiArticulo> {

    return this.http.post<CabmiArticulo>(Config.API_ENDPOINT + '/api/cabmiArticulo' , cabmiArticulo , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(cabmiArticulo: CabmiArticulo): Observable<CabmiArticulo> {
    return this.http.put<CabmiArticulo>(Config.API_ENDPOINT + '/api/cabmiArticulo/' + cabmiArticulo.id , cabmiArticulo , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listPorCabmi(id: number): Observable<CabmiArticulo[]> {
    return this.http.get<CabmiArticulo[]>(Config.API_ENDPOINT + '/api/cabmiArticulo/' + id , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


}
