import {Injectable} from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import {Router} from '@angular/router';
import {Observacion} from '../model/observacion';
import {AnuenciaObservacion} from '../model/anuencia-observacion';
import {Config} from '../config/config';
import {PaqueteModuloObservacionDto} from '../model/paquete-modulo-observacion-dto';
import {AnuenciaObservacionPaquete} from '../model/anuencia-observacion-paquete';
import {AnuenciaLoteSolventaObservacion} from '../model/anuencia-lote-solventa-observacion';
import {AnuenciaObservacionSolventa} from '../model/anuencia-observacion-solventa';

@Injectable({
  providedIn: 'root'
})
export class ObservacionService {
  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');
  usuario = sessionStorage.getItem('user');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  /**
   * Obtiene la columna y observacion.
   * @param modulo- cadena que indica el modulo desde el que se esta trabajando la observacion.
   * @param columna - Nombre de la columna de base de datos para identificar si esta disponible para observar.
   * @param idEntidadGenerica- id de registro a observar puede ser id documento,anuencia,anuencia lote.
   */
  obtenerObservacionColumna(modulo: string, columna: string , idEntidadGenerica: number): Observable<Observacion> {

      return this.http.get<Observacion>(Config.API_ENDPOINT + '/api/observacion',
      {
        headers: this.header,
        params: new HttpParams()
          .set('codigo_modulo_observacion', modulo)
          .set('columna_desc', columna)
          .set('id_entidad_generica', idEntidadGenerica.toString())
  }).
    pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  /**
   * Metodo para generar una observacion para una columna.
   * @param observacion - Objeto que se va a guardar.
   */
  guardarObservacion(observacion: Observacion): Observable<Observacion> {
    return this.http.post<Observacion>(Config.API_ENDPOINT + '/api/observacion', observacion,
      {headers: this.header})
      .pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  /**
   * Metodo para actualizar la observacion de una columna.
   * @param observacion -objeto que se va actualizar.
   */
  actualizarObservacion(observacion: AnuenciaObservacion): Observable<AnuenciaObservacion> {
    return this.http.put<AnuenciaObservacion>(Config.API_ENDPOINT + '/api/observacion/' + observacion.id , observacion,
      {headers: this.header})
      .pipe(
        catchError(e => {
          return throwError(e);
        })
      );
  }

  /**
   * metodo para eliminar una observacion dada de alta con anterioridad.
   * @param idObservacion- id del la observacion a eliminar.
   */
  eliminarObservacipon(idPaquete: number, idObservacion: number): Observable<AnuenciaObservacion> {
    return this.http.delete<AnuenciaObservacion>(Config.API_ENDPOINT + '/api/observacion/' + idPaquete + '/' + idObservacion ,
      {headers: this.header})
      .pipe(
        catchError(e => {
          return throwError(e);
        })
      );
  }

  obtenerObservacionesColumnas(idAnuencia: number): Observable<PaqueteModuloObservacionDto[]> {

    return this.http.get<PaqueteModuloObservacionDto[]>(Config.API_ENDPOINT + '/api/observacion/obtener-paquete-detalle/' + idAnuencia.toString(),
      {
        headers: this.header
      }).
    pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

    /**
     * Metodo para actualizar un paquete.
     * @param observacion
     */
    actualizarPaquete(paquete: AnuenciaObservacionPaquete): Observable<AnuenciaObservacionPaquete> {
        let usuario = sessionStorage.getItem('user');

        return this.http.put<AnuenciaObservacionPaquete>(Config.API_ENDPOINT + '/api/observacion/paquete/' + paquete.id.toString() , paquete,
            {
                headers: this.header,
                params: new HttpParams().set('usuario', usuario)
            })
            .pipe(
                catchError(e => {
                    return throwError(e);
                })
            );
    }

    obtenerObservacionesSolventar(idAnuencia: number): Observable<AnuenciaObservacion[]> {

        return this.http.get<AnuenciaObservacion[]>(Config.API_ENDPOINT + '/api/observacion/obtener-observaciones-solventa/' + idAnuencia.toString(),
            {
                headers: this.header
            }).
        pipe(
            catchError(e => {
                return throwError(e);
            })
        );
    }

    /**
     * Metodo para actualizar la observacion de la anuencia.
     * @param solventa
     */
    soventarObservacionAnuencia(solventa: AnuenciaObservacionSolventa): Observable<AnuenciaObservacionSolventa> {
        solventa.observacion.usuarioDatoFinal = sessionStorage.getItem('user');

        return this.http.put<AnuenciaObservacionSolventa>(Config.API_ENDPOINT + '/api/observacion/solventa-anuencia' , solventa,
            {headers: this.header, params: new HttpParams().set('usuario', sessionStorage.getItem('user'))})
            .pipe(
                catchError(e => {
                    return throwError(e);
                })
            );
    }

    /**
     * Metodo para actualizar la observacion de la anuencia.
     * @param solventa
     */
    soventarObservacionAnuenciaLote(solventa: AnuenciaLoteSolventaObservacion): Observable<AnuenciaLoteSolventaObservacion> {
        solventa.observacion.usuarioDatoFinal = sessionStorage.getItem('user');
        return this.http.put<AnuenciaLoteSolventaObservacion>(Config.API_ENDPOINT + '/api/observacion/solventa-anuencia-lote' , solventa,
            {headers: this.header, params: new HttpParams().set('usuario', sessionStorage.getItem('user'))})
            .pipe(
                catchError(e => {
                    return throwError(e);
                })
            );
    }

    /**
     * Metodo para actualizar las observaciones a estatus APROBADA O RECHAZADA.
     * @param observacionLista.
     */
    actualizarObservacionMasivo(observacionLista: AnuenciaObservacion [], idPaquete: number, estatus: string): Observable<AnuenciaObservacion[]> {

        // tslint:disable-next-line:max-line-length
        return this.http.put<AnuenciaObservacion[]>(Config.API_ENDPOINT + '/api/observacion/actualizar-masivo-observaciones/' + idPaquete , observacionLista,
            {headers: this.header, params: new HttpParams().set('usuario', sessionStorage.getItem('user')).set('estatus', estatus)})
            .pipe(
                catchError(e => {
                    return throwError(e);
                })
            );
    }


    /**
     * Metodo para saber si hay observaciones sin validar para una anuencia.
     * @param idAnuencia.
     */
    getCountSinValidarObservacion(idAnuencia: number): Observable<any> {

        // tslint:disable-next-line:max-line-length
        return this.http.get<any>(Config.API_ENDPOINT + '/api/observacion/estatus-observacion-verificar/' + idAnuencia ,
            {headers: this.header})
            .pipe(
                catchError(e => {
                    return throwError(e);
                })
            );
    }
}
