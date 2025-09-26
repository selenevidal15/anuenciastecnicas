import {AfterViewInit, Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import {ModalConfirmaVerificaService} from './modal-confirmar-verificar.service';
import {AlertWorkingService} from '../../util/alert-working.service';
import {UsuarioService} from '../../services/usuario.service';
import {Usuario} from '../../model/usuario';
import { PeriodoAdministracionService } from '../../services/periodo-administracion.service';
import {FirmaService} from '../../services/firma-hash.service';
import Swal from 'sweetalert2';
import { DominioValidoService } from '../../services/dominio-valido.service';
import { DominioValido } from '../../model/dominio-valido';

@Component({
  selector: 'app-confirmar-verificar',
  templateUrl: './confirmar-verificar.component.html',
  styleUrls: ['./confirmar-verificar.component.css']
})
export class ConfirmarVerificarComponent implements OnInit {
   @Input() medioContactoReceive: string = null;
   @Input() medioContactoSeleccionadoRec: string = null;
   @Output() refreshDataSourceUsuario = new EventEmitter<any>();
   
   usuarioobj: Usuario = new Usuario();
   //username: any;
   telefonoNuevo: any;
   confirmarTelefono: any;
   correoInstitucionalNuevo: any;
   confirmarCorreoInstitucional: any;
   correoNuevo: any;
   confirmarCorreo: any;
   uuid: any;
   errorMessage : string;
   msgError: boolean = false;
   paso1: boolean = true;
   paso2: boolean = false;
   medioContactoSeleccionado : any;
   codigoVerificacion: any;
   codigoVerificacionStatus: boolean = false;
   listaDominios: DominioValido[];

    constructor(public alertWorkingService: AlertWorkingService,
                public modalConfirmaVerificaService: ModalConfirmaVerificaService,
                public usuarioService: UsuarioService,
                public periodoAdministracionService: PeriodoAdministracionService,
                public firmaService: FirmaService,
                public dominioValidoService: DominioValidoService){

    }

    onCodigoVerificacion(){
      if (this.medioContactoReceive == 'SMS'){
          if (this.validaDatosTelefono()){
            this.onEnviarSMS();
          }
      }
      if (this.medioContactoReceive == 'EMAIL1'){
         if (this.validaDatosCorreoInstitucional()){
           this.enviarCodigoEmail(this.correoInstitucionalNuevo);
         }
      }

      if(this.medioContactoReceive == 'EMAIL2'){
        if (this.validaDatosCorreo()){
          this.enviarCodigoEmail(this.correoNuevo);
        }
      }
    }


      validaDatosCorreo(){
        let erEmail = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
        if (this.correoNuevo == undefined || this.confirmarCorreo == undefined
             || this.correoNuevo == null || this.confirmarCorreo == null){
            this.errorMessage = "Valores requeridos: Correo Personal  y Confirmar Correo Personal ";
            this.msgError = true;
            return false;
        }

        if (!String(this.correoNuevo).match(erEmail)){
            this.errorMessage = "El correo no es valido";
            this.msgError = true;
            return false;
        }

        if (this.correoNuevo !== this.confirmarCorreo){
              this.errorMessage = "Los correos no coinciden. ";
              this.msgError = true;
              return false;
        }
        else{
            this.medioContactoSeleccionado = this.correoNuevo;
            this.paso1= false;
            this.paso2 = true;
            this.errorMessage = "";
            this.msgError = false;
            return true;
        }

      }


    validaDatosCorreoInstitucional(){
      let erEmail = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
      if (this.correoInstitucionalNuevo == undefined || this.confirmarCorreoInstitucional == undefined
           || this.correoInstitucionalNuevo == null || this.confirmarCorreoInstitucional == null){
          this.errorMessage = "Valores requeridos: Correo Institucional  y Confirmar Correo Institucional ";
          this.msgError = true;
          return false;
      }

      if (!String(this.correoInstitucionalNuevo).match(erEmail)){
          this.errorMessage = "El correo no es valido";
          this.msgError = true;
          return false;
      }

      if (this.correoInstitucionalNuevo !== this.confirmarCorreoInstitucional){
        this.errorMessage = "Los correos no coinciden. ";
        this.msgError = true;
        return false;
      }

      //validar dominio
      let cadena = this.correoInstitucionalNuevo.substring(this.correoInstitucionalNuevo.indexOf("@")+1);
      let resultado = false;
      for (var i=0; i< this.listaDominios.length; i++){
        if(cadena == this.listaDominios[i].dominio){
          resultado = true;
        }
      }

      if (resultado){
        this.medioContactoSeleccionado = this.correoInstitucionalNuevo;
        this.paso1= false;
        this.paso2 = true;
        this.errorMessage = "";
        this.msgError = false;
        return true;
      }
      else{
        this.errorMessage = "Dominio de correo institucional no válido. ";
        this.msgError = true;
        return false;
      }
      /*else{
        this.medioContactoSeleccionado = this.correoInstitucionalNuevo;
        this.paso1= false;
        this.paso2 = true;
        this.errorMessage = "";
        this.msgError = false;
        return true;
      }*/

    }

    validaDatosTelefono(){
      if (this.telefonoNuevo == undefined || this.confirmarTelefono == undefined
           || this.telefonoNuevo == null || this.confirmarTelefono == null){
          this.errorMessage = "Valores requeridos: Teléfono Personal y Confirmar Teléfono Personal ";
          this.msgError = true;
          return false;
      }else{
          if (this.telefonoNuevo !== this.confirmarTelefono) {
            this.errorMessage = "Los teléfonos no coinciden. ";
            this.msgError = true;
            return false;
          }else{
            this.medioContactoSeleccionado = this.telefonoNuevo;
            this.paso1= false;
            this.paso2 = true;
            this.errorMessage = "";
            this.msgError = false;
            return true;
          }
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
                this.uuid = dataCodigo.data.uuid;
                asunto = "Confirma tu correo electrónico";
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
          this.periodoAdministracionService.generaCodigo(this.telefonoNuevo, "SMS", dataToken.access_token).subscribe(
              (dataCodigo) => {
                this.firmaService.obtenerToken().subscribe((dataToken2) => {
                //enviarcodigo SMS
                this.uuid = dataCodigo.data.uuid;
                mensaje = "Codigo " + dataCodigo.data.codigo;
                this.periodoAdministracionService.verificaNumeroTelefonico(this.usuarioobj.nombreCompleto, this.usuarioobj.curp,
                   this.telefonoNuevo, mensaje, "anuencias", dataToken2.access_token).subscribe(
                   (dataVerifica) => {
                      console.log("succes verifica");
                      /*this.paso1 = false;
                      this.paso2 = true;*/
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
        this.firmaService.obtenerToken().subscribe((dataToken) => {
          //if (this.medioContacto == "EMAIL1"){
          if (this.medioContactoReceive == 'EMAIL1'){
              tipo = "EMAIL";
          }
          if (this.medioContactoReceive == "EMAIL2"){
              tipo = "EMAIL";
          }
          if (this.medioContactoReceive == "SMS"){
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
                  if (this.medioContactoReceive == "SMS"){
                    this.usuarioobj.telefono = this.telefonoNuevo;
                    this.usuarioobj.telefonoVerificado = true;
                  }
                  if (this.medioContactoReceive == "EMAIL1"){
                    this.usuarioobj.correoinstitucional = this.correoInstitucionalNuevo
                    this.usuarioobj.correoInstitucionalVerificado = true;
                  }
                  if(this.medioContactoReceive == "EMAIL2"){
                    this.usuarioobj.correo = this.correoNuevo;
                    this.usuarioobj.correoVerificado = true;
                  }

                  this.usuarioService.actualizarUsuario(this.usuarioobj).subscribe(
                    (data) => {
                      //medio actualizado correctamente
                      if (data) {
                        this.modalConfirmaVerificaService.cerrarModal();
                        Swal.fire({
                          type: 'success',
                          position: 'top',
                          text: 'El usuario se actualizo correctamente.',
                          showConfirmButton: true,
                          allowOutsideClick: false,
                          width: 500,
                        });
                      }
                      this.refreshDataSourceUsuario.emit(data);
                    }, error => {
                       alert(error);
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
      }

      ngOnInit() {
        if (sessionStorage.getItem('user') != null && sessionStorage.getItem('access_token') != null && sessionStorage.getItem('access_token') !== '') {
             this.usuarioService.obtenerUsuarioSesion(sessionStorage.getItem('user')).subscribe((response) => {
               this.getUsuario(response.id);
             });
         }
        //validar dominio
        this.dominioValidoService.listActivos().subscribe((data)=>{
            this.listaDominios = data;

        }, error =>{

          }
        );
      }


      getUsuario(idUsuario: number) {
        this.usuarioService.obtenerUsuario(idUsuario).subscribe((response) => {
          this.usuarioobj = response;
          Swal.close();
        });
      }

      onOmitir(){
        this.modalConfirmaVerificaService.cerrarModal();
      }

      onSubmit() {

      }

}
