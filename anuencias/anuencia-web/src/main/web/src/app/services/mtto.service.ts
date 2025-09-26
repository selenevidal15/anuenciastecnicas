import { Injectable } from '@angular/core';
import { catchError } from 'rxjs/operators';
import { HttpClient, HttpErrorResponse, HttpHeaders } from '@angular/common/http';
import { throwError, Observable } from 'rxjs';
import { Location } from '@angular/common';
import { Config } from '../config/config';

@Injectable({
  providedIn: 'root'
})
export class MttoService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private loc: Location) { }

  getIpAddress() {//Obtener la IP Publica
    return this.http
          .get('http://api.ipify.org?format=json')
          .pipe(
            catchError(this.handleError)
          );
  }

  private handleError(error: HttpErrorResponse) {
    if (error.error instanceof ErrorEvent) {
      // A client-side or network error occurred. Handle it accordingly.
      console.error('An error occurred:', error.error.message);
    } else {
      // The backend returned an unsuccessful response code.
      // The response body may contain clues as to what went wrong,
      console.error(
        `Backend returned code ${error.status}, ` +
        `body was: ${error.error}`);
    }
    // return an observable with a user-facing error message
    return throwError(
      'Something bad happened; please try again later.');
  }

  setMttoData (entity: any) : void {
    const angularRoute = this.loc.path();
    const url = window.location.href;
    const domainAndApp = url.replace(angularRoute, '');

    entity.ipPublica = sessionStorage.getItem('IP_PUBLICA');
    entity.cveUsuarioMtto = sessionStorage.getItem('user');
    entity.cveUsuarioSOMtto = process.env.USERNAME;
    entity.nombreAplicacionMtto = domainAndApp;
    entity.ipPcMtto = sessionStorage.getItem('IP_LOCAL');
    entity.fechaMtto = new Date();
  }

  getRemoteHost() {
    return this.http.get(Config.API_ENDPOINT + '/api/mtto/getRemoteHost', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
}
