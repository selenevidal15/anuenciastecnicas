import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {PlantillaOficio} from '../model/plantilla-oficio';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {CatalogoPrograma} from '../model/catalogo-programa';

@Injectable({
  providedIn: 'root'
})
export class CatProgramaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }
  list(): Observable<any> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<CatalogoPrograma>(Config.API_ENDPOINT + '/api/catalogoPrograma' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
