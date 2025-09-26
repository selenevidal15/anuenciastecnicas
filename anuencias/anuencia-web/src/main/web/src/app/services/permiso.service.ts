import { Injectable } from '@angular/core';
import { Grant } from '../model/grant';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Config } from '../config/config';
import { catchError } from 'rxjs/operators';
import { throwError, Observable, Subscriber } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PermisoService {
  authorization: any;
  header: HttpHeaders;
  currentUser: string = '';
  obsPermisos : Observable<Grant[]>;
  permisos : Grant[] = [];

  constructor(private http: HttpClient) { }

  getPermission(modulo: string, accion: string) : boolean {
    let grant: Grant = new Grant();
    grant.codigoModulo = modulo;
    grant.codigoAccion = accion;

    let authorized = false;
    let match : Grant[] = [];

    if (this.permisos.length > 0) {
      match = this.permisos.filter( permiso => {
        if(permiso.codigoAccion === grant.codigoAccion && permiso.codigoModulo === grant.codigoModulo) {
          return true;
        }else {
          return false;
        }
      });

      if(match.length > 0) {
        authorized = true;
      }else {
        authorized = false;
      }
    }else {
        authorized = false;
    }

    return authorized;
  }

  loadPermission(usuario: string): any {
    this.currentUser = usuario;
    this.authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');
    this. header = new HttpHeaders({
      'Authorization': this.authorization
    });

    this.obsPermisos = this.http.get<Grant[]>(Config.API_ENDPOINT  + '/api/usuario/permisos', {
      headers: this.header,
      params: new HttpParams().set('usuario', this.currentUser)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );

    this.obsPermisos.subscribe((data) => {
        this.permisos = data;
    });
  }
}
