import {Injectable} from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {PartidaCategoria} from '../model/partida-categoria';

@Injectable({
  providedIn: 'root'
})
export class PartidaCategoriaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(partidaCategoria: PartidaCategoria): Observable<PartidaCategoria> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<PartidaCategoria>(Config.API_ENDPOINT + '/api/partidaCategoria', partidaCategoria, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(partidaCategoria: PartidaCategoria): Observable<PartidaCategoria> {
    return this.http.put<PartidaCategoria>(Config.API_ENDPOINT + '/api/partidaCategoria/' + partidaCategoria.id, partidaCategoria, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listByCat(idCategoria: number): Observable<PartidaCategoria[]> {
    return this.http.get<PartidaCategoria[]>(Config.API_ENDPOINT + '/api/partidaCategoria/' + idCategoria, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  eliminarpartidaSubcategoria(partidaCategoria: PartidaCategoria): Observable<{}>  {
    return this.http.delete(Config.API_ENDPOINT + '/api/partidaCategoria/eliminarPartidaCategoria/' + partidaCategoria.id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
}
