import {Injectable} from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {SubCategoriaUnidadMedida} from '../model/subcategoria-unidad-medida';

@Injectable({
  providedIn: 'root'
})
export class SubCategoriaUnidadService{
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(subCategoriaUnidad: SubCategoriaUnidadMedida): Observable<SubCategoriaUnidadMedida> {

    return this.http.post<SubCategoriaUnidadMedida>(Config.API_ENDPOINT + '/api/subCategoriaUnidad', subCategoriaUnidad, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


  actualizar(subCategoriaUnidad: SubCategoriaUnidadMedida): Observable<SubCategoriaUnidadMedida> {
    return this.http.put<SubCategoriaUnidadMedida>(Config.API_ENDPOINT + '/api/subCategoriaUnidad/' + subCategoriaUnidad.id, subCategoriaUnidad, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


  listBySubCategoria(idSubCategoria: number): Observable<SubCategoriaUnidadMedida[]> {
    return this.http.get<SubCategoriaUnidadMedida[]>(Config.API_ENDPOINT + '/api/subCategoriaUnidad/' + idSubCategoria, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  eliminarUnidadSubcategoria(subCategoriaUnidad: SubCategoriaUnidadMedida): Observable<{}>  {
    return this.http.delete(Config.API_ENDPOINT + '/api/subCategoriaUnidad/eliminarUnidadSubCategoria/' + subCategoriaUnidad.id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
