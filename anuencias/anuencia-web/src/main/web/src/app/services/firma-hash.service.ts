
import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Anuencia } from '../model/anuencia';
import { Config } from '../config/config';
import { DatePipe } from '@angular/common';
import { MttoService } from './mtto.service';


@Injectable({
  providedIn: 'root'
})
export class FirmaService {    

    authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

    header: HttpHeaders = new HttpHeaders({
      'Authorization': this.authorization
    });

    tokenRegistro = Config.tokenRegistro;

    headerCertificado: HttpHeaders = new HttpHeaders({
      'Authorization': this.tokenRegistro
    }).set('accounts-tabasco','');

    tokenH: any;

    //QA
    //url:string='https://enlace-qa.tabasco.gob.mx/';
    //PRE
    url:string='https://enlace-pre.tabasco.gob.mx/';

    headers: HttpHeaders;

    constructor(private http: HttpClient,
                private datePipe: DatePipe,
                private mttoService: MttoService) {
        this.headers = new HttpHeaders().set('accounts-tabasco', '');
    }

    obtenerToken() {


      //QA
      //const _clientId = "anuencias";
      //let _clientSecret = "518735cc-74db-458d-b05f-aab8f35332aa";
      //PRE
      const _clientId = "anuencias";
      let _clientSecret = "1a75fb40-a8d3-4e4a-8784-b91747f66fa9";
      return this.http.post<any>(`${this.url}security/oauth/accounts-tabasco/token`, { clientSecret: _clientSecret, clientId: _clientId }, {'headers': this.headers }
      ).pipe(
        catchError(e =>{
          return throwError(e);
        })
      );
    }

    validarCertificadoV2(formartFile: FormData): Observable<any> {
      //recibe .cer .key password
      return this.http.post<any>('https://tramites.tabasco.gob.mx/firma-saig/api/certificados', formartFile,{
        headers: this.headerCertificado
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      );
    }

    validarCertificado(formartFile: FormData, token:any): Observable<any> {
      //recibe .cer
      //solo para certificados sat
      return this.http.post<any>(`${this.url}api/v2/firma/valida-cer`, formartFile, {
        headers: new HttpHeaders()
		  .set('Authorization', `Bearer ${token}`)
		  .set('accounts-tabasco', '')
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      );
    }

    validarCertificadoAll(formartFile: FormData, token:any): Observable<any> {
      //recibe .cer
      //para certificados sat u otra unidad certificadora
      return this.http.post<any>(`${this.url}api/v2/firma/valida-all`, formartFile, {
        headers: new HttpHeaders().set('Authorization', `Bearer ${token}`)
								  .set('accounts-tabasco', '')
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      );
    }


    firmaHashMasivaV2(dataForm: FormData, token:any): Observable<any>{
      return this.http.post<any>(`${this.url}api/v2/firma/hash`, dataForm, {
        headers: new HttpHeaders().set('Authorization', `Bearer ${token}`)
								  .set('accounts-tabasco', '')
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      );
    }

    cancelarFirma(uuid: string, token:any): Observable<any>{
      return this.http.post<any>(`${this.url}api/v2/firma/cancelar-firma`, { uuidSello: uuid }, {
        headers: new HttpHeaders().set('Authorization', `Bearer ${token}`)
								  .set('accounts-tabasco', '')
      }).pipe(
        catchError(e => {
          return throwError(e);
        })
      );
    }

}
