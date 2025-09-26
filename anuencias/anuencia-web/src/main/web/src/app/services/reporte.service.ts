import {Injectable} from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from '@angular/common/http';
import {Router} from '@angular/router';
import {Config} from '../config/config';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class ReporteService {
  PDF_WINDOW_OPTS = 'location=0,menubar=0,toolbar=0,status=0,titlebar=0,height=650,width=650,resizable=0';


  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Accept': 'application/json',
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private router: Router) {
  }

  getPdf(id: number, esDetallado: string): Observable<any> {
    return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/pdf/' + id,
      {
        headers: this.header,
        params: new HttpParams().set('modulo', 'ANUENCIA')
                                .set('esDetallado', esDetallado)
      }).
    pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getPdfByQr(id: number, esDetallado: string): Observable<any> {
    return this.http.get<any>(Config.API_ENDPOINT + '/periodoAdministracion/pdf/' + id,
      {
        headers: this.header,
        params: new HttpParams().set('modulo', 'ANUENCIA')
                                .set('esDetallado', esDetallado)
      }).
    pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getOficio(id: number): Observable<any> {
    return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/oficio/' + id,
        {
          headers: this.header
        }).
    pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getOficioByQr(id: number): Observable<any> {
      return this.http.get<any>(Config.API_ENDPOINT + '/periodoAdministracion/oficio/' + id,
          {
            headers: this.header
          }).
      pipe(
          catchError(e => {
            return throwError(e);
          })
      );
    }
    
  getOficioEnAusencia(id: number): Observable<any> {
    return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/oficioEnAusencia/' + id,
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
     * Vista previa del proceso.
     * @param id
     */
    getOficioPrevio(id: number): Observable<any> {

        return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/oficioVistaPrevia/' + id,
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
     * Vista previa del proceso de cambio de reporte de dictamen y visto bueno.
     * @param id
     */
    getPrevioDictamenVistoBueno(id: number): Observable<any> {
        return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/dictamen-Visto-Bueno-Previo/' + id,
            {
                headers: this.header
            }).
        pipe(
            catchError(e => {
                return throwError(e);
            })
        );
    }

  getSolicitud(id: number, esDetallado: string): any {
    return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/solicitud/' + id,
        {
          headers: this.header,
          params: new HttpParams().append('esDetallado', esDetallado)
        }).
    pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }


    getSolicitudPrevio(id: number): any {
        return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/plantilla-solicitud/' + id,
            {
                headers: this.header
            }).
        pipe(
            catchError(e => {
                return throwError(e);
            })
        );
    }

    getOficioFirmado(id: number): Observable<any> {
      return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/oficioFirmado/' + id,
          {
            headers: this.header
          }).
      pipe(
          catchError(e => {
            return throwError(e);
          })
      );
    }

    getOficioFirmadoCGMAIG(id: number): Observable<any> {
      return this.http.get<any>(Config.API_ENDPOINT + '/api/reporte/oficioRespuestaCGMAIG/' + id,
          {
            headers: this.header
          }).
      pipe(
          catchError(e => {
            return throwError(e);
          })
      );
    }
}
