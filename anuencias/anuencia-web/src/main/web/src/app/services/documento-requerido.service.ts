import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Documento} from '../model/documento';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {AnuenciaDocumentoRequeridoDto} from '../model/anuencia-documento-requeridoDto';

@Injectable({
  providedIn: 'root'
})
export class DocumentoRequeridoService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  guardar(documentoRequerido: AnuenciaDocumentoRequeridoDto): Observable<AnuenciaDocumentoRequeridoDto> {
    return this.http.post<AnuenciaDocumentoRequeridoDto>(Config.API_ENDPOINT + '/api/documentoRequerido/', documentoRequerido, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(documentoRequerido: AnuenciaDocumentoRequeridoDto): Observable<AnuenciaDocumentoRequeridoDto> {
    return this.http.put<AnuenciaDocumentoRequeridoDto>(Config.API_ENDPOINT + '/api/documentoRequerido/' + documentoRequerido.id, documentoRequerido, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getById(id: number): Observable<AnuenciaDocumentoRequeridoDto> {
    return this.http.get<AnuenciaDocumentoRequeridoDto>(Config.API_ENDPOINT + '/api/documentoRequerido/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<AnuenciaDocumentoRequeridoDto[]> {
    return this.http.get<AnuenciaDocumentoRequeridoDto[]>(Config.API_ENDPOINT + '/api/documentoRequerido', {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
