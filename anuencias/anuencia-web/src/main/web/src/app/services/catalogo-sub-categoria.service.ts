import {Injectable} from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {SubCategoria} from '../model/sub-categoria';

@Injectable({
  providedIn: 'root'
})
export class CatalogoSubCategoriaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(subCategoria: SubCategoria): Observable<SubCategoria> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<SubCategoria>(Config.API_ENDPOINT + '/api/catalogoSubCategoria', subCategoria, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(subCategoria: SubCategoria): Observable<SubCategoria> {
    return this.http.put<SubCategoria>(Config.API_ENDPOINT + '/api/catalogoSubCategoria/' + subCategoria.id, subCategoria, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getbyCategoria(id: number): Observable<SubCategoria[]> {
    return this.http.get<SubCategoria[]>(Config.API_ENDPOINT + '/api/catalogoSubCategoria/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getbyActivo(): Observable<SubCategoria[]> {
    return this.http.get<SubCategoria[]>(Config.API_ENDPOINT + '/api/catalogoSubCategoria' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  deleteImagen(subCategoria: SubCategoria): Observable<SubCategoria> {
    return this.http.delete<SubCategoria>(Config.API_ENDPOINT + '/api/catalogoSubCategoria/eliminarImagen/' + subCategoria.id, {
      headers: this.header
    }).pipe(
      catchError( e =>{
        return throwError(e);
      }

      )
    )
  }
}
