import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import { Observable, throwError } from 'rxjs';
import { CatRolAreaAdministrativa } from "../model/cat-rol-area-administrativa";

@Injectable({
  providedIn: 'root'
})
export class CatalogoRolAreaAdministrativaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {

  }

  list(): Observable<CatRolAreaAdministrativa[]> {
    return this.http.get<CatRolAreaAdministrativa[]>(Config.API_ENDPOINT + '/api/catalogoRolAreaAdministrativa' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

}
