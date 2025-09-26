import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import {Config} from '../config/config';
import { catchError } from 'rxjs/operators';
import {PeriodoAdministracionDto} from '../model/periodo-administracion-dto';
import {Usuario} from '../model/usuario';


@Injectable({
  providedIn: 'root'
})
export class PeriodoAdministracionService {
configuracionPeriodo: PeriodoAdministracionDto = new PeriodoAdministracionDto();

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  //QA
  //url:string='https://enlace-qa.tabasco.gob.mx/';
  //PRE
  url:string='https://enlace-pre.tabasco.gob.mx/';

  configuracionPeriodo$ :  Observable <PeriodoAdministracionDto> =  this.http.get<PeriodoAdministracionDto>(Config.API_ENDPOINT + '/api/periodoAdministracion/obtenerPeriodo', {
     headers: this.header
   }).pipe(
     catchError(e => {
       return throwError(e);
     })
   );


  constructor(private http: HttpClient) { }

 verificaNumeroTelefonico(usuario: string, curp: string, numero: string, mensaje: string, idSistema: string, token:any){
    return this.http.post<any>(`${this.url}api/v1/sms/enviarsms`,//api/v1/sms/enviarsmssimple
      { usuario: usuario, curp: curp, numero: numero, mensaje: mensaje, id_aplicacion: idSistema }, {
      headers: new HttpHeaders().set('Authorization', `Bearer ${token}`)
                .set('accounts-tabasco', '')
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  verificacionByEmail(cuentaCorreo: string, asunto: string, mensaje: string, idSistema: string, token:any){
    return this.http.post<any>(`${this.url}api/v1/email/enviar-correo-destinatario`,
      { correo: {cuentaCorreo: cuentaCorreo}, tipo: idSistema, asunto: asunto, contenido: mensaje, idSistema: idSistema }, {
      headers: new HttpHeaders().set('Authorization', `Bearer ${token}`)
                .set('accounts-tabasco', '')
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  generaCodigo(destino: string, metodoVerificacion: string, token:any){
    return this.http.post<any>(`${this.url}api/v1/verificacion/genera/codigo`,
    { destino: destino, metodoVerificacion: metodoVerificacion }, {
    headers: new HttpHeaders().set('Authorization', `Bearer ${token}`)
              .set('accounts-tabasco', '')
    }).pipe(
    catchError(e => {
      return throwError(e);
    })
    );
  }

  validaCodigo(destino: string, metodoVerificacion: string, uuid: string, codigo: string, token: any){
    return this.http.post<any>(`${this.url}api/v1/verificacion/valida/codigo`,
      { destino: destino, metodoVerificacion: metodoVerificacion, uuid: uuid, codigo: codigo}, {
      headers: new HttpHeaders().set('Authorization', `Bearer ${token}`)
                .set('accounts-tabasco', '')
      }).pipe(
      catchError(e => {
        return throwError(e);
      })
      );
  }

  resetearContrasenia(idUsuario: number, contraseniaNueva: any): Observable <any>{
    return this.http.put<Usuario>(Config.API_ENDPOINT + '/periodoAdministracion/resetearContrasena/'+ idUsuario, '',
      { headers:this.header,
        params: new HttpParams().set('contrasena_nueva', contraseniaNueva)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

 obtenerUsuario(username: string): Observable<any> {
    return this.http.get<Usuario>(Config.API_ENDPOINT  + '/periodoAdministracion/searchByUsuario', {
      headers: this.header,
      params: new HttpParams().set('usuario', username)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
//Revisar la funcionalidad si no eliminar este codigo
getConfiguracionPeriodo1(){
    this.configuracionPeriodo$.subscribe(
      (data) =>{
      return  this.configuracionPeriodo = data;
      });

  return this.configuracionPeriodo;
}

getConfiguracionPeriodo(): Observable <PeriodoAdministracionDto> {
  return this.http.get<PeriodoAdministracionDto>(Config.API_ENDPOINT + '/periodoAdministracion/obtenerPeriodo', {
   headers: this.header
 }).pipe(
   catchError(e => {
     return throwError(e);
   })
 );
}

/*descargarDocumento(documento: string): Observable<any> {
  return this.http.get<any>(Config.API_ENDPOINT + '/periodoAdministracion/descargarDoc/'+ documento , {headers: this.header,
    params: new HttpParams().set('documento', documento.toString())
  }).pipe(
      catchError(e => {
        return throwError(e);
      })
  );
}*/

}
