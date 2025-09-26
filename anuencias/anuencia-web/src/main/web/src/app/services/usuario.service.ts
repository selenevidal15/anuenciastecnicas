import { Injectable } from '@angular/core';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Usuario} from '../model/usuario';
import {Config} from '../config/config';
import { ModuloAgrupacion } from '../model/modulo-agrupacion';
import { Notificacion } from '../model/notificacion';

@Injectable({
  providedIn: 'root'
})
export class UsuarioService {
  private urlEndPoint = 'http://localhost:8080/api/usuario';

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  obtenerUsuarios(): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<Usuario>(Config.API_ENDPOINT + '/api/usuario' , {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerUsuario(idUsuario: number ): Observable<any> {

    return this.http.get<Usuario>(Config.API_ENDPOINT + '/api/usuario/' + idUsuario, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  marcarNoPreguntar(idUsuario: number, medioContacto: string): Observable<any>{
    return this.http.put<Usuario>(Config.API_ENDPOINT + '/api/usuario/noPreguntar/' + idUsuario , '', {
      headers: this.header,
      params: new HttpParams().set('medioContacto', medioContacto)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }																							   
  guardarUsuario(usuario: Usuario ): Observable<any> {

    return this.http.post<Usuario>(Config.API_ENDPOINT + '/api/usuario' , usuario, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizarUsuario(usuario: Usuario ): Observable<any> {

    return this.http.put<Usuario>(Config.API_ENDPOINT + '/api/usuario' , usuario, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizarContrasenaUsuario(idUsuario: number , contrasenaNueva: string): Observable<any> {

    return this.http.put<Usuario>(Config.API_ENDPOINT + '/api/usuario/' + idUsuario , '', {
      headers: this.header,
      params: new HttpParams().set('contrasena_nueva', contrasenaNueva)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerUsuarioRol(username: string): Observable<any> {

    return this.http.get<Usuario>(Config.API_ENDPOINT  + '/api/usuario/rol', {
      headers: this.header,
      params: new HttpParams().set('usuario', username)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerMenuUsuario(username: string): Observable<ModuloAgrupacion[]> {

    return this.http.get<ModuloAgrupacion[]>(Config.API_ENDPOINT  + '/api/usuario/menu', {
      headers: this.header,
      params: new HttpParams().set('usuario', username)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerMonitor(estatus: string, user: string): Observable<number> {
    return this.http.get<number>(Config.API_ENDPOINT  + '/api/anuencia/cuentaEstatus', {
      headers: this.header,
      params: new HttpParams().set('codigoEstatus', estatus). set('usuario', user)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerNotificaciones(username: string): Observable<Notificacion[]> {
    return this.http.get<Notificacion[]>(Config.API_ENDPOINT  + '/api/notificacion/findByDestinatario', {
      headers: this.header,
      params: new HttpParams().set('destinatario', username)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerNotificacionesLastDate(username: string, fecha: any): Observable<Notificacion[]> {
    return this.http.get<Notificacion[]>(Config.API_ENDPOINT  + '/api/notificacion/findByDestinatarioLastDate', {
      headers: this.header,
      params: new HttpParams().set('destinatario', username).set('lastDate', fecha)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  guardarNotificacion(notificacion: Notificacion): Observable<Notificacion> {
    return this.http.post<Notificacion>(Config.API_ENDPOINT + '/api/notificacion' , notificacion, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  marcarNotificacionLeido(notificacion: Notificacion): Observable<Notificacion> {
    return this.http.put<Notificacion>(Config.API_ENDPOINT + '/api/notificacion/marcarLeido', notificacion, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  search(nombre: string): Observable<any> {

    return this.http.get<Usuario>(Config.API_ENDPOINT  + '/api/usuario/search', {
      headers: this.header,
      params: new HttpParams().set('nombre', nombre)
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  searchByNombreCompleto(nombre: string): Observable<any> {
    return this.http.get<Usuario>(Config.API_ENDPOINT  + '/api/usuario/searchByNombreCompleto', {
      headers: this.header,
      params: new HttpParams().set('nombre', nombre)
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  obtenerUsuarioSesion(username: string): Observable<any> {

    return this.http.get<Usuario>(Config.API_ENDPOINT  + '/api/usuario/searchByUsuario', {
      headers: this.header,
      params: new HttpParams().set('usuario', username)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  ActivarDesactivarUsuario(usuario: Usuario, estado: boolean): Observable<Usuario> {

    return this.http.put<Usuario>(Config.API_ENDPOINT + '/api/usuario/' + usuario.id + '/status'   , usuario, { headers: this.header, params: new HttpParams().set('estado', String(estado))
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  deleteImagen(usuario: Usuario): Observable<Usuario> {
    return this.http.delete<Usuario>(Config.API_ENDPOINT + '/api/usuario/eliminarImagen/' + usuario.id, {
      headers: this.header
    }).pipe(
      catchError( e =>{
        return throwError(e);
      }

      )
    )
  }
}
