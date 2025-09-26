import { Component, OnInit, Output, EventEmitter } from '@angular/core';
import { Router } from '@angular/router';
import { LoginService } from '../services/login.service';
import { PeriodoAdministracionService } from '../services/periodo-administracion.service';
import {PeriodoAdministracionDto} from '../model/periodo-administracion-dto';
import { OauthService } from '../services/security/oauth.service';
import { PermisoService } from '../services/permiso.service';
import {Config} from '../config/config';
import Swal from 'sweetalert2';
import {ConstModule} from '../util/const-module';
import { UsuarioService } from '../services/usuario.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})

export class LoginComponent implements OnInit {
  username: String;
  password: String;
  loading: Boolean = false;
  loginError: Boolean = false;
  errorMessage: String;
  periodoAdministracion: PeriodoAdministracionDto;
  rutaImagen: Config = Config.API_ENDPOINT;
  submitted: boolean = false;
  objLogin = {username: '', password: ''};
  version: string;

  MODULOCONF = ConstModule;

  constructor(private router: Router,
              public loginService: LoginService,
              private oauthService: OauthService,
              public periodoAdministracionService: PeriodoAdministracionService,
              public permisoService: PermisoService,
              public usuarioService: UsuarioService) { }

  ngOnInit() {
    this.version = this.MODULOCONF.VERSION_BUILD;

    sessionStorage.removeItem('token_type');
    sessionStorage.removeItem('access_token')
	  sessionStorage.removeItem('user');
    localStorage.removeItem('certificate');
    localStorage.removeItem('certificate_name');
    this.periodoAdministracionService.getConfiguracionPeriodo().subscribe(
      (data) => {
        this.periodoAdministracion = data;
      }, error =>{

        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: error.message
        });
      }
    );
  }

  login(): void {
    this.loading = true;
    this.loginError = false;

    this.oauthService.login(this.objLogin.username, this.objLogin.password)
      .subscribe(
          (data) => {
            // Se invoca al servicio del header para mostrar el icono de cerrar sesion
            this.loginService.isLogged(true);

            this.loading = false;
            sessionStorage.setItem('token_type', data.token_type);
            sessionStorage.setItem('access_token', data.access_token);
            sessionStorage.setItem('user', this.objLogin.username.toString());
            //consulta usuario
             this.usuarioService.obtenerUsuarioSesion(sessionStorage.getItem('user')).subscribe(
               response=>{
                    if ((response.telefonoVerificado || response.noPreguntarTelefono )
	                       && (response.correoVerificado || response.noPreguntarCorreo)
	                       && (response.correoInstitucionalVerificado)
                       ) {
                         //consulta permisos
                         this.permisoService.loadPermission(sessionStorage.getItem('user'));
                         //envia a menu
                         this.router.navigate(['menu']);
                       }
                    else{//enviar a interfaz de captura
                        this.permisoService.loadPermission(sessionStorage.getItem('user'));
                        this.router.navigate(['perfilDatosRequeridos']);
                    }
               }
             )
          },
          err => {
            this.loading = false;
            this.loginError = true;

            if(err.error.message === 'Unauthorized') {
              this.errorMessage = 'Usuario o contraseña incorrectos';
            } else {
              this.errorMessage = err.message;
            }
          }
      );
  }

  recuperarContrasenia(){
    this.router.navigate(['recuperaContrasenia']);
  }

  onSumit() {
        this.login();

  }
}
