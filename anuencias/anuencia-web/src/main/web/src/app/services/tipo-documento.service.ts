import { Injectable } from '@angular/core';
import { HttpHeaders, HttpClient } from '@angular/common/http';
import { TipoDocumento } from '../model/tipo-documento';
import { Config } from '../config/config';
import { catchError } from 'rxjs/operators';
import { throwError, Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class TipoDocumentoService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  guardar(tipoDocumento: TipoDocumento): Observable<TipoDocumento> {
    return this.http.post<TipoDocumento>(Config.API_ENDPOINT + '/api/tipoDocumento', tipoDocumento, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizar(tipoDocumento: TipoDocumento): Observable<TipoDocumento> {
    return this.http.put<TipoDocumento>(Config.API_ENDPOINT + '/api/tipoDocumento/' + tipoDocumento.id, tipoDocumento, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getById(id: number): Observable<TipoDocumento> {
    return this.http.get<TipoDocumento>(Config.API_ENDPOINT + '/api/tipoDocumento/' + id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  list(): Observable<TipoDocumento[]> {
    return this.http.get<TipoDocumento[]>(Config.API_ENDPOINT + '/api/tipoDocumento', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  listAll(): Observable<TipoDocumento[]> {
    return this.http.get<TipoDocumento[]>(Config.API_ENDPOINT + '/api/tipoDocumento/listAll', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }


  deleteImagen(tipoDocumento: TipoDocumento):Observable<TipoDocumento>{
    return this.http.delete<TipoDocumento>(Config.API_ENDPOINT + '/api/tipoDocumento/eliminarImagen/' + tipoDocumento.id,{
      headers:this.header
    }).pipe(
      catchError(e =>{
        return throwError(e);
      })
    )
  }

}
