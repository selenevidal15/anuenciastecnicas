import { Component, Input, OnInit, ViewChild } from '@angular/core';
import { PeriodoAdministracionService } from '../services/periodo-administracion.service';
import { PeriodoAdministracionDto} from '../model/periodo-administracion-dto';
import { UsuarioService} from '../services/usuario.service';
import { FirmaService} from '../services/firma-hash.service';
import Swal from 'sweetalert2';
import { Config } from '../config/config';
import { AlertWorkingService} from '../util/alert-working.service';
import { Router } from '@angular/router';
import { Usuario} from '../model/usuario';


@Component({
  selector: 'app-recupera-contrasenia',
  templateUrl: './recupera-contrasenia.component.html',
  styleUrls: ['./recupera-contrasenia.component.css']
})

export class RecuperaContraseniaComponent implements OnInit{
  rutaImagen: Config = Config.API_ENDPOINT;
  username: string;
  submitted: boolean = false;
  periodoAdministracion: PeriodoAdministracionDto;
  errorMessage: string;
  loginError: boolean = false;
  codigoVerificacion: any;
  codigoVerificacionStatus: boolean = false;
  pass1: Boolean = false;
  pass2: Boolean = false;
  pass3: Boolean = false;
  usuarioobj: Usuario = new Usuario();
  uuid: any;
  telefonoVerificado: Boolean = false;
  correoInstitucionalVerificado: Boolean = false;
  correoVerificado: Boolean = false;
  medioContacto: string;
  medioContactoSeleccionado: string;
  medioContactoHTML: string;
  token: string|undefined;
  mitelefono: string;
  micorreoinstitucional: string;
  micorreo: string;

  constructor(public periodoAdministracionService: PeriodoAdministracionService,
              public alertWorkingService: AlertWorkingService,
              public usuarioService: UsuarioService,
              public firmaService: FirmaService,
              private router: Router,
  ){
    this.token = undefined;
  }

  ngOnInit() {
    this.periodoAdministracionService.getConfiguracionPeriodo()
      .subscribe((data) => {
        this.pass1 = true;
        this.periodoAdministracion = data;
      }, error => {
        Swal.fire({ type: 'error', title: 'Error', position: 'top', text: error.message });
      });
    //console.log('token del captcha: ' + this.token);
  }

  //Método puede servir hacer alguna validación
  //recaptcha haya devuelto la respuesta (token)
  resolved(recaptcha: string) {
    //console.log('respuesta del captcha: ' + this.token);
  }

    verificarUsuario(usuario: string){
        this.medioContacto = "";
        this.periodoAdministracionService.obtenerUsuario(usuario).subscribe((data) => {
          if (data){
              this.usuarioobj = data;

              if (this.usuarioobj.telefonoVerificado){
                 this.telefonoVerificado = true;
                 let leng = this.usuarioobj.telefono.length;
                 this.mitelefono = "*".repeat(leng-2) + this.usuarioobj.telefono.substring(leng-2);
                 //this.mitelefono = "********"+this.usuarioobj.telefono.substring(8);
               }
              if (this.usuarioobj.correoInstitucionalVerificado){
                  this.correoInstitucionalVerificado = true;
                  let dominio2 = this.usuarioobj.correoinstitucional.indexOf("@");
                  this.micorreoinstitucional = this.usuarioobj.correoinstitucional.substring(0,3) + "*".repeat(dominio2 -3) +
                  this.usuarioobj.correoinstitucional.substring(dominio2);
              }
              if (this.usuarioobj.correoVerificado){
                 this.correoVerificado = true;
                 let dominio3 = this.usuarioobj.correo.indexOf("@");
                 this.micorreo = this.usuarioobj.correo.substring(0,3) + "*".repeat( dominio3 -3) +
                 this.usuarioobj.correo.substring(dominio3);
               }
              this.pass1 = false;
              this.pass2 = true;
              this.pass3 = false;
          }
        }, error => {
          this.loginError = true;
          this.errorMessage = error.error.message;
        });
    }

    onMedioSeleccionado(){
      if (this.medioContacto == "SMS"){
          this.enviarCodigoSMS(this.usuarioobj.telefono);
      }else{
          if (this.medioContacto == "EMAIL1"){
            this.enviarCodigoEmail(this.usuarioobj.correoinstitucional);
          }else{
            if (this.medioContacto == "EMAIL2"){
              this.enviarCodigoEmail(this.usuarioobj.correo);
            }else{
              this.loginError = true;
              this.errorMessage = "Debe seleccionar un método";
            }
          }
      }
    }

    setMedioSeleccionado(opcion: string) {
      if (opcion == '1'){
        this.medioContacto = "SMS";
        this.medioContactoSeleccionado = this.usuarioobj.telefono;
        this.medioContactoHTML = this.mitelefono;
      }
      if(opcion == '2'){
         this.medioContacto = "EMAIL1";
         this.medioContactoSeleccionado = this.usuarioobj.correoinstitucional;
         this.medioContactoHTML = this.micorreoinstitucional;
      }
      if (opcion == '3'){
        this.medioContacto = "EMAIL2";
        this.medioContactoSeleccionado = this.usuarioobj.correo;
        this.medioContactoHTML = this.micorreo;
      }

    }

    enviarCodigoEmail(email){
      let mensaje = "";
      let asunto = "";
      this.firmaService.obtenerToken().subscribe((dataToken) => {
        this.alertWorkingService.alertWorking('Procesando...');
        this.periodoAdministracionService.generaCodigo(email, "EMAIL", dataToken.access_token).subscribe(
            (dataCodigo) => {
              this.firmaService.obtenerToken().subscribe((dataToken2) => {
              //enviarcodigo SMS
              this.uuid = dataCodigo.data.uuid;
              asunto = "Confirma tu correo electrónico";
              //asunto = "<strong>Confirma tu correo electrónico";
              //mensaje = "<span align='center'><h3><strong>Confirma tu correo electrónico 1</strong></h3></span>";
              //mensaje += "<span align='center'><h3><strong>Tu Código es 1:</strong></h3></span>";
              mensaje += "<span align='center'><h2><strong>Confirma tu correo electrónico <br><br>Tu Código es:<br><br>"+dataCodigo.data.codigo+"</strong></h2></span>";
              /*mensaje+= "<table align='center' cellpadding='5' cellspacing='1' border='0'>";
              mensaje += "<tr><td><h3><strong>Tu Código es</strong></h3></td></tr>";
              mensaje+=*/
              this.periodoAdministracionService.verificacionByEmail(email,asunto, mensaje,
                "NOTIFICACION", dataToken2.access_token).subscribe(
                 (dataVerifica) => {
                    console.log("succes verifica");
                    this.pass1 = false;
                    this.pass2 = false;
                    this.pass3 = true;
                    this.alertWorkingService.cerrarAlertWorking();
                 }, error => {
                   this.alertWorkingService.cerrarAlertWorking();
                   console.log("error verifica");
                   }
               );
               }, error => {
                 this.alertWorkingService.cerrarAlertWorking();
                 Swal.fire({ type: 'warning', text: error.error.error_description, position: 'top' });
               });
            }, error => {
               this.alertWorkingService.cerrarAlertWorking();
               Swal.fire({
                 type: 'warning',
                 text: 'Error: '+error.error.mensaje,
                 position: 'top',
               });
              }
            );
      }, error => {
        this.alertWorkingService.cerrarAlertWorking();
        Swal.fire({ type: 'warning', text: error.error.error_description, position: 'top' });
      });
    }

    enviarCodigoSMS(numeroTelefonico){
      let mensaje;
      this.firmaService.obtenerToken().subscribe((dataToken) => {
        this.alertWorkingService.alertWorking('Procesando...');
        this.periodoAdministracionService.generaCodigo(numeroTelefonico, "SMS", dataToken.access_token).subscribe(
            (dataCodigo) => {
              this.firmaService.obtenerToken().subscribe((dataToken2) => {
              //enviarcodigo SMS
              this.uuid = dataCodigo.data.uuid;
              mensaje = "Codigo " + dataCodigo.data.codigo;
              this.periodoAdministracionService.verificaNumeroTelefonico(this.usuarioobj.nombreCompleto, this.usuarioobj.curp,
                 this.usuarioobj.telefono, mensaje, "anuencias", dataToken2.access_token).subscribe(
                 (dataVerifica) => {
                    console.log("succes verifica");
                    this.pass1 = false;
                    this.pass2 = false;
                    this.pass3 = true;
                    this.alertWorkingService.cerrarAlertWorking();
                 }, error => {
                   this.alertWorkingService.cerrarAlertWorking();
                   console.log("error verifica");
                   }
               );
               }, error => {
                 this.alertWorkingService.cerrarAlertWorking();
                 Swal.fire({ type: 'warning', text: error.error.error_description, position: 'top' });
               });
            }, error => {
               this.alertWorkingService.cerrarAlertWorking();
               Swal.fire({
                 type: 'warning',
                 text: 'Error: '+error.error.mensaje,
                 position: 'top',
               });
              }
            );
      }, error => {
        this.alertWorkingService.cerrarAlertWorking();
        Swal.fire({ type: 'warning', text: error.error.error_description, position: 'top' });
      });
    }

    onComprobacion(){
      let tipo: string;
      if (this.medioContacto == "EMAIL1"){
          tipo = "EMAIL";
      }
      if (this.medioContacto == "EMAIL2"){
          tipo = "EMAIL";
      }
      if (this.medioContacto == "SMS"){
          tipo = "SMS" ;
      }
      this.firmaService.obtenerToken().subscribe((dataToken) => {
        this.periodoAdministracionService.validaCodigo(this.medioContactoSeleccionado, tipo, this.uuid,
            this.codigoVerificacion,  dataToken.access_token).subscribe(
            (dataValida) => {
              this.alertWorkingService.cerrarAlertWorking();
              if (dataValida.code == "V"){
                console.log("sucess data valida");
                this.codigoVerificacionStatus = false;
                this.pass1 = false;
                this.pass2 = false;
                //envia usuario a session
                sessionStorage.setItem('user', this.usuarioobj.usuario.toString());
                //enviar a resetear contraseña
                this.router.navigate(['resetearContrasenia']);
              }
              if (dataValida.code == "NV"){
                this.errorMessage = "Código no vigente";
                this.codigoVerificacionStatus = true;
              }if (dataValida.code == "NPA"){
                this.errorMessage = "El código de verificación no pertenece a esta aplicación";
                this.codigoVerificacionStatus = true;
              }if (dataValida.code == "FV"){
                this.errorMessage = "Código ya verificado";
                this.codigoVerificacionStatus = true;
              }if (dataValida.code == "NE"){
                this.errorMessage = "No existe el código de verificación o el UUID";
                this.codigoVerificacionStatus = true;
              }
              //iniciar sesion
      }, error => {
        this.alertWorkingService.cerrarAlertWorking();
        console.log("error datavalida comprobacion:");
        this.codigoVerificacionStatus = true;
        this.errorMessage = error.error.message;
      });
     }
     , error => {
       this.alertWorkingService.cerrarAlertWorking();
       console.log("error datakoten comprobacion");
     });
   }

    onSumit() {
      //console.log('token del captcha (submit): ' + this.token);
      if ( this.token == undefined || this.token == ""){
        this.loginError = true;
        this.errorMessage = "El captcha es requerido";
      }else{
          this.loginError = false;
          this.errorMessage = "";
          this.verificarUsuario(this.username);
      }
    }

    cerrar(): void {
        sessionStorage.removeItem('token_type');
        sessionStorage.removeItem('access_token');
        sessionStorage.removeItem('user');
	      localStorage.removeItem('certificate');
        localStorage.removeItem('certificate_name');
        this.router.navigate(['/login']);
    }

}
