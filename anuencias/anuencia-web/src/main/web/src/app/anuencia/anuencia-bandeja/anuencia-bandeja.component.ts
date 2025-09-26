import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginatorIntl, MatSort, MatTable, MatTableDataSource} from '@angular/material';
import {MatPaginator} from '@angular/material/paginator';
import {Anuencia} from '../../model/anuencia';
import {AnuenciaService} from '../../services/anuencia.service';
import {DatatableConfigGeneral} from '../../data-table-config/data-tabla-collapse';
import {SeguimientoService} from '../seguimiento/seguimiento.service';
import {ReporteService} from '../../services/reporte.service';
import {ModalValidacionService} from '../validacion/modal-validacion.service';
import {ModalObservacionDetalleService} from '../observacion-detalle/modal-observacion-detalle.service';
import {ParamObservacion} from '../../model/param-observacion';
import {AnuenciaObservacionPaquete} from '../../model/anuencia-observacion-paquete';
import {SharedDataService} from 'src/app/services/shared-data.service';
import {ConstModule} from '../../util/const-module';
import {Router} from '@angular/router';
import {Proceso} from '../../model/proceso';
import {ProcesoNodo} from '../../model/proceso-nodo';
import Swal from 'sweetalert2';
import {PermisoService} from '../../services/permiso.service';
import {PrintReportService} from '../../util/print-report.service';
import {ProcesoService} from 'src/app/services/proceso.service';
import {Notificacion} from 'src/app/model/notificacion';
import {UsuarioService} from 'src/app/services/usuario.service';
import {SearchAnuenciaService} from '../search-anuencia/search-anuencia.service';
import {AlertWorkingService} from '../../util/alert-working.service';
import {ModalAyudaService} from '../../ayuda/modal-ayuda.service';
import {Usuario} from '../../model/usuario';

@Component({
  selector: 'app-anuencia-bandeja',
  templateUrl: './anuencia-bandeja.component.html',
  styleUrls: ['./anuencia-bandeja.component.css',
    '../../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})

export class AnuenciaBandejaComponent implements OnInit {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  listaAnuencias: Anuencia[] = [];

  PDF_WINDOW_OPTS = 'location=0,menubar=0,toolbar=0,status=0,titlebar=0,height=650,width=650,resizable=0';
  @ViewChild('tableAnuencia') tableAnuencia: MatTable<any>;
  listaAnuenciasDataSource = new MatTableDataSource<Anuencia>([]);
  displayedColumnsAnuencia: string[] = ['#', 'id',
    'tipoAnuenciaDto',
    'catalogoEntidadesDto',
    'fechaSolicitud',
    'fechaMovimiento',
    'numeroAutorizacionAnuencia',
    'usuarioSolicitante',
    'lotes',
    'montoTotalAnuencia',
    'estado',
    'proceso',
    'cuentaObservacion'];
  pagina: MatPaginatorIntl = new MatPaginatorIntl();
  expandedElement: Anuencia = new Anuencia();
  @Input() paqueteSeguimientoSend: AnuenciaObservacionPaquete = new AnuenciaObservacionPaquete();

  @Input() anuenciaSeguimientoSend: Anuencia;
  @Input() anuenciaValidacionSend: Anuencia;
  @Input() paramObservacionSend: ParamObservacion = new ParamObservacion();
  state: string;
  idShared: number;
  estatus = ConstModule;
  actividades: ProcesoNodo[];

  usuarioSesion: Usuario;
  idEntidadUsuario: number;
  codigoEntidadUsuario: string;
  isSolicitante = false;
  banderaFiltro = false;
  valor: any;


  constructor(public anuenciaService: AnuenciaService,
              public seguimientoService: SeguimientoService,
              public validacionService: ModalValidacionService,
              public reporteService: ReporteService,
              public modalObservacionDetalleService: ModalObservacionDetalleService,
              private sharedData: SharedDataService,
              private router: Router,
              public  permisoService: PermisoService,
              public printReportService: PrintReportService,
              public procesoService: ProcesoService,
              public usuarioService: UsuarioService,
              public modalBusquedaAnuencia: SearchAnuenciaService,
              public alertWorkingService: AlertWorkingService,
              public ayudaServiceModal: ModalAyudaService) {
  }

  ngOnInit() {
    this.sharedData.currentState.subscribe(state => this.state = state);
    this.sharedData.currentIdAnuencia.subscribe(id => this.idShared = id);

    if (this.state != '') { //Se obtiene el filtro de estatus
      //this.buscarPorEstatus();
      this.consultarAnuenciaByUsuario(sessionStorage.getItem('user'), true);

    } else if (this.idShared != null) {
      this.buscarPorId();
    } else {
      this.consultarAnuenciaByUsuario(sessionStorage.getItem('user'), false);
    }

    this.paginator._intl.firstPageLabel = 'Primero pagina';
    this.paginator._intl.previousPageLabel = 'Regresar';
    this.paginator._intl.lastPageLabel = 'Ultima Pagina';
    this.paginator._intl.nextPageLabel = 'Siguiente';
    this.paginator._intl.itemsPerPageLabel = 'Total por pagina:';
  }

  buscarPorId(): any {
    this.alertWorkingService.alertWorking('Buscando...');
    this.anuenciaService.buscarPorId(this.idShared).subscribe(
        (data) => {
          if (data) {
            this.listaAnuenciasDataSource = new MatTableDataSource<Anuencia>([data]);
            this.listaAnuenciasDataSource.sort = this.sort;
            this.listaAnuenciasDataSource.paginator = this.paginator;

            this.alertWorkingService.cerrarAlertWorking();
          }
        }, error => {
          this.alertWorkingService.cerrarAlertWorking();
          alert(error);
        });
  }

  buscarPorEstatus(usuario: string): void {
    this.alertWorkingService.alertWorking('Buscando...');
    this.anuenciaService.buscarPorEstatus(this.state, this.codigoEntidadUsuario, usuario).subscribe(
        (data) => {
          if (data) {
            this.listaAnuencias = this.ordenarListaSolicitud(data);

            this.listaAnuenciasDataSource = new MatTableDataSource<Anuencia>(this.listaAnuencias);
            this.listaAnuenciasDataSource.sort = this.sort;
            this.listaAnuenciasDataSource.paginator = this.paginator;

            this.alertWorkingService.cerrarAlertWorking();

            this.sharedData.setState('');
          }
        }, error => {
          this.sharedData.setState('');
          this.alertWorkingService.cerrarAlertWorking();
          alert(error);
        });
  }

  /**
   *Método para las anuencia por sus estado y la entidad del usuario.
   */

  /*  buscarPorEstatusByUsuario(): void {
      this.alertWorkingService.alertWorking("Buscando...");
      this.anuenciaService.buscarPorEstatus(this.state).subscribe(
        (data) => {
          if (data) {
            this.listaAnuencias = this.ordenarListaSolicitud(data);

            this.listaAnuenciasDataSource = new MatTableDataSource<Anuencia>(this.listaAnuencias);
            this.listaAnuenciasDataSource.sort = this.sort;
            this.listaAnuenciasDataSource.paginator = this.paginator;

            this.alertWorkingService.cerrarAlertWorking();
          }
        }, error => {
          this.alertWorkingService.cerrarAlertWorking();
          alert(error);
        });
    }*/

  obtenerAnuencias(): void {
    this.alertWorkingService.alertWorking('Buscando...');

    if (this.permisoService.getPermission('BANDEJA', 'FILTRO_ANUENCIA_SOLICITANTE')) {
      this.anuenciaService.listaAnueniaPorSolicitante().subscribe(
          (data) => {
            if (data) {

              if( data != null) {
                this.alertWorkingService.cerrarAlertWorking();
                this.listaAnuencias = this.ordenarListaSolicitud(data);

                this.listaAnuenciasDataSource = new MatTableDataSource<Anuencia>(this.listaAnuencias);
                this.listaAnuenciasDataSource.sort = this.sort;
                this.listaAnuenciasDataSource.paginator = this.paginator;
              } else {
                this.alertWorkingService.cerrarAlertWorking();
                this.listaAnuencias = [];

                this.listaAnuenciasDataSource = new MatTableDataSource<Anuencia>(this.listaAnuencias);
                this.listaAnuenciasDataSource.sort = this.sort;
                this.listaAnuenciasDataSource.paginator = this.paginator;
              }
            }
          }, error => {
            this.alertWorkingService.cerrarAlertWorking();
            alert(error);
          });
    } else {
      this.anuenciaService.listAnuencias().subscribe(
          (data) => {
            if (data) {
              this.listaAnuencias = this.ordenarListaSolicitud(data);

              this.listaAnuenciasDataSource = new MatTableDataSource<Anuencia>(this.listaAnuencias);
              this.listaAnuenciasDataSource.sort = this.sort;
              this.listaAnuenciasDataSource.paginator = this.paginator;

              this.alertWorkingService.cerrarAlertWorking();
            }
          }, error => {
            this.alertWorkingService.cerrarAlertWorking();
            alert(error);
          });
    }
  }

  obtenerAnuenciasByEntidad(usuario: string): void {
    this.alertWorkingService.alertWorking('Buscando...');

    this.anuenciaService.buscarPorEntidad(this.idEntidadUsuario, usuario).subscribe(
        (data) => {
          if (data) {
            this.listaAnuencias = this.ordenarListaSolicitud(data);

            this.listaAnuenciasDataSource = new MatTableDataSource<Anuencia>(this.listaAnuencias);
            this.listaAnuenciasDataSource.sort = this.sort;
            this.listaAnuenciasDataSource.paginator = this.paginator;

            this.alertWorkingService.cerrarAlertWorking();
          }
        }, error => {
          this.alertWorkingService.cerrarAlertWorking();
          alert(error);
        });
  }

  openModalSeguimiento(anuenciaParam: Anuencia): void {
    this.anuenciaSeguimientoSend = anuenciaParam;

    this.seguimientoService.abrirModal();
  }

  openModalValidacion(anuenciaParam: Anuencia): void {
    this.anuenciaValidacionSend = anuenciaParam;

    this.validacionService.abrirModal();
  }

  openObservacionDetalle(anuencia: any) {
    this.paramObservacionSend.anuencia = anuencia;
    this.modalObservacionDetalleService.abrirModal();
  }

  imprimir(anuencia: any, estatus: string, esDetallado: string): void {
    if(estatus === 'FINALIZADA' || estatus === 'FINALIZADA_RECHAZADA'){
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'No se permite generar el documento. Consulte la sección de documentos firmados.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

    }else{
      this.reporteService.getPdf(anuencia, esDetallado).subscribe(
          (data) => {
            if (data) {
              this.printReportService.browser(data.pdf);
            }
          }, error => {
            Swal.fire({
              type: 'error',
              position: 'top',
              text: error.error.message,
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500,
            });
          });
    }
  }

  refresBandeja($event: Anuencia) {
    if ($event != null) {
      this.listaAnuencias.forEach(item => {
        if (item.id === $event.id) {
          //Object.assign(item, $event);
          Object.defineProperty(item, 'formatoSalidaEstatusAnuencia', {value: $event.estatusAnuenciaDto.formatoSalida});
          Object.defineProperty(item,'codigoEstatusAnuencia',{value: $event.estatusAnuenciaDto.codigo});
        }
      });

    } else {
      this.obtenerAnuenciasByEntidad(this.usuarioSesion.usuario);
    }
  }

  abrirModalSegumientoFuncion($event) {

    this.anuenciaSeguimientoSend = new Anuencia();
    this.paqueteSeguimientoSend = $event;
    this.anuenciaSeguimientoSend.id = this.paqueteSeguimientoSend.idAnuencia;

    this.modalObservacionDetalleService.cerrarModal();
    this.seguimientoService.abrirModal();
  }

  openDetalleObservacion(idAnuencia) {

    this.paramObservacionSend.anuencia.id = idAnuencia;
    this.seguimientoService.cerrarModal();
    this.modalObservacionDetalleService.abrirModal();
  }

  redireccionAnuencia(anuencia: Anuencia): void {

    if (anuencia.proceso !== undefined && anuencia.proceso !== null) {
      this.actividades = anuencia.proceso.procesoNodos.sort((a, b): number => {
        if (a.id < b.id) {
          return 1;
        }
        if (a.id > b.id) {
          return -1;
        }
        return 0;
      }).filter(item => {
        return item.nodoDto.codigoNodoTipo === 'ACTIVIDAD';
      });

      const actividadPendiente = this.actividades.find(item => {
        return item.codigoUsuarioRealiza == null
            && item.fechaRealiza == null
            && item.nodoDto.codigoNodoTipo === 'ACTIVIDAD';
      });

      if (actividadPendiente != null) {

        if (actividadPendiente.codigoAccion === this.estatus.RECIBIR_OBSERVACIONES && this.permisoService.getPermission('CAPTURA', 'RECIBIR_OBSERVACIONES')) {

          this.paramObservacionSend.anuencia = anuencia;
          this.modalObservacionDetalleService.abrirModal();
          // tslint:disable-next-line:max-line-length
        } else if (actividadPendiente.codigoAccion === this.estatus.REVISAR_OBSERVACIONES_SOLVENTADAS && this.permisoService.getPermission('CAPTURA', 'RECIBIR_OBSERVACIONES_SOLVENTADAS')) {

          this.paramObservacionSend.anuencia = anuencia;
          this.modalObservacionDetalleService.abrirModal();

          return;
        } else {
          this.router.navigate(['anuencia', anuencia.id]);
        }
      } else {
        this.router.navigate(['anuencia', anuencia.id]);
      }
    } else {
      this.router.navigate(['anuencia', anuencia.id]);
    }
  }

  imprimirOficio(id: any, estatus: string) {
    if(estatus === 'FINALIZADA' || estatus === 'FINALIZADA_RECHAZADA'){
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'No se permite generar el documento. Consulte la sección de documentos firmados.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

    }else{
    this.reporteService.getOficio(id).subscribe(
        (data) => {
          if (data) {
            this.printReportService.browser(data.pdf);
          }
        }, error => {
          Swal.fire({
            type: 'error',
            position: 'top',
            text: error.error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        });
      }
  }

  imprimirOficioEnAusencia(id: any, estatus: string) {
    console.log("En Ausencia");
    if(estatus === 'FINALIZADA' || estatus === 'FINALIZADA_RECHAZADA'){
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'No se permite generar el documento. Consulte la sección de documentos firmados.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

    }else{
    this.reporteService.getOficioEnAusencia(id).subscribe(
        (data) => {
          if (data) {
            this.printReportService.browser(data.pdf);
          }
        }, error => {
          Swal.fire({
            type: 'error',
            position: 'top',
            text: error.error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        });
      }
  }

  imprimirSolicitud(id: any, estatus: string, esDetallado: string) {
    if(estatus === 'FINALIZADA' || estatus === 'FINALIZADA_RECHAZADA'){
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'No se permite generar el documento. Consulte la sección de documentos firmados.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

    }else{
    this.reporteService.getSolicitud(id,esDetallado).subscribe(
        (data) => {
          if (data) {
            this.printReportService.browser(data.pdf);
          }
        }, error => {
          Swal.fire({
            type: 'error',
            position: 'top',
            text: error.error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        });
      }
  }


  convertToDictamenTecnico(vistoBueno: Anuencia): void {
    Swal.fire({
      text: '¿Desea convertir el visto bueno?',
      type: 'warning',
      position: 'top',
      showCancelButton: true,
      confirmButtonText: 'Si',
      cancelButtonText: 'No',
      confirmButtonColor: '#3085d6',
      allowOutsideClick: false,
      width: 500,
      cancelButtonColor: '#d33'
    }).then((result) => {
      // en caso de validar la eliminacion se procede a eliminar la observacion.
      if (result.value) {
    let procesoClone: Proceso = new Proceso();

    procesoClone.codigoFlujo = 'FLUJO_ANUENCIA_2019';
    procesoClone.codigoUsuario = sessionStorage.getItem('user');

    /*Antes de guardar una solicitud de anuencia se crea un proceso para el seguimiento de la misma*/
    this.procesoService.crear(procesoClone).subscribe((response) => {
      this.anuenciaService.cloneVistoBuenoToDictamenTecnico(vistoBueno, response).subscribe((clonedData) => {
        Swal.fire({
          position: 'top',
          type: 'success',
          text: 'Registro Guardado Exitosamente.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        }).then((result) => {
          if (result.value) {

            const actividadPendiente = response.procesoNodos.find(item => {
              return item.codigoUsuarioRealiza == null
                  && item.fechaRealiza == null
                  && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
            });

            if (actividadPendiente != null) {
              const Toast = Swal.mixin({
                toast: true,
                position: 'bottom-end',
                showConfirmButton: false,
                timer: 3000
              });

              this.procesoService.realizarActividad(actividadPendiente, sessionStorage.getItem('user')).subscribe(
                  (response) => {
                    /*Toast.fire({
                      type: 'success',
                      title: 'La actividad se realizó correctamente'
                    });*/

                    // Generacion de notificacion
                    const notificacion: Notificacion = {
                      id: null,
                      fechaLectura: null,
                      fechaRegistro: null,
                      remitente: sessionStorage.getItem('user'),
                      destinatario: 'recepcionista_SA',
                      mensaje: actividadPendiente.nodoDto.descripcion,
                      codigoEstatusAnuencia: clonedData.estatusAnuenciaDto.codigo,
                      idAnuencia: clonedData.id,
                      folioInterno: null,
                      formatoSalidaEstatus: null
                    };

                    this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

                    });

                    this.consultarAnuenciaByUsuario(sessionStorage.getItem('user'), false);
                    //this.obtenerAnuenciasByEntidad();

                  }, error => {
                    Toast.fire({
                      type: 'error',
                      title: 'Ocurrió un error al reallizar la actividad'
                    });
                  }
              );
            }
          }
        });

      }, error => {
        Swal.fire({
          position: 'top',
          type: 'error',
          text: 'Ocurrió un error al generar el dictamen técnico',
          footer: error.error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      });
    });
  }
});
  }

  renderBandeja($event: Anuencia[]) {
    this.listaAnuenciasDataSource = new MatTableDataSource<Anuencia>($event);
    this.listaAnuenciasDataSource.sort = this.sort;
    this.listaAnuenciasDataSource.paginator = this.paginator;
  }

  openSearch() {
    this.modalBusquedaAnuencia.abrirModal();
  }

  cancelarAnuencia(anuencia: Anuencia): void {
    Swal.fire({
      text: '¿Desea confirmar la cancelación de la anuencia?',
      type: 'warning',
      position: 'top',
      showCancelButton: true,
      confirmButtonText: 'Si',
      cancelButtonText: 'No',
      confirmButtonColor: '#3085d6',
      allowOutsideClick: false,
      width: 500,
      cancelButtonColor: '#d33'
    }).then((result) => {
      if (result.value) {
        this.anuenciaService.cancelarAnuencia(anuencia.id).subscribe(
            (data) => {
              if (data) {
                Swal.fire({
                  position: 'top',
                  type: 'success',
                  text: 'La anuencia se cancelo correctamente',
                  showConfirmButton: true,
                  allowOutsideClick: false,
                  width: 500
                });

                this.refresBandeja(data);
              }

            }, error => {
              Swal.fire({
                position: 'top',
                type: 'error',
                text: 'Ocurrió un error cancelar la anuencia',
                footer: error.message,
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500
              });
            }
        );
      }
    });
  }

  ordenarListaSolicitud(listaAnuencias: Anuencia[]): any {
    listaAnuencias = listaAnuencias.sort((a, b): number => {
      if (a.id > b.id) {
        return -1;
      }
      if (a.id < b.id) {
        return 1;
      }
      return 0;
    });

    return listaAnuencias;
  }

  /**
   *Método para concultar el usuario en sesion .
   */
  consultarAnuenciaByUsuario(username: string, isFindStatus: boolean): void {
    this.usuarioService.obtenerUsuarioSesion(username).subscribe(
        (data) => {
          this.usuarioSesion = data;

          data.roles.forEach(rol => {
            if (rol.codigo === 'ROL_SOLICITANTE') {
              this.isSolicitante = true;
            }
          });

          this.idEntidadUsuario = data.catalogoAreaAdministrativaDto.idEntidad;
          this.codigoEntidadUsuario = data.catalogoAreaAdministrativaDto.codigoEntidad;
          if (isFindStatus) {
            if (this.isSolicitante) {
              this.buscarPorEstatus(username);

            } else {
              this.codigoEntidadUsuario = null;

              this.buscarPorEstatus(null);
            }

          } else {
            if (this.isSolicitante) {
              this.obtenerAnuenciasByEntidad(this.usuarioSesion.usuario);
            } else {
              this.obtenerAnuencias();

            }
          }
        }, error => {
          alert(error);
        }
    );
  }

  filterBandeja(filterValue: KeyboardEvent) {
    this.listaAnuenciasDataSource.filter = this.valor.trim().toLowerCase();
  }

  filtroBandejaActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  limpiarFilter() {
    this.listaAnuenciasDataSource.filter = '';
    this.valor = '';
  }

  validaMenuSolicitante(data: Anuencia): boolean {
    let valor = false;

    if (this.permisoService.getPermission('BANDEJA', 'VISUALIZAR_MENU_RESTRINGIDO')
        && this.permisoService.getPermission('BANDEJA', 'VISUALIZAR_LISTA_MENU')) {
      valor = true;
    } else if (!this.permisoService.getPermission('BANDEJA', 'VISUALIZAR_MENU_RESTRINGIDO')
        && this.permisoService.getPermission('BANDEJA', 'VISUALIZAR_LISTA_MENU')) {
      valor = true;
    } else {

      if (this.permisoService.getPermission('BANDEJA', 'VISUALIZAR_MENU_RESTRINGIDO')
          && !this.permisoService.getPermission('BANDEJA', 'VISUALIZAR_LISTA_MENU')) {
        if (data !== null && data !== undefined
            && ( data.codigoEstatusAnuencia === this.estatus.ESTATUS_REGISTRO_INTERNO
            || data.codigoEstatusAnuencia === 'PRE_VALIDADA'
            || data.codigoEstatusAnuencia === 'CONOBSERVACIONES')) {
          valor = true;
        } else {
          valor = false;
        }
      }
    }
    return valor;
  }

}
