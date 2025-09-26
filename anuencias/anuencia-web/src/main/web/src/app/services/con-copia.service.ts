import { Injectable } from '@angular/core';
import { HttpHeaders, HttpClient } from '@angular/common/http';
import { AnuenciaConCopia } from '../model/anuencia-concopia';
import { Observable, throwError } from 'rxjs';
import { Config } from '../config/config';
import { catchError } from 'rxjs/operators';
import { UsuarioConCopia } from '../model/usuario-concopia';

@Injectable({
  providedIn: 'root'
})
export class ConCopiaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient) { }

  guardarAnuenciaConCopia(anuenciaConcopia: AnuenciaConCopia): Observable<AnuenciaConCopia> {
    return this.http.post<AnuenciaConCopia>(Config.API_ENDPOINT +  '/api/anuenciaConCopia', anuenciaConcopia, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  guardarUsuarioConCopia(usuarioConcopia: UsuarioConCopia): Observable<UsuarioConCopia> {
    return this.http.post<UsuarioConCopia>(Config.API_ENDPOINT +  '/api/usuarioConCopia', usuarioConcopia, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getAnuenciaConCopias(idAnuencia: number): Observable<AnuenciaConCopia[]> {
    return this.http.get<AnuenciaConCopia[]>(Config.API_ENDPOINT +  '/api/anuenciaConCopia/lista/' + idAnuencia.toString(), {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getUsuarioConCopias(usuario: string): Observable<UsuarioConCopia[]> {
    return this.http.get<UsuarioConCopia[]>(Config.API_ENDPOINT +  '/api/usuarioConCopia/lista/' + usuario, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  eliminarUsuarioConCopia(conCopia: UsuarioConCopia): Observable<{}>  {
    return this.http.delete(Config.API_ENDPOINT + '/api/usuarioConCopia/' + conCopia.id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
}
