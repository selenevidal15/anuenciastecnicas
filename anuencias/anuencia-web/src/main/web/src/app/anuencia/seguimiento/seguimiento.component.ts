import { Component, OnInit, Input, ViewChild, Output, EventEmitter } from '@angular/core';
import Swal from 'sweetalert2';
import { SeguimientoService } from './seguimiento.service';
import { ProcesoService } from 'src/app/services/proceso.service';
import { ProcesoNodo } from 'src/app/model/proceso-nodo';
import { Anuencia } from 'src/app/model/anuencia';
import { AnuenciaService } from 'src/app/services/anuencia.service';
import { DatePipe } from '@angular/common';
import { Proceso } from 'src/app/model/proceso';
import { PermisoService } from 'src/app/services/permiso.service';
import { ConstModule } from 'src/app/util/const-module';
import {ObservacionService} from '../../services/observacion.service';
import {AnuenciaObservacionPaquete} from '../../model/anuencia-observacion-paquete';
import { Notificacion } from 'src/app/model/notificacion';
import { UsuarioService } from 'src/app/services/usuario.service';
import {Router} from '@angular/router';
import {SharedDataService} from '../../services/shared-data.service';
import {Usuario} from '../../model/usuario';
import * as $ from 'jquery';

@Component({
  selector: 'seguimiento',
  templateUrl: './seguimiento.component.html',
  styleUrls: ['./seguimiento.component.css']
})

/*
Clase que controla el seguimiento de el proceso de la anuencia

1.- Debe validar cuando habilitar los botones de envio y recepcion
2.- Pendiente definir los parametros que se obtienen del componente padre
    (Se contempla la anuencia y el nodo del proceso)
3.- En caso de recibir la anuencia se debe definir el mecanismo para saber:
  3.1.- en que nodo del proceso se encuentra
*/
export class SeguimientoComponent implements OnInit {
  @Input() anuenciaSeguimiento: Anuencia;
  @Input() paqueteUpdateSeguimiento: AnuenciaObservacionPaquete;
  @Output() anuenciaUpdated = new EventEmitter();
  @Output()  refreshDataSourceBandeja = new EventEmitter<any>();
  @Output() refreshDataObservacionesGeneric = new EventEmitter<any>();
  @Output() openDetalleObservacion = new EventEmitter<any>();

  actividad: ProcesoNodo = new ProcesoNodo();
  actividades: ProcesoNodo[];
  CONST = ConstModule;
  usuarioSesion: Usuario = new Usuario();
  banderaValidar = false;
  estatusSinActividad = false;

  constructor(public seguimientoService: SeguimientoService,
              public procesoService: ProcesoService,
              public anuenciaService: AnuenciaService,
              private datePipe: DatePipe,
              public permisoService: PermisoService,
              public observacionService: ObservacionService,
              public usuarioService: UsuarioService,
              private router: Router,
              public sharedData: SharedDataService) { }

  ngOnInit() {
    if (this.anuenciaSeguimiento) {
      this.consultaAnuencia(this.anuenciaSeguimiento.id);

      //validación para capturar la fecha de recepcion de solicitud.
      if ((this.anuenciaSeguimiento.fechaRecepcionOfiSolicitud == null
          || this.anuenciaSeguimiento.fechaRecepcionOfiSolicitud === undefined)
          && (this.anuenciaSeguimiento.estatusAnuenciaDto.codigo === this.CONST.ESTATUS_ANUENCIA_ENVIADA)) {

        this.usuarioService.obtenerUsuarioSesion(sessionStorage.getItem('user')).subscribe((usuario) => {
          if (usuario) {
            this.usuarioSesion = usuario;

            if (this.usuarioSesion.roles != null && this.usuarioSesion.roles.length > 0) {
              const findRolRecepSa = this.usuarioSesion.roles.find(item => {
                return (item.codigo === 'ROL_VALIDADOR' || item.codigo === 'ADMINISTRADOR_SISTEMA') && !this.anuenciaSeguimiento.preValidacion;
              });

              if (findRolRecepSa != null) {
                this.banderaValidar = true;

                if (!Swal.isVisible()) {
                  Swal.fire({
                    type: 'info',
                    position: 'top',
                    text: 'Es necesario capturar la fecha de recepción del oficio de la solicitud para poder continuar.',
                    showConfirmButton: true,
                    allowOutsideClick: false,
                    width: 500,
                  });
                }
              } else {
                this.banderaValidar = false;
              }
            }
          }
        });
      }
    }
  }

  realizarActividad(): void {

    if (this.actividad.observacion === null || this.actividad.observacion === undefined || this.actividad.observacion === '') {

      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario capturar la observacion para poder continuar.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return;
    }

    if (this.actividad.nodoDto.codigo === this.CONST.ENVIAR_SOLICITUD_ANUENCIA
        || this.actividad.nodoDto.codigo === this.CONST.RECIBIR_SOLICITUD_ANUENCIA
        || this.actividad.nodoDto.codigo === this.CONST.PROCESO_VALIDACION
        || (this.actividad.nodoDto.codigo === this.CONST.ENVIAR_SOLICITUD_VALIDACION)) {

      this.anuenciaService.afectarEstatusAnuencia(this.anuenciaSeguimiento.id, this.actividad, sessionStorage.getItem('user')).subscribe(
        (response) => {

          this.consultaAnuencia(this.anuenciaSeguimiento.id);
          this.anuenciaUpdated.emit(this.anuenciaSeguimiento.id);
          Swal.fire({
            position: 'top',
            type: 'success',
            text: 'La actividad se realizó correctamente',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });

          //Generacion de notificacion
          let notificacion: Notificacion = {
            id: null,
            fechaLectura: null,
            fechaRegistro: null,
            remitente: sessionStorage.getItem('user'),
            destinatario: 'recepcionista_SA',
            mensaje: this.actividad.nodoDto.descripcion,
            codigoEstatusAnuencia: this.anuenciaSeguimiento.estatusAnuenciaDto.codigo,
            idAnuencia: this.anuenciaSeguimiento.id,
            folioInterno: null,
            formatoSalidaEstatus: null
          };

          this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

          });
        }, error => {
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error al realizar la actividad',
            footer: error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        }
      );
    } else if (this.actividad.nodoDto.codigo === this.CONST.ENVIAR_CORRECCIONES ||
        this.actividad.nodoDto.codigo ===  this.CONST.REVISAR_OBSERVACIONES_SOLVENTADAS) {
        this.actualizarPaquete();
    } else {
        if (this.actividad != null && this.actividad.id != null) {
          this.procesoService.realizarActividad(this.actividad, sessionStorage.getItem("user")).subscribe(
            (response) => {

              this.actualizarVista(response);

              Swal.fire({
                position: 'top',
                type: 'success',
                text: 'La actividad se realizó correctamente',
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500
              });

              //Generacion de notificacion
              let notificacion: Notificacion = {
                id: null,
                fechaLectura: null,
                fechaRegistro: null,
                remitente: sessionStorage.getItem('user'),
                destinatario: 'recepcionista_SA',
                mensaje: this.actividad.nodoDto.descripcion,
                codigoEstatusAnuencia: this.anuenciaSeguimiento.estatusAnuenciaDto.codigo,
                idAnuencia: this.anuenciaSeguimiento.id,
                folioInterno: null,
                formatoSalidaEstatus: null
              };

              this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

              });
            }, error => {
              Swal.fire({
                position: 'top',
                type: 'error',
                text: 'Ocurrió un error al realizar la actividad',
                footer: error.message,
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500
              });
            }
          );
        } else {
          Swal.fire({
            position: 'top',
            type: 'info',
            text: 'No hay actividad disponible',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        }
      }
  }

  consultaAnuencia(idAnuencia: number): void {
    this.anuenciaService.obtenerAnuencia(idAnuencia).subscribe(
      (data) => {
        this.anuenciaSeguimiento = data;
        this.actualizarVista(data.proceso);
        this.formatearFechas(this.anuenciaSeguimiento);


        setTimeout(() => {
              $('#textObservacion').focus();
            },
            150);
      }, error => {
        Swal.fire({
          position: 'top',
          type: 'error',
          text: 'Ocurrió un error al consultar la anuencia',
          footer: error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    )
  }

  actualizarVista(proceso: Proceso): void {
    this.actividades = proceso.procesoNodos.sort((a, b): number => {
      if (a.id < b.id) { return 1; }
      if (a.id > b.id) { return -1; }
      return 0;
    }).filter(item => {
      return item.nodoDto.codigoNodoTipo == 'ACTIVIDAD'
    });

    const actividadPendiente = this.actividades.find(item => {
      return item.codigoUsuarioRealiza == null
      && item.fechaRealiza == null
      && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
    });

    if(actividadPendiente != null){
      this.actividad = actividadPendiente;
      this.actividades = this.actividades.filter(item => {
        return item.id != this.actividad.id;
      })
    }else{
      this.actividad = new ProcesoNodo();
    }
  }

  formatearFechas(data: Anuencia) {
    //Conversion de fechaOficio
    this.anuenciaSeguimiento.fechaOficioSolicitud !== null && this.anuenciaSeguimiento.fechaOficioSolicitud != undefined ?
      this.anuenciaSeguimiento.fechaOficioSolicitud = this.datePipe.transform(data.fechaOficioSolicitud, 'yyyy-MM-dd') :
      this.anuenciaSeguimiento.fechaOficioSolicitud = data.fechaOficioSolicitud;

    //conversion de fechaSolicitud
    this.anuenciaSeguimiento.fechaSolicitud !== null && this.anuenciaSeguimiento.fechaSolicitud !== undefined ?
      this.anuenciaSeguimiento.fechaSolicitud = this.datePipe.transform(data.fechaSolicitud, 'yyyy-MM-dd') :
      this.anuenciaSeguimiento.fechaSolicitud = data.fechaSolicitud;
  }

  cerrarModal() {
    this.anuenciaService.obtenerAnuencia(this.anuenciaSeguimiento.id).subscribe(
        (data) => {
          this.anuenciaSeguimiento = data;
          this.refreshDataSourceBandeja.emit(this.anuenciaSeguimiento);
          this.seguimientoService.cerrarModal();
        }, error => {
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error al consultar la anuencia',
            footer: error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        }
    );
  }

  actualizarPaquete(): void {

    if (this.paqueteUpdateSeguimiento.cambioEstatus === this.CONST.ESTATUS_OBSERVACION_SOLVENTADA) {
      this.paqueteUpdateSeguimiento.estatusPaquete = this.CONST.ESTATUS_OBSERVACION_SOLVENTADA;
      this.paqueteUpdateSeguimiento.usuarioSolventa =  sessionStorage.getItem('user');
    } else if (this.paqueteUpdateSeguimiento.cambioEstatus === this.CONST.ESTATUS_OBSERVACION_REVISADA) {
      this.paqueteUpdateSeguimiento.usuarioAprueba =  sessionStorage.getItem('user');
      this.paqueteUpdateSeguimiento.estatusPaquete = this.CONST.ESTATUS_OBSERVACION_REVISADA;
    }

    this.paqueteUpdateSeguimiento.compuerta = this.actividad;

    this.observacionService.actualizarPaquete(this.paqueteUpdateSeguimiento).subscribe(response => {
      if (response) {
        Swal.fire({
          type: 'success',
          text: 'Las observaciones han sido ' + response.formatoSalidaEstatus,
          position: 'top',
        });

        // Generacion de notificacion
        let notificacion: Notificacion = {
          id: null,
          fechaLectura: null,
          fechaRegistro: null,
          remitente: sessionStorage.getItem('user'),
          destinatario: 'recepcionista_SA',
          mensaje: this.actividad.nodoDto.descripcion,
          codigoEstatusAnuencia: this.anuenciaSeguimiento.estatusAnuenciaDto.codigo,
          idAnuencia: this.anuenciaSeguimiento.id,
          folioInterno: null,
          formatoSalidaEstatus: null
        };

        this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

        });

        // actualiza vista del proceso.
        this.actualizarVista(response.proceso);

        this.openDetalleObservacion.emit(this.paqueteUpdateSeguimiento.idAnuencia);
      }
    }, err => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: err.message
      });
    });
  }

  // Atajo seguimiento a la anuecia.
  irAnuencia() {
    this.seguimientoService.cerrarModal();
    this.router.navigate(['anuencia',  this.anuenciaSeguimiento.id]);
  }
}
