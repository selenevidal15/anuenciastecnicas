import { Component, Input, OnInit, ViewChild } from '@angular/core';
import { PeriodoAdministracionService } from '../services/periodo-administracion.service';
import { PeriodoAdministracionDto} from '../model/periodo-administracion-dto';
import {UsuarioService} from '../services/usuario.service';
import {Usuario} from '../model/usuario';

import Swal from 'sweetalert2';
import { Config } from '../config/config';
import {AlertWorkingService} from '../util/alert-working.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-resetear-contrasenia',
  templateUrl: './resetear-contrasenia.component.html',
  styleUrls: ['./resetear-contrasenia.component.css']
})

export class ResetearContraseniaComponent implements OnInit{
  rutaImagen: Config = Config.API_ENDPOINT;
  periodoAdministracion: PeriodoAdministracionDto;
  contrasenia: string;
  confirmaContrasenia: string;
  errorMessage: string;
  loginError: boolean = false;
  submitted: boolean = false;
  usuarioobj: Usuario = new Usuario();
  usuario: string;

  constructor(public periodoAdministracionService: PeriodoAdministracionService,
              public alertWorkingService: AlertWorkingService,
              public usuarioService: UsuarioService,
              private router: Router
  ){

  }

  ngOnInit() {
    this.periodoAdministracionService.getConfiguracionPeriodo()
      .subscribe((data) => {
        this.periodoAdministracion = data;
      }, error => {
        Swal.fire({ type: 'error', title: 'Error', position: 'top', text: error.message });
      });
    //buscar usuario
    if (sessionStorage.getItem('user') != null && sessionStorage.getItem('user') != "" && sessionStorage.getItem('user') != undefined){
      this.periodoAdministracionService.obtenerUsuario(sessionStorage.getItem('user')).subscribe((data) => {
          if (data != null){
            this.usuarioobj = data;
            this.usuario = data.usuario;
          }
      }, error => {
          this.loginError = true;
          this.errorMessage = error.error.message;
      });
    }else{
      console.log("no se obtuvo ningun usuario de la sesion");
    }
  }


  onActualizaContrasenia(){
    this.periodoAdministracionService.resetearContrasenia(this.usuarioobj.id,this.contrasenia).subscribe((response) => {
        if (response != null) {
          this.usuarioobj = response;
          Swal.fire({
            type: 'success',
            text: 'La contraseña se actualizo correctamente.',
            position: 'top',
          });
          this.router.navigate(['login']);
        }
    }, error => {
        this.loginError = true;
        this.errorMessage = error.error.message;
    });
  }

  onSumit() {
    if (this.validaDatos()){
        this.onActualizaContrasenia();
    }
  }

  validaDatos(){
    let erContrasenia = /^(?=(?:.*\d){1})(?=(?:.*[A-Z]){1})(?=(?:.*[a-z]){1})\S{12,}$/;
    if (this.contrasenia == undefined || this.confirmaContrasenia == undefined
         || this.contrasenia == null || this.confirmaContrasenia == null){
        this.errorMessage = "Valores requeridos: Contraseña y Confirmar Contraseña ";
        this.loginError = true;
        return false;
    }

    if (!this.contrasenia.match(erContrasenia)){
      this.errorMessage = "Su contraseña debe tener un mínimo de 12 caracteres y cumplir con los siguientes requisitos:";
      this.errorMessage += "<ul class='text-left'><li>Un número (0-9).</li>";
      this.errorMessage += "<li>Una letra en mayúscula.</li>";
      this.errorMessage += "<li>Una letra en minúscula.</li></ul>";
      this.loginError = true;
      return false;
    }

    if (this.contrasenia !== this.confirmaContrasenia) {
      this.errorMessage = "Las contraseñas no coinciden. ";
      this.loginError = true;
      return false;
    }
    else{
      return true;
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
