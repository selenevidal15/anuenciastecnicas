import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {PlantillaCopiaOficio} from '../model/plantilla-copia-oficio';
import {Observable, throwError} from 'rxjs';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {PlantillaOficio} from '../model/plantilla-oficio';
import {PlantillaDictamenVb} from '../model/plantilla-dictamen-vb';

@Injectable({
  providedIn: 'root'
})
export class PlantillaDictamenVbService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(plantillaDicvB: PlantillaDictamenVb): Observable<PlantillaDictamenVb> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<PlantillaDictamenVb>(Config.API_ENDPOINT + '/api/plantillaDictamenVistoBueno' , plantillaDicvB , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(plantillaDicvB: PlantillaDictamenVb): Observable<PlantillaDictamenVb> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.put<PlantillaDictamenVb>(Config.API_ENDPOINT + '/api/plantillaDictamenVistoBueno/' + plantillaDicvB.id , plantillaDicvB , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(): Observable<any> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaDictamenVb>(Config.API_ENDPOINT + '/api/plantillaDictamenVistoBueno' , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  get(id: number): Observable<any> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaDictamenVb>(Config.API_ENDPOINT + '/api/plantillaDictamenVistoBueno/' + id , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
