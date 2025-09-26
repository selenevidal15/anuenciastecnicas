import { Component, OnInit, Input } from '@angular/core';
import { UsuarioService } from '../services/usuario.service';
import { ModuloAgrupacion } from '../model/modulo-agrupacion';
import { ConstModule } from '../util/const-module';
import { Monitor } from '../model/monitor';
import { Notificacion } from '../model/notificacion';
import { ModalNotificacionService } from './notificacion/modal-notificacion.service';
import { SharedDataService } from '../services/shared-data.service';
import { MttoService } from '../services/mtto.service';
import {PermisoService} from '../services/permiso.service';

@Component({
  selector: 'app-menu',
  templateUrl: './menu.component.html',
  styleUrls: ['./menu.component.css']
})
export class MenuComponent implements OnInit {
  menu: ModuloAgrupacion[];
  CONST = ConstModule;
  monitores: Monitor[];
  notificaciones: Notificacion[];
  lastDate: number;
  date: Date = new Date();
  @Input() notificacionesSend: Notificacion[];

  constructor(public usuarioService: UsuarioService,
              public modalNotificacion: ModalNotificacionService,
              private sharedData: SharedDataService,
              public mttoService: MttoService,
              public permisoService: PermisoService) { }

  ngOnInit() {
    let user = sessionStorage.getItem('user');

    this.mttoService.getIpAddress().subscribe((response: JSON) => {
      sessionStorage.setItem('IP_PUBLICA', response['ip'])
    });

    this.mttoService.getRemoteHost().subscribe((response: JSON) => {
      sessionStorage.setItem('IP_LOCAL', response['ip'])
    });

    this.getMenu(user);
    this.getMonitores(user);
    this.getNotificaciones(user);
    this.getUsuarioSesion(user);
  }

  getNotificaciones(user: string): any {
    this.notificaciones = [];
    this.date.setDate(this.date.getDate() - 1);
    this.lastDate = this.date.getTime();

    this.usuarioService.obtenerNotificaciones(user).subscribe((response) => {
      this.notificaciones = response;
    });

    this.usuarioService.obtenerNotificacionesLastDate(user, this.lastDate).subscribe((response) => {
      this.sharedData.setNotify(response);
    });
  }

  getMonitores(user: string): void {
    this.monitores = [];

    let estados = [
      this.CONST.ESTATUS_REGISTRO_INTERNO,
      this.CONST.ESTATUS_ANUENCIA_ENVIADA,
      this.CONST.ESTATUS_ANUENCIA_RECIBIDA,
      this.CONST.ESTATUS_ANUENCIA_ENVALIDACION,
      this.CONST.ESTATUS_ANUENCIA_CONOBSERVACION,
      this.CONST.OBSERVACIONES_SOLVENTADAS,
      this.CONST.ESTATUS_CALIFICADA,
      this.CONST.ESTATUS_ANUENCIA_VALIDADA_PARA_FIRMA,
      this.CONST.ESTATUS_ANUENCIA_FIRMA_DICTAMEN,
      this.CONST.ESTATUS_ANUENCIA_FIRMA_OFICIO,
      this.CONST.ESTATUS_AUTORIZADA,
      this.CONST.ESTATUS_RECHAZADA,
      this.CONST.ESTATUS_CANCELADA,
      this.CONST.ESTATUS_PRE_VALIDADA,
      this.CONST.ESTATUS_FINALIZADA
    ];

    estados.forEach(estado => {
      this.usuarioService.obtenerMonitor(estado, user).subscribe((response) => {
        let monitor: Monitor = { estatus: estado, cuenta: response };

        this.monitores.push(monitor);
      });
    });
  }

  getMenu(user: string): void {
    this.usuarioService.obtenerMenuUsuario(user).subscribe((response) => {
      this.menu = response;

      this.menu = this.menu.sort((a, b) => {
        if (a.orden > b.orden) {
          return 1;
        }

        if (a.orden < b.orden) {
          return -1;
        }
      });

      this.menu.forEach(agrupacion => {
        if (agrupacion.codigo !== 'MONITOR') {

          agrupacion.listaModulo = agrupacion.listaModulo.sort((a, b) => {
            if (a.orden > b.orden) {
              return 1;
            }

            if (a.orden < b.orden) {
              return -1;
            }
          });
        }
      });
    });
  }

  getCuenta(estado: string): number {
    if(this.monitores.length > 0){
      let found = this.monitores.find(monitor => {
        return monitor.estatus == estado;
      });

      if(found){
        return found.cuenta;
      }else{
        return 0;
      }
    }else{
      return 0;
    }
  }

  filterNotificacion(estatus: string): Notificacion[] {
    if(this.notificaciones.length > 0) {
      return this.notificaciones.filter(item => {
        return item.codigoEstatusAnuencia == estatus;
      });
    }else {
      return [];
    }
  }

  openModalNotificacion(notificaciones: Notificacion[]): void {
    this.notificacionesSend = notificaciones;
    this.modalNotificacion.abrirModal();
  }

  sendState(state: string) {
    this.sharedData.setState(state);
  }

  filterNotificaciones($event: Notificacion): void {
    this.notificaciones = this.notificaciones.filter(item => {
      return item.id != $event.id;
    });
  }

  getUsuarioSesion(username: string): any{
    this.usuarioService.obtenerUsuarioSesion(username).subscribe(
      response=>{
        this.sharedData.setUsuario(response);
        //console.log(response, 'soy usuario sesion')
      /*  this.usuarioSesion = response;
        if(this.usuarioSesion.catalogoAreaAdministrativaDto != null){
          this.entidadUsuarioSesion = new CatalogoEntidadesDto();
          this.entidadUsuarioSesion.id = response.catalogoAreaAdministrativaDto.idEntidad;
          this.entidadUsuarioSesion.codigo = response.catalogoAreaAdministrativaDto.codigoEntidad;
          this.entidadUsuarioSesion.formatoSalida = response.catalogoAreaAdministrativaDto.formatoSalidaEntidad;
        }*/
      }
    )
  }
}
