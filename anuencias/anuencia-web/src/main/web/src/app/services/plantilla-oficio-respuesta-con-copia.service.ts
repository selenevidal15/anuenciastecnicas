import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Router} from '@angular/router';
import {PlantillaOficio} from '../model/plantilla-oficio';
import {Observable, throwError} from 'rxjs';
import {PlantillaCopiaOficio} from '../model/plantilla-copia-oficio';
import {Config} from '../config/config';
import {catchError} from 'rxjs/operators';
import {PlantillaOficioRespuestaConCopia} from '../model/plantilla-oficio-respuesta-con-copia';
import {AnuenciaObservacion} from '../model/anuencia-observacion';

@Injectable({
  providedIn: 'root'
})
export class PlantillaOficioRespuestaConCopiaService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  guardar(respuestaConCopia: PlantillaOficioRespuestaConCopia): Observable<any> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.post<PlantillaOficioRespuestaConCopia>(Config.API_ENDPOINT + '/api/plantillaOficioRespuestaConCopia' , respuestaConCopia , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  actualizar(respuestaConCopia: PlantillaOficioRespuestaConCopia): Observable<PlantillaOficioRespuestaConCopia> {

    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.put<PlantillaOficioRespuestaConCopia>(Config.API_ENDPOINT + '/api/plantillaOficioRespuestaConCopia/' + respuestaConCopia.id , respuestaConCopia , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  eliminar(id: number): Observable<PlantillaOficioRespuestaConCopia> {
        return this.http.delete<PlantillaOficioRespuestaConCopia>(Config.API_ENDPOINT + '/api/plantillaOficioRespuestaConCopia/' + id ,
            {headers: this.header})
            .pipe(
                catchError(e => {
                    return throwError(e);
                })
            );
    }

  get(id: number): Observable<PlantillaOficioRespuestaConCopia> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaOficioRespuestaConCopia>(Config.API_ENDPOINT + '/api/plantillaOficioRespuestaConCopia/' + id, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  list(idPlantilla: number): Observable<PlantillaOficioRespuestaConCopia[]> {
    // tslint:disable-next-line:max-line-length jsdoc-format
    return this.http.get<PlantillaOficioRespuestaConCopia[]>(Config.API_ENDPOINT + '/api/plantillaOficioRespuestaConCopia/lista/' + idPlantilla , {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }
}
