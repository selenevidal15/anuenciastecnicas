import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {AnuenciaDocumentoRequeridoDto} from '../model/anuencia-documento-requeridoDto';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {SubCategoriaDocumentoRequerido} from '../model/sub-categoria-documento-requerido';

@Injectable({
  providedIn: 'root'
})
export class SubCategoriaDocumentoRequeridoService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  guardar(subCategoriaDocumentoRequerido: SubCategoriaDocumentoRequerido): Observable<SubCategoriaDocumentoRequerido> {
    return this.http.post<SubCategoriaDocumentoRequerido>(Config.API_ENDPOINT + '/api/subCategoriaDocumentoRequerido/', subCategoriaDocumentoRequerido, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(subCategoriaDocumentoRequerido: SubCategoriaDocumentoRequerido): Observable<SubCategoriaDocumentoRequerido> {
    return this.http.put<SubCategoriaDocumentoRequerido>(Config.API_ENDPOINT + '/api/subCategoriaDocumentoRequerido/' + subCategoriaDocumentoRequerido.id, subCategoriaDocumentoRequerido, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getById(id: number): Observable<SubCategoriaDocumentoRequerido> {
    return this.http.get<SubCategoriaDocumentoRequerido>(Config.API_ENDPOINT + '/api/subCategoriaDocumentoRequerido/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<SubCategoriaDocumentoRequerido[]> {
    return this.http.get<SubCategoriaDocumentoRequerido[]>(Config.API_ENDPOINT + '/api/subCategoriaDocumentoRequerido', {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
