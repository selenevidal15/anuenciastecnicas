import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Anuencia } from '../model/anuencia';
import { TipoAnuenciaDto } from '../model/tipo-anuencia-dto';
import { CatalogoEntidadesDto } from '../model/catalogo-entidades-dto';
import { CatalogoAreaAdministrativaDto } from '../model/catalogo-area-administrativa-dto';
import { UsuarioFirmante } from '../model/usuario-firmante';
import { Config } from '../config/config';
import { ProcesoNodo } from '../model/proceso-nodo';
import { Proceso } from '../model/proceso';
import { Proveedor } from '../model/proveedor';
import { EstatusAnuenciaDto } from '../model/estatus-anuencia-dto';
import { Usuario } from '../model/usuario';
import { DatePipe } from '@angular/common';
import { MttoService } from './mtto.service';
import { FirmaHash } from '../model/firma-hash';

@Injectable({
  providedIn: 'root'
})
export class AnuenciaService {
  private urlEndPoint = 'http://localhost:8080/api/anuencia';

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  tokenRegistro = Config.tokenRegistro;

  headerCertificado: HttpHeaders = new HttpHeaders({
    'Authorization': this.tokenRegistro
  });

  tokenH: any;


  constructor(private http: HttpClient,
              private datePipe: DatePipe,
              private mttoService: MttoService) { }

  guardarAnuencia(anuencia: Anuencia): Observable<Anuencia> {
    return this.http.post<Anuencia>(Config.API_ENDPOINT + '/api/anuencia', anuencia, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizarAnuencia(anuencia: Anuencia): Observable<Anuencia> {
    this.mttoService.setMttoData(anuencia);

    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/' + anuencia.id, anuencia, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerAnuencia(idAnuencia: Number): Observable<Anuencia> {
    return this.http.get<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/' + idAnuencia, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerAnuenciaByHash(idAnuencia: string): Observable<Anuencia> {
    return this.http.get<Anuencia>(Config.API_ENDPOINT + '/periodoAdministracion/consultaByHash', {
      headers: this.header,
      params: new HttpParams().append('id_anuencia', idAnuencia)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  listAnuencias(): Observable<Anuencia[]> {
    return this.http.get<Anuencia[]>(Config.API_ENDPOINT + '/api/anuencia/listaAnuencia', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerTipoAnuencia(): Observable<TipoAnuenciaDto[]> {

    return this.http.get<TipoAnuenciaDto[]>(Config.API_ENDPOINT + '/api/anuencia/tipoAnuencia', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerEstatusAnuencia(): Observable<EstatusAnuenciaDto[]> {

    return this.http.get<EstatusAnuenciaDto[]>(Config.API_ENDPOINT + '/api/anuencia/estatusAnuencia', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerEntidades(): Observable<CatalogoEntidadesDto[]> {

    return this.http.get<CatalogoEntidadesDto[]>(Config.API_ENDPOINT + '/api/anuencia/catEntidades', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerAreasAdmin(): Observable<CatalogoAreaAdministrativaDto[]> {

    return this.http.get<CatalogoAreaAdministrativaDto[]>(Config.API_ENDPOINT + '/api/anuencia/catAreaAdmin', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  obtenerProveedores(): Observable<Proveedor[]> {

    return this.http.get<Proveedor[]>(Config.API_ENDPOINT + '/api/anuencia/proveedores', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  calificarAnuencia(anuencia: Anuencia, usuario: string): Observable<Anuencia> {
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/calificar/' + anuencia.id, anuencia, {
      headers: this.header,
      params: new HttpParams().append('codigoUsuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  validarParaFirma(anuencia: Anuencia, usuario: string): Observable<Anuencia> {
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/validarParaFirma/' + anuencia.id, anuencia, {
      headers: this.header,
      params: new HttpParams().append('codigoUsuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  firmarDictamen(anuencia: Anuencia, usuario: string): Observable<Anuencia> {
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/firmarDictamen/' + anuencia.id, anuencia, {
      headers: this.header,
      params: new HttpParams().append('codigoUsuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  generarHash(anuencia: Anuencia): Observable<Anuencia>{
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/generarHash/' + anuencia.id, anuencia, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getUsuarioFirmante(usuario: string, numCertificado: string, tipoFirmante: string): Observable<UsuarioFirmante> {
    return this.http.get<UsuarioFirmante>(Config.API_ENDPOINT + '/api/usuarioFirmante/findByUsuario', {
      headers: this.header,
      params: new HttpParams().append('usuario', usuario ? usuario : '')
                              .append('numCertificado', numCertificado ? numCertificado : '')
                              .append('tipoFirmante',tipoFirmante)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  autorizarAnuencia(anuencia: Anuencia, usuario: string): Observable<Anuencia> {
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/autorizar/' + anuencia.id, anuencia, {
      headers: this.header,
      params: new HttpParams().append('codigoUsuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  afectarEstatusAnuencia(idAnuencia: number, actividad: ProcesoNodo, usuario: string): Observable<Proceso> {
    return this.http.put<Proceso>(Config.API_ENDPOINT + '/api/anuencia/afectarEstatus/' + idAnuencia, actividad, {
      headers: this.header,
      params: new HttpParams().append('codigoUsuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  buscarPorEstatus(estatus: string, codigoEntidad:string, usuario: string): Observable<Anuencia[]> {
    return this.http.get<Anuencia[]>(Config.API_ENDPOINT + '/api/anuencia/findByEstatusSql', {
      headers: this.header,
      params: new HttpParams().append('codigoEstatus', estatus)
                              .append('codigoEntidad', codigoEntidad)
                              .append('usuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  buscarPorEntidad(idEntidad: number, usuario: string): Observable<Anuencia[]> {
    return this.http.get<Anuencia[]>(Config.API_ENDPOINT + '/api/anuencia/findByEntidadSql', {
      headers: this.header,
      params: new HttpParams().append('id_entidad', "" + idEntidad)
                              .append('usuario', "" + usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  buscarPorId(idShared: number): Observable<Anuencia> {
    return this.http.get<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/' + idShared, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  cloneVistoBuenoToDictamenTecnico(vistoBueno: Anuencia, proceso: Proceso): Observable<Anuencia> {
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/clone/' + vistoBueno.id, proceso, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  search(numero: number, folio: string, fechaInicio: any, fechaFin: any, idEstatus: any, idTipo: any,
     idEntidad: any, idUsuario: any, idAreaAdmi: any,
     titulo: string, justificacion: string, montoInicial: any, montoFinal: any, isSolicitante: any,
     fechaAutorizacionInicio: any, fechaAutorizacionFin: any): any {

    return this.http.get<Anuencia[]>(Config.API_ENDPOINT + '/api/anuencia/searchSql', {
      headers: this.header,
      params: new HttpParams().append('numero', numero ? numero.toString() : '')
                              .append('folio', folio ? folio : '')
                              .append('fechaInicio', fechaInicio !== undefined && fechaInicio != null  ? fechaInicio.toString() : '')
                              .append('fechaFin', fechaFin !== undefined && fechaFin != null ? fechaFin.toString() : '')
                              .append('estatus', idEstatus && idEstatus !== 0 ? idEstatus.toString() : '')
                              .append('tipo', idTipo && idTipo !== 0 ? idTipo.toString() : '')
                              .append('entidad', idEntidad && idEntidad !== 0 ? idEntidad.toString() : '')
                              .append('usuarioSolicitante', idUsuario && idUsuario !== 0 ? idUsuario.toString() : '')
                              .append('unidadAdministrativa', idAreaAdmi && idAreaAdmi !== 0 ? idAreaAdmi.toString() : '')
                              .append('descripcion', titulo ? titulo.toString() : '')
                              .append('justificacion', justificacion ? justificacion.toString() : '')
                              .append('montoInicial', montoInicial != null && montoFinal !== 0 ? montoInicial.toString() : '')
                              .append('montoFinal', montoFinal != null && montoFinal !== 0 ? montoFinal.toString() : '')
                              .append('isSolicitante', isSolicitante != null ? isSolicitante.toString() : '')
                              .append('fechaAutorizacionInicio', fechaAutorizacionInicio !== undefined && fechaAutorizacionInicio != null ? fechaAutorizacionInicio.toString() : '')
                              .append('fechaAutorizacionFin', fechaAutorizacionFin !== undefined && fechaAutorizacionFin != null ? fechaAutorizacionFin.toString() : '')
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  cancelarAnuencia(idAnuencia: number): Observable<Anuencia> {
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/cancelar/' + idAnuencia, '', {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  finalizarAnuencia(anuencia: Anuencia): Observable<Anuencia> {
    anuencia.finalizada = true;
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/finalizar/' + anuencia.id, anuencia, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  obtenerAreasAdminPorEntidad(idEntidad: number): Observable<CatalogoAreaAdministrativaDto[]> {

    return this.http.get<CatalogoAreaAdministrativaDto[]>(Config.API_ENDPOINT + '/api/anuencia/catAreaAdminByEntidad/' + idEntidad, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  listaAnueniaPorSolicitante(): Observable<Anuencia[]> {
    return this.http.get<Anuencia[]>(Config.API_ENDPOINT + '/api/anuencia/obtener-anuencia-solicitante-sql', {
      headers: this.header,
      params: new HttpParams().append('usuario', sessionStorage.getItem('user'))
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  desValidarAnuencia(anuenciaUpdate: Anuencia, usuario: string): Observable<Anuencia> {
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/desvalidar/' + anuenciaUpdate.id, anuenciaUpdate, {
      headers: this.header
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  consultarAnuencia(numeroAnuencia: string, numeroRequisicion:string): Observable<Anuencia> {
    return this.http.get<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/findByConsulta', {
      headers: this.header,
      params: new HttpParams().append('numeroAnuencia', numeroAnuencia ? numeroAnuencia : '')
                              .append('numeroRequisicion', numeroRequisicion ? numeroRequisicion : '')
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizaFirmaHashMasivo(anuencia: Anuencia, firmaHash: FirmaHash, tipoFirma:string): Observable<Anuencia> {
    return this.http.put<Anuencia>(Config.API_ENDPOINT + '/api/anuencia/firmaHashMasivo/'+ anuencia.id, firmaHash, {
      headers: this.header,
      params: new HttpParams().append('tipoFirma', tipoFirma ? tipoFirma : 'DICTAMEN')
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

}
