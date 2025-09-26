import { Injectable } from '@angular/core';
import * as forge from 'node-forge';

@Injectable({
  providedIn: 'root'
})
export class GestorCertService {

  constructor() { }

  leerArchivo(result: any): any {
    let cerPem: any = result;
    let temporal = cerPem.split(",");
    cerPem = `-----BEGIN CERTIFICATE-----\n${temporal[temporal.length-1]}\n-----END CERTIFICATE-----`;
    let certificado: any = forge.pki.certificateFromPem(cerPem);
    console.log(certificado);
    return certificado;
  }

//   recuperarContenido(result:any){
// 	this.cerPem= result
// 	let temporal = this.cerPem.split(",")
// 	this.cerPem = "-----BEGIN CERTIFICATE-----\n"+cerSplit[cerSplit.length-1]+"\n-----END CERTIFICATE-----";
// 	this.certificado = forge.pki.certificateFromPem(this.cerPem)
// 	console.log(this.certificado)
// }
}
