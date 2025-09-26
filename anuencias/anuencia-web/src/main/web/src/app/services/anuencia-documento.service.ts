import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpResponse, HttpEvent, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {AnuenciaDocumento} from '../model/anuencia-documento';
import {catchError} from 'rxjs/operators';
import {Config} from '../config/config';
import {AnuenciaDocumentoRequeridoDto} from '../model/anuencia-documento-requeridoDto';
import Swal from 'sweetalert2';
import {AnuenciaObservacion} from '../model/anuencia-observacion';

@Injectable({
  providedIn: 'root'
})
export class AnuenciaDocumentoService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  getDocumentos(idAnuencia: number): Observable<AnuenciaDocumento[]> {

    return this.http.get<AnuenciaDocumento[]>(Config.API_ENDPOINT + '/api/anuenciaDocumento/' + idAnuencia , {headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  public getDocumentosRequeridos(idAnuencia: number, tipo: string): Observable<AnuenciaDocumentoRequeridoDto[]> {

    return this.http.get<AnuenciaDocumentoRequeridoDto[]>(Config.API_ENDPOINT + '/api/anuenciaDocumento/listDocRequerido/' + idAnuencia ,
        {headers: this.header, params: new HttpParams().set('tipo', tipo)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  elimnarDocumento(idAnuenciaDocumento: number, idObservacion: any, columna: string): Observable<{}>  {
    return this.http.delete(Config.API_ENDPOINT + '/api/anuenciaDocumento/eliminarArchivo/' + idAnuenciaDocumento, {
      headers: this.header, params: new HttpParams()
          .set('usuario', sessionStorage.getItem('user'))
          .set('id_observacion', idObservacion != null ? idObservacion.toString(): '')
          .set('columna', columna)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  subirArchivo(formartFile: FormData, idAnuencia:number, idDocRequerido: number): Observable<any> {

    return this.http.post<any>(Config.API_ENDPOINT + '/api/anuenciaDocumento/subirArchivo/', formartFile,{headers: this.header}).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizarHashDocumento(documento: AnuenciaDocumento/*, usuario: string*/): Observable<AnuenciaDocumento> {
    return this.http.put<AnuenciaDocumento>(Config.API_ENDPOINT + '/api/anuenciaDocumento/actualizarHashDocumento/' + documento.id, documento, {
      headers: this.header//,
      //params: new HttpParams().append('codigoUsuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  descargarDocumento1(id: number): Observable<any> {

    return this.http.get<any>(Config.API_ENDPOINT + '/api/anuenciaDocumento/download/'+ id , {headers: this.header,
      params: new HttpParams().set('idDocumento', id.toString())
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getDocumento(idDocumento: number): Observable<AnuenciaDocumento> {

    return this.http.get<AnuenciaDocumento>(Config.API_ENDPOINT + '/api/anuenciaDocumento/getById/' + idDocumento , {headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  validarDocumento(formartFile: FormData): Observable<any> {

    return this.http.post<any>(Config.API_ENDPOINT + '/api/anuenciaDocumento/validarArchivo/' , formartFile , {headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
