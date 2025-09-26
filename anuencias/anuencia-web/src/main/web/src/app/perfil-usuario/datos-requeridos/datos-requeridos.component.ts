import {  Component, Input, OnInit, ViewChild } from '@angular/core';
import {AlertWorkingService} from '../../util/alert-working.service';
import Swal from 'sweetalert2';
import {UsuarioService} from '../../services/usuario.service';
import {Usuario} from '../../model/usuario';
import { PeriodoAdministracionService } from '../../services/periodo-administracion.service';
import {FirmaService} from '../../services/firma-hash.service';
import { Router } from '@angular/router';
import { PermisoService } from '../../services/permiso.service';
import { DominioValidoService } from '../../services/dominio-valido.service';
import { DominioValido } from '../../model/dominio-valido';

@Component({
  selector: 'app-perfil-usuario-datos-requeridos',
  templateUrl: './datos-requeridos.component.html',
  styleUrls: ['./datos-requeridos.component.css']
})

export class PerfilDatosRequeridosComponent implements OnInit{

  usuarioobj: Usuario = new Usuario();
  telefonoPersonal: string;
  telefonoPersonalConfirm: string;
  paso1: boolean = true;
  paso2: boolean = false;
  errorMessage : string;
  loginError: boolean = false;
  codigoVerificacion: string;
  codigoVerificacionStatus: boolean = false;
  uuid: any;
  medioContacto: string;
  medioContactoSeleccionado: string;
  medioContactoHTML: string;
  correoInstitucional: string;
  correoInstitucionalConfirm: string;
  correo: string;
  correoConfirm: string;
  listaDominios: DominioValido[];

  constructor (
                public alertWorkingService: AlertWorkingService,
                public usuarioService: UsuarioService,
                public periodoAdministracionService: PeriodoAdministracionService,
                public firmaService: FirmaService,
                private router: Router,
                public permisoService: PermisoService,
                public dominioValidoService: DominioValidoService
  ){

  }

  ngOnInit() {
    Swal.fire({
      html: 'Cargando...',
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();
       if (sessionStorage.getItem('user') != null && sessionStorage.getItem('access_token') != null && sessionStorage.getItem('access_token') !== '') {
            this.usuarioService.obtenerUsuarioSesion(sessionStorage.getItem('user')).subscribe((response) => {
              this.getUsuario(response.id);
            });
        }
      }
    });

    //validar dominio
    this.dominioValidoService.listActivos().subscribe((data)=>{
        this.listaDominios = data;
      /*if (data.length > 0) {
        this.medioContactoSeleccionado = this.correoInstitucional;
        this.paso1= false;
        this.paso2 = true;
        this.errorMessage = "";
        this.loginError = false;
        console.log("dominio valido");
        return true;
      }else{
        this.errorMessage = "Dominio de correo institucional no válido. ";
        this.loginError = true;
        return false;
      }*/
    }, error =>{

      }
    );
  }

  onNoPreguntar(){
    this.usuarioService.marcarNoPreguntar(this.usuarioobj.id, this.medioContacto).subscribe(
      (data) => {
        this.permisoService.loadPermission(sessionStorage.getItem('user'));
        this.router.navigate(['menu']);
      }, error => {
         console.log("hubo un error al actualizar usuario");
      }
    );
  }

  getUsuario(idUsuario: number) {
    this.usuarioService.obtenerUsuario(idUsuario).subscribe((response) => {
      this.usuarioobj = response;
        /*if (!response.noPreguntarCorreo && !response.correoVerificado){
          this.medioContacto = "EMAIL2";
          this.medioContactoSeleccionado = this.usuarioobj.correo;
          this.medioContactoHTML = this.usuarioobj.correo;
        }*/
      if (response.noPreguntarCorreo == null || response.noPreguntarCorreo == 0 || response.noPreguntarCorreo == undefined){
        if (response.correoVerificado == null || response.correoVerificado == 0
            || response.correo == null || response.correo == ""
            || response.correo == undefined || response.correoVerificado == ""){
              this.medioContacto = "EMAIL2";
              /*this.medioContactoSeleccionado = this.usuarioobj.correo;
              this.medioContactoHTML = this.usuarioobj.correo;*/
            }
      }
      if ( response.correoInstitucionalVerificado == null || response.correoInstitucionalVerificado == 0
          || response.correoinstitucional == null || response.correoinstitucional == ""
          || response.correoinstitucional == undefined || response.correoInstitucionalVerificado == ""
        ){
          this.medioContacto = "EMAIL1";
          /*this.medioContactoSeleccionado = this.usuarioobj.correoinstitucional;
          this.medioContactoHTML = this.usuarioobj.correoinstitucional;*/
        }
      if (response.noPreguntarTelefono == null || response.noPreguntarTelefono == 0 || response.noPreguntarTelefono == undefined){
        if (response.telefonoVerificado == null || response.telefonoVerificado == 0
               ||response.telefono == null || response.telefono == ""
               || response.telefono == undefined || response.telefonoVerificado == ""
            ){
               this.medioContacto = "SMS";
               /*this.medioContactoSeleccionado = this.usuarioobj.telefono;
               this.medioContactoHTML = "********"+this.usuarioobj.telefono.substring(8);*/
            }
       }

      Swal.close();
    });
  }

  onComprobacion(){
    let tipo: string;
    this.firmaService.obtenerToken().subscribe((dataToken) => {
      if (this.medioContacto == "EMAIL1"){
          tipo = "EMAIL";
      }
      if (this.medioContacto == "EMAIL2"){
          tipo = "EMAIL";
      }
      if (this.medioContacto == "SMS"){
          tipo = "SMS" ;
      }
      this.periodoAdministracionService.validaCodigo(this.medioContactoSeleccionado, tipo, this.uuid, this.codigoVerificacion, dataToken.access_token).subscribe(
          (dataValida) => {
            this.alertWorkingService.cerrarAlertWorking();
            if (dataValida.code == "V"){
              console.log("sucess data valida");
              //this.codigoVerificacionStatus = false;
              this.paso1 = false;
              this.paso2 = false;
              //actualizar datos usuario
              if (this.medioContacto == "SMS"){
                this.usuarioobj.telefono = this.telefonoPersonal;
                this.usuarioobj.telefonoVerificado = true;
              }
              if (this.medioContacto == "EMAIL1"){
                this.usuarioobj.correoinstitucional = this.correoInstitucional
                this.usuarioobj.correoInstitucionalVerificado = true;
              }
              if(this.medioContacto == "EMAIL2"){
                this.usuarioobj.correo = this.correo;
                this.usuarioobj.correoVerificado = true;
              }

              this.usuarioService.actualizarUsuario(this.usuarioobj).subscribe(
                (data) => {
                  //consulta permisos
                  this.permisoService.loadPermission(sessionStorage.getItem('user'));
                  //envia a menu
                  this.router.navigate(['menu']);
                }, error => {
                   console.log("hubo un error al actualizar usuario");
                }
              );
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

    }, error => {
      this.alertWorkingService.cerrarAlertWorking();
      //this.codigoVerificacionStatus = true;
      this.errorMessage = error.error.message;
    });
   }
   , error => {
     this.alertWorkingService.cerrarAlertWorking();
     console.log("error datakoten comprobacion");
   });

    //si no cumple
    //this.router.navigate(['login']);
  }

  onOmitir(){
    //consulta permisos
    this.permisoService.loadPermission(sessionStorage.getItem('user'));
    //envia a menu
    this.router.navigate(['menu']);
  }

    enviarCodigoEmail(email){
      let mensaje = "";
      let asunto = "";
      this.firmaService.obtenerToken().subscribe((dataToken) => {
        this.alertWorkingService.alertWorking('Procesando...');
        this.periodoAdministracionService.generaCodigo(email, "EMAIL", dataToken.access_token).subscribe(
            (dataCodigo) => {
              this.firmaService.obtenerToken().subscribe((dataToken2) => {
              this.uuid = dataCodigo.data.uuid;
              asunto = "Confirma tu correo electrónico";
              //asunto = "<strong>Confirma tu correo electrónico";
              /*mensaje = "<span align='center'><h3><strong>Confirma tu correo electrónico</strong></h3></span>";
              mensaje += "<span align='center'><h3><strong>Tu Código es:</strong></h3></span><br>";
              mensaje += "<span align='center'><h3><strong>"+dataCodigo.data.codigo+"</strong></h3></span>";*/

              /*mensaje = "<span align='center'><h3><strong>Confirma tu correo electrónico 2</strong></h3></span>";
              mensaje+= "<table align='center' cellpadding='5' cellspacing='1' border='0'>";
              mensaje+= "<tr><td><h3><strong>Tu Código es: 2</strong></h3></td></tr>";*/
              mensaje+= "<tr><td><h2><strong>Confirma tu correo electrónico<br><br>Tu Código es:<br><br>"+dataCodigo.data.codigo+"</strong></h2></td></tr>";
              mensaje+= "</table>";
              this.periodoAdministracionService.verificacionByEmail(email,asunto, mensaje,
                "NOTIFICACION", dataToken2.access_token).subscribe(
                 (dataVerifica) => {
                    console.log("succes verifica");
                    this.paso1 = false;
                    this.paso2 = true;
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

  onEnviarSMS(){
      let mensaje;
      this.firmaService.obtenerToken().subscribe((dataToken) => {
        this.alertWorkingService.alertWorking('Procesando...');
        this.periodoAdministracionService.generaCodigo(this.telefonoPersonal, "SMS", dataToken.access_token).subscribe(
            (dataCodigo) => {
              this.firmaService.obtenerToken().subscribe((dataToken2) => {
              //enviarcodigo SMS
              this.uuid = dataCodigo.data.uuid;
              mensaje = "Codigo " + dataCodigo.data.codigo;
              this.periodoAdministracionService.verificaNumeroTelefonico(this.usuarioobj.nombreCompleto, this.usuarioobj.curp,
                 this.telefonoPersonal, mensaje, "anuencias", dataToken2.access_token).subscribe(
                 (dataVerifica) => {
                    console.log("succes verifica");
                    this.paso1 = false;
                    this.paso2 = true;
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


  onCodigoVerificacion(){
    if (this.medioContacto == 'SMS'){
        if (this.validaDatosTelefono()){
          this.onEnviarSMS();
        }
    }
    if (this.medioContacto == 'EMAIL1'){
       if (this.validaDatosCorreoInstitucional()){
         this.enviarCodigoEmail(this.correoInstitucional);
       }
    }
    if(this.medioContacto == 'EMAIL2'){
      if (this.validaDatosCorreo()){
        this.enviarCodigoEmail(this.correo);
      }
    }
 }

  validaDatosCorreoInstitucional(): boolean{
    let erEmail = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
    if (this.correoInstitucional == undefined || this.correoInstitucionalConfirm == undefined
         || this.correoInstitucional == null || this.correoInstitucionalConfirm == null){
        this.errorMessage = "Valores requeridos: Correo Institucional  y Confirmar Correo Institucional ";
        this.loginError = true;
        return false;
    }

    if (!String(this.correoInstitucional).match(erEmail)){
        this.errorMessage = "El correo no es valido";
        this.loginError = true;
        return false;
    }


    if (this.correoInstitucional !== this.correoInstitucionalConfirm){
      this.errorMessage = "Los correos no coinciden. ";
      this.loginError = true;
      return false;
    }

    //validar dominio
    //listaDominios
    /*console.log("correo:"+this.correoInstitucional);
    console.log("correoindex:"+this.correoInstitucional.indexOf("@"));
    console.log("cadena"+this.correoInstitucional.substring(this.correoInstitucional.indexOf("@")));*/
    let cadena = this.correoInstitucional.substring(this.correoInstitucional.indexOf("@")+1);
    let resultado = false;
    for (var i=0; i< this.listaDominios.length; i++){
      if(cadena == this.listaDominios[i].dominio){
        resultado = true;
      }
    }

    if (resultado){
      this.medioContactoSeleccionado = this.correoInstitucional;
      return true;
    }
    else{
      this.errorMessage = "Dominio de correo institucional no válido. ";
      this.loginError = true;
      return false;
    }

  }

  validaDatosCorreo(){
    let erEmail = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
    if (this.correo == undefined || this.correoConfirm == undefined
         || this.correo == null || this.correoConfirm == null){
        this.errorMessage = "Valores requeridos: Correo Personal  y Confirmar Correo Personal ";
        this.loginError = true;
        return false;
    }

    if (!String(this.correo).match(erEmail)){
        this.errorMessage = "El correo no es valido";
        this.loginError = true;
        return false;
    }

    if (this.correo !== this.correoConfirm){
          this.errorMessage = "Los correos no coinciden. ";
          this.loginError = true;
          return false;
    }
    else{
        this.medioContactoSeleccionado = this.correo;
        this.paso1= false;
        this.paso2 = true;
        this.errorMessage = "";
        this.loginError = false;
        return true;
    }

  }

  validaDatosTelefono(){
    let erCelular = /^([0-9]{10})$/;

    if (this.telefonoPersonal == undefined || this.telefonoPersonalConfirm == undefined
         || this.telefonoPersonal == null || this.telefonoPersonalConfirm == null){
        this.errorMessage = "Valores requeridos: Teléfono Personal y Confirmar Teléfono Personal ";
        this.loginError = true;
        return false;
    }

    if (!String(this.telefonoPersonal).match(erCelular)){
        this.errorMessage = "El teléfono no es valido";
        this.loginError = true;
        return false;
    }

    if (this.telefonoPersonal !== this.telefonoPersonalConfirm) {
          this.errorMessage = "Los teléfonos no coinciden. ";
          this.loginError = true;
          return false;
    }else{
          this.medioContactoSeleccionado = this.telefonoPersonal;
          let leng = String(this.telefonoPersonal).length;
          this.medioContactoHTML = "*".repeat(leng-2) + String(this.telefonoPersonal).substring(leng-2);
          //this.medioContactoHTML = "********"+String(this.telefonoPersonal).substring(8);
          this.paso1= false;
          this.paso2 = true;
          this.errorMessage = "";
          this.loginError = false;
          return true;
        }
  }

}
