import {Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import {ModalObservacionService} from './modal-observacion.service';
import {ObservacionService} from '../../services/observacion.service';
import {TablaColumna} from '../../model/tabla-columna';
import {AnuenciaObservacion} from '../../model/anuencia-observacion';
import {ParamObservacion} from '../../model/param-observacion';
import Swal from 'sweetalert2';
import {ConstModule} from '../../util/const-module';
import {Observacion} from '../../model/observacion';
import {TipoObservacionService} from '../../services/tipo-observacion.service';
import {TipoObservacion} from '../../model/tipo-observacion';
import * as ClassicEditor from '@ckeditor/ckeditor5-build-classic';
import * as $ from 'jquery';

@Component({
  selector: 'app-observaciones',
  templateUrl: './observaciones.component.html',
  styleUrls: ['./observaciones.component.css']
})
export class ObservacionesComponent implements OnInit {
  submitted: boolean;
  public Editor = ClassicEditor;
  datoInicialTemp = null;
  @ViewChild('richText') richText: ElementRef;

  MODULOVALIDAR = ConstModule; // Constantes para la configuracion de la columbna.
  @Output() refreshDataObservacionesGeneric = new EventEmitter<any>();
  @Output() refreshObservacion = new EventEmitter<any>();

  @Input() paramObservacion: ParamObservacion = new ParamObservacion(); // Parametros recibidos para la configuracion de la columna.
  observacionDto: Observacion = new Observacion(); // DTO DE OBSERVACION CONTIENE EL PAQUETE,OBSERVACION Y CONFIGURACION DE LA TABLA COLUMNA
  tablaColumna: TablaColumna = new TablaColumna(); // CONFIGURACION DE COLUMNA
  anuenciaObservacion: AnuenciaObservacion = new AnuenciaObservacion(); // OBJETO ANUENCIA OBSERVACION
  tiposObservaciones: TipoObservacion[] = [];

  constructor(public modalObservacionService: ModalObservacionService,
              public observacionService: ObservacionService,
              public tipoObservacionService: TipoObservacionService) {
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
        setTimeout(() => {
              this.datoInicialTemp = null;
              this.obtenerConfTablasColumnas();
              this.getTipoObservaciones();
            },
            150);
      }
    });
  }

  ngAfterViewInit() {

    setTimeout(() => {
          $('#richText > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > span.ck-file-dialog-button > button').css({
            display: 'none'
          });

          $('#richText > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > div:nth-child(10) > button').css({
            display: 'none'
          });

          $('#richText > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > div:nth-child(11)').css({
            display: 'none'
          });

          $('#richText > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > div:nth-child(11)').css({
            display: 'none'
          });

          $('#richText > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > button:nth-child(9)').css({
            display: 'none'
          });

          $('#richText > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > button:nth-child(12)').css({
            display: 'none'
          });

          $('#richText > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > button.ck.ck-button.ck-disabled.ck-off').css({
            display: 'none'
          });
        },
        150);
  }

  /**
   * Metodo para guardar una observacion.
   */
  guardarObservacion() {
    this.observacionDto.anuenciaObservacion = this.anuenciaObservacion;
    this.observacionDto.anuenciaObservacion.datoInicial = this.paramObservacion.datoInicial; // Dato inicial antes de la observacion de la columna.
    this.observacionDto.anuenciaObservacion.observacion = this.anuenciaObservacion.observacion; // observacion que se le realiza a la columna
    this.observacionDto.anuenciaObservacion.usuarioRegistro = sessionStorage.getItem('user'); // usuario que observa se toma de la sesion.
    this.observacionDto.anuenciaObservacion.idTablaColumna = this.tablaColumna.id; // id de la columna a observar.
    this.observacionDto.anuenciaObservacion.modulo = this.paramObservacion.modulo; // Modulo a observar.
    this.observacionDto.anuenciaObservacion.codigoEstatusObservacion = this.MODULOVALIDAR.ESTATUS_OBSERVACION_OBSERVADO;

    if (this.paramObservacion.modulo === this.MODULOVALIDAR.ANUENCIA) {
      this.observacionDto.anuenciaObservacion.idAnuencia = this.paramObservacion.idEntidadGenerica; // id generica de la anuencia.

    } else if (this.paramObservacion.modulo === this.MODULOVALIDAR.ANUENCIA_LOT) {
      this.observacionDto.anuenciaObservacion.idAnuenciaLote =  this.paramObservacion.idEntidadGenerica;  // id generica de la anuencia lote.
      this.observacionDto.anuenciaObservacion.idAnuencia =  this.paramObservacion.anuencia.id;

    } else if (this.paramObservacion.modulo === this.MODULOVALIDAR.ANUENCIA_SUB_CAT_DOC) {
      this.observacionDto.anuenciaObservacion.idSubCatDocumento = this.paramObservacion.idEntidadGenerica;  // id generica de la insumo documento.
      this.observacionDto.anuenciaObservacion.idAnuencia =  this.paramObservacion.anuencia.id;

    } else if (this.paramObservacion.modulo === this.MODULOVALIDAR.ANUENCIA_DOC) {
      this.observacionDto.anuenciaObservacion.idAnuenciaDocumento = this.paramObservacion.idEntidadGenerica;  // id generica de la anuencia documento
      this.observacionDto.anuenciaObservacion.idAnuencia =  this.paramObservacion.anuencia.id;
    }

    this.observacionDto.observacionPaquete.idAnuencia = this.paramObservacion.anuencia.id;
    this.observacionDto.observacionPaquete.estatusPaquete = this.MODULOVALIDAR.ESTATUS_OBSERVACION_REGISTRADA;
    this.observacionDto.observacionPaquete.usuarioRegistro =  sessionStorage.getItem('user');


    Swal.fire({
      html: 'Cargando...',
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();
      }
    });

    this.observacionService.guardarObservacion(this.observacionDto).subscribe((response) => {
        if (response != null) {
          Swal.fire({
            type: 'success',
            position: 'top',
            text: 'La observación se generó correctamente.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });

          if (this.paramObservacion.observacion != null && this.paramObservacion.observacion.id &&
              (this.paramObservacion.eventoPivote === this.MODULOVALIDAR.ESTATUS_OBSERVACION_REOBSERVADO != null  &&
                  this.paramObservacion.eventoPivote === this.MODULOVALIDAR.ESTATUS_OBSERVACION_REOBSERVADO))
          {
            this.paramObservacion.observacion.codigoEstatusObservacion = this.MODULOVALIDAR.ESTATUS_OBSERVACION_REOBSERVADO;
            this.observacionService.actualizarObservacion(this.paramObservacion.observacion).subscribe((response) => {
              if (response != null) {
                this.refreshDataObservacionesGeneric.emit(null);
                this.refreshObservacion.emit(null);

                this.modalObservacionService.cerrarModal();
              }
            }, err => {
                  Swal.fire({
                    position: 'top',
                    type: 'error',
                    title: 'Error',
                    text: err.message
                  });
                });
          } else {
            this.refreshDataObservacionesGeneric.emit(null);
            this.refreshObservacion.emit(null);

            this.modalObservacionService.cerrarModal();
          }
        }
      },
      err => {
        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: err.error.message
        });
      });
  }

  /**
   * Metodo para actualizar una observacion.
   */
  actualizarObservacion() {
    this.anuenciaObservacion.modulo = this.paramObservacion.modulo;
    this.anuenciaObservacion.idAnuencia =  this.paramObservacion.anuencia.id;

    Swal.fire({
      html: 'Cargando...',
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();
      }
    });

    this.observacionService.actualizarObservacion(this.anuenciaObservacion).subscribe((response) => {
        if (response != null) {

          Swal.fire({
            type: 'success',
            position: 'top',
            text: 'La observación se actualizó correctamente.',
            width: 500,
          });

          this.refreshDataObservacionesGeneric.emit(null);
          this.refreshObservacion.emit(null);

          this.modalObservacionService.cerrarModal();
        }
      },
      err => {
        Swal.fire({
          position: 'top',
          type: 'error',
          title: 'Error',
          text: err.message
        });
      });
  }

  /**
   * Metodo para eliminar una observacion.
   */
  eliminarObservacion() {
    // Alerta para la confirmacion de la eliminacion.

    Swal.fire({
      text: '¿Confirmación de eliminacion?',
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
        Swal.fire({
          html: 'Cargando...',
          allowEnterKey: false,
          allowEscapeKey: false,
          allowOutsideClick: false,
          background: 'transparent',
          onBeforeOpen: () => {
            Swal.showLoading();
          }
        });

        // tslint:disable-next-line:max-line-length
        this.observacionService.eliminarObservacipon(this.anuenciaObservacion.idPaqueteObservacion, this.anuenciaObservacion.id).subscribe((response) => {
            if (response != null) {
              Swal.fire({
                type: 'success',
                text: 'La observación se ha eliminado.',
                position: 'top',
              });

              this.refreshDataObservacionesGeneric.emit(null);
              this.refreshObservacion.emit(null);

              this.modalObservacionService.cerrarModal();
            }
          },
          err => {
            Swal.fire({
              type: 'error',
              title: 'Error',
              position: 'top',
              text: err.message
            });
          });
      }
    });
  }

  /**
   * Metodo para obtener la configuracion y observacin de una columna..
   */
 public  obtenerConfTablasColumnas(): void {
   if (this.paramObservacion !== undefined && this.paramObservacion != null) {
     this.observacionService.obtenerObservacionColumna(this.paramObservacion.modulo, this.paramObservacion.columna,
         this.paramObservacion.idEntidadGenerica)
         .subscribe(
             (response) => {
               Swal.close();
               if (response) {
                 this.tablaColumna = response.tablaColumna;
                 this.datoInicialTemp = this.paramObservacion.datoInicial;

                 if (response.anuenciaObservacion) {

                   this.anuenciaObservacion = response.anuenciaObservacion;
                 }
               }
             }, error =>   err => {
               Swal.fire({
                 type: 'error',
                 title: 'Error',
                 position: 'top',
                 text: err.message
               });
             }
         );
   }
  }

  onSumit() {
    if (this.anuenciaObservacion.id) {
      this.actualizarObservacion();
    } else {
      this.guardarObservacion();
    }
  }

  public  getTipoObservaciones(): void {
      this.tipoObservacionService.list()
          .subscribe(
              (response) => {

                if (response) {
                  this.tiposObservaciones = response;

                  this.tiposObservaciones.sort((a, b): number => {
                    if (a.formatoSalida < b.formatoSalida) {
                      return -1;
                    } else if (a.formatoSalida > b.formatoSalida) {
                      return 1;
                    } else {
                      return 0;
                    }
                  });
                }
              }, error =>   err => {
                Swal.fire({
                  type: 'error',
                  title: 'Error',
                  position: 'top',
                  text: err.message
                });
              }
          );
  }

  selectATipoObservacion(tipoObservacion1: TipoObservacion, tipoObservacion2: TipoObservacion) {
    if (tipoObservacion1 == null || tipoObservacion2 == null) {
      return false;
    }
    return tipoObservacion1.formatoSalida === tipoObservacion2.formatoSalida;
  }
}
