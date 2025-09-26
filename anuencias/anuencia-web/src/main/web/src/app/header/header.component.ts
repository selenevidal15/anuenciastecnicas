import {Component, Input, OnInit} from '@angular/core';
import {LoginService} from '../services/login.service';
import {PeriodoAdministracionService} from '../services/periodo-administracion.service';
import {Observable} from 'rxjs';
import {PeriodoAdministracionDto} from '../model/periodo-administracion-dto';
import {Router} from '@angular/router';
import {OauthService} from '../services/security/oauth.service';
import {Config} from '../config/config';
import { SharedDataService } from '../services/shared-data.service';
import { Notificacion } from '../model/notificacion';
import { Usuario } from '../model/usuario';
//import {ModalUsuarioService} from '../admin-user-rol/alta-edicion-usuario/modal-usuario.service';
import {ModalPerfilUsuarioService} from '../perfil-usuario/modal-perfil-usuario.service';
import Swal from 'sweetalert2';

@Component({
    selector: 'app-header',
    templateUrl: './header.component.html',
    styleUrls: ['./header.component.css']
})
export class HeaderComponent implements OnInit {
    usuario: string;
    public configuracionPeriodo$: Observable<PeriodoAdministracionDto>;
    periodoAdministracion: PeriodoAdministracionDto;
    rutaImagen: Config = Config.API_ENDPOINT;
    notifiacionesHistory: Notificacion[] = [];
    usuarioSesion: Usuario = new Usuario;
    @Input() usuarioSend: Usuario = new Usuario();

    constructor(public loginService: LoginService,
                public router: Router,
                public periodoAdministracionService: PeriodoAdministracionService,
                public oauthService: OauthService,
                public sharedData: SharedDataService,
                public modalUsuarioService: ModalPerfilUsuarioService) {
    }

    ngOnInit() {
      this.usuario = sessionStorage.getItem('user');
        this.periodoAdministracionService.getConfiguracionPeriodo().subscribe(
            (data) => {
                this.periodoAdministracion = data;
            }, error=>{
              Swal.fire({
                type: 'error',
                title: 'Error',
                position: 'top',
                text: error.message
              });
            });


        this.sharedData.currentNotify.subscribe((notificaciones) => {
          this.notifiacionesHistory = notificaciones.sort((a, b): number => {
            if (a.id < b.id) { return 1; }
            if (a.id > b.id) { return -1; }
            return 0;
          })
        })

         this.sharedData.currentUsername.subscribe(
           (usuario) => {
           this.usuarioSesion = usuario;
           console.log(usuario);
         })

}
     
    validateAccess(): boolean {
        return sessionStorage.getItem('access_token') != null;
    }

    getUser(): string {
      return sessionStorage.getItem('user');
    }

    cerrarSession(): void {
        sessionStorage.removeItem('token_type');
        sessionStorage.removeItem('access_token');
        sessionStorage.removeItem('user');
        localStorage.removeItem('certificate');
        localStorage.removeItem('certificate_name');
        this.router.navigate(['/login']);
    }

    marcarLeido(notificacion: Notificacion): void {
      //this.usuarioService.marcarNotificacionLeido(notificacion).subscribe((response)=> {
        //this.notificacionUpdated.emit(response);
      //});
    }

    showSolicitud(idAnuencia: number): void {
      this.sharedData.setidAnuencia(idAnuencia);
    }

    editarPerfil() {
        this.usuarioSend = new Usuario();
        this.usuarioSend.usuario = sessionStorage.getItem('user');
        this.modalUsuarioService.abrirModal();
    }
}
