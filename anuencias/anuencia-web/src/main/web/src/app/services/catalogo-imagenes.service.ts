import { Injectable } from '@angular/core';
import { Config } from '../config/config';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { CatalogoImagenes } from '../model/catalogo-imagenes';

@Injectable({
  providedIn: 'root'
})
export class CatalogoImagenesService {

authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

header: HttpHeaders = new HttpHeaders({
  'Authorization': this.authorization
});

  constructor(private http: HttpClient) { }

  guardar(formartFile: FormData): Observable<any> {

    return this.http.post<any>(Config.API_ENDPOINT + '/api/catalogoImagenes/guardarImagen/', formartFile,{headers: this.header}).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  guardar1(catalogoImagenes: CatalogoImagenes): Observable<CatalogoImagenes> {
    return this.http.post<CatalogoImagenes>(Config.API_ENDPOINT + '/api/catalogoImagenes' , catalogoImagenes , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(formartFile: FormData): Observable<any> {
    return this.http.put<any>(Config.API_ENDPOINT + '/api/catalogoImagenes/actualizarImagen/', formartFile,{headers: this.header}).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar1(catalogoImagenes: CatalogoImagenes): Observable<CatalogoImagenes> {
    return this.http.put<CatalogoImagenes>(Config.API_ENDPOINT + '/api/catalogoImagenes/' + catalogoImagenes.id , catalogoImagenes , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


  get(id: number): Observable<CatalogoImagenes> {
    return this.http.get<CatalogoImagenes>(Config.API_ENDPOINT + '/api/catalogoImagenes/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listCatalogoImagenes(): Observable<CatalogoImagenes[]> {
    return this.http.get<CatalogoImagenes[]>(Config.API_ENDPOINT + '/api/catalogoImagenes', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  eliminarImagen(catalogoImagen: CatalogoImagenes): Observable<{}>  {
    return this.http.delete(Config.API_ENDPOINT + '/api/catalogoImagenes/eliminarImagen/' + catalogoImagen.id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
