import { Injectable } from '@angular/core';
import { HttpHeaders, HttpClient } from '@angular/common/http';
import { SubtipoDocumento } from '../model/subtipo-documento';
import { catchError } from 'rxjs/operators';
import { throwError, Observable } from 'rxjs';
import { Config } from '../config/config';

@Injectable({
  providedIn: 'root'
})
export class SubtipoDocumentoService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  guardar(subtipoDocumento: SubtipoDocumento): Observable<SubtipoDocumento> {
    return this.http.post<SubtipoDocumento>(Config.API_ENDPOINT + '/api/subtipoDocumento', subtipoDocumento, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizar(subtipoDocumento: SubtipoDocumento): Observable<SubtipoDocumento> {
    return this.http.put<SubtipoDocumento>(Config.API_ENDPOINT + '/api/subtipoDocumento/' + subtipoDocumento.id, subtipoDocumento, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    )
  }

  list(): Observable<SubtipoDocumento[]> {
    return this.http.get<SubtipoDocumento[]>(Config.API_ENDPOINT + '/api/subtipoDocumento', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  listAll(): Observable<SubtipoDocumento[]> {
    return this.http.get<SubtipoDocumento[]>(Config.API_ENDPOINT + '/api/subtipoDocumento/listAll', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getById(id: number): Observable<SubtipoDocumento> {
    return this.http.get<SubtipoDocumento>(Config.API_ENDPOINT + '/api/subtipoDocumento/' + id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    )
  }

  getByTipoDocumento(idTipoDocumento: number): Observable<SubtipoDocumento[]> {
    return this.http.get<SubtipoDocumento[]>(Config.API_ENDPOINT + '/api/subtipoDocumento/getByTipoDocumento/' + idTipoDocumento, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    )
  }

  deleteImagen(subTipoDocumento: SubtipoDocumento): Observable<SubtipoDocumento> {
    return this.http.delete<SubtipoDocumento>(Config.API_ENDPOINT + '/api/subtipoDocumento/eliminarImagen/' + subTipoDocumento.id, {
      headers: this.header
    }).pipe(
      catchError( e =>{
        return throwError(e);
      }

      )
    )
  }
}
