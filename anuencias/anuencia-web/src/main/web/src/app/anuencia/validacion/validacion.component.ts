import { Component, OnInit, Input, ViewChild, ElementRef, Output, EventEmitter, AfterViewInit } from '@angular/core';
import { ModalValidacionService } from './modal-validacion.service';
import { ProcesoService } from 'src/app/services/proceso.service';
import { AnuenciaService } from 'src/app/services/anuencia.service';
import {AnuenciaDocumentoService } from 'src/app/services/anuencia-documento.service';
import {AnuenciaDocumentoRequeridoDto} from '../../model/anuencia-documento-requeridoDto';
import {AnuenciaLotesService} from 'src/app/services/anuencia-lotes.service';
import { DatePipe } from '@angular/common';
import { Anuencia } from 'src/app/model/anuencia';
import { ProcesoNodo } from 'src/app/model/proceso-nodo';
import Swal from 'sweetalert2';
import { Proceso } from 'src/app/model/proceso';
import { ConstModule } from 'src/app/util/const-module';
import { PermisoService } from 'src/app/services/permiso.service';
import { UsuarioService } from 'src/app/services/usuario.service';
import { Notificacion } from 'src/app/model/notificacion';
import {AlertWorkingService} from '../../util/alert-working.service';
import { ObservacionService } from '../../services/observacion.service';
import {SeguimientoService} from '../seguimiento/seguimiento.service';
import {ModalFirmaService} from '../firma-anuencia/modal-firma.service';
import { AnuenciaLote } from "src/app/model/anuencia-lote";
import {FirmaService} from '../../services/firma-hash.service';

@Component({
  selector: 'validacion',
  templateUrl: './validacion.component.html',
  styleUrls: ['./validacion.component.css']
})
export class ValidacionComponent implements OnInit, AfterViewInit {
  @Input() anuenciaValidacion: Anuencia;

  compuertaEvento: ProcesoNodo = new ProcesoNodo();
  actividades: ProcesoNodo[];
  @Input() anuenciaSeguimientoSend: Anuencia;
  compuertaEnvio: ProcesoNodo;

  @ViewChild("cumpleDocsRadioYes") radioDocYes: ElementRef;
  @ViewChild("cumpleDocsRadioNo") radioDocNo: ElementRef;
  @ViewChild("cumpleLinesYes") radioLinesYes: ElementRef;
  @ViewChild("cumpleLinesNo") radioLinesNo: ElementRef;
  @ViewChild("cumplePrecioYes") radioPrecioYes: ElementRef;
  @ViewChild("cumplePrecioNo") radioPrecioNo: ElementRef;
  @ViewChild("cumpleFactYes") radioFactYes: ElementRef;
  @ViewChild("cumpleFactNo") radioFactNo: ElementRef;
  @ViewChild("cumplePresupuestoYes") radioPresupuestoSi: ElementRef;
  @ViewChild("cumplePresupuestoNo") radioPresupuestoNo: ElementRef;

  @Output() refreshDataSourceBandeja = new EventEmitter<any>();
  @Output()openModalSeguimientoAtajo = new EventEmitter<any>();

  canCalificar: boolean = false;
  canAprobar: boolean = false;
  canEditar: boolean = false;
  canDesValidar: boolean = false;
  canDesValidar2: boolean = false;
  canParaFirma: boolean = false;
  canFirmaDictamen: boolean = false;
  Const = ConstModule;
  reValidacion: boolean = false;
  hashCadenaOriginal: string;
  hashCadenaOriginalOficio: string;
  hashDocumentosAnuencia: string = '';
  hashDocumentosLote: string = '';
  listaValidaRequeridos: AnuenciaDocumentoRequeridoDto[] = [];
  listaLotes: AnuenciaLote[] = [];

  constructor(public validacionService: ModalValidacionService,
              public procesoService: ProcesoService,
              public anuenciaService: AnuenciaService,
			  public anuenciaDocumentoService: AnuenciaDocumentoService,
              public anuenciaLotesService: AnuenciaLotesService,
              private datePipe: DatePipe,
              public permisoService: PermisoService,
              public usuarioService: UsuarioService,
              public observacionService: ObservacionService,
              public modalSeguimientoService: SeguimientoService,
			  public alertWorkingService: AlertWorkingService,
              public modalFirma: ModalFirmaService,
              public firmaService: FirmaService) { }

  ngOnInit() {
    if (this.anuenciaValidacion) {
      this.consultaAnuencia(this.anuenciaValidacion.id);
    }
  }

  ngAfterViewInit() {
    this.validarCalifacion();
    this.actualizarVista(this.anuenciaValidacion.proceso);
    this.formatearFechas(this.anuenciaValidacion);
  }

  consultaAnuencia(idAnuencia: number): void {
    this.anuenciaService.obtenerAnuencia(idAnuencia).subscribe(
      (data) => {
        this.anuenciaValidacion = data;
		this.hashCadenaOriginal = data.hashCadenaOriginal;
        this.hashCadenaOriginalOficio = data.hashCadenaOriginalOficio;
        //this.validarCalifacion();
        //this.actualizarVista(data.proceso);
        //this.formatearFechas(this.anuenciaValidacion);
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
      if (a.id < b.id) return 1;
      if (a.id > b.id) return -1;
      return 0;
    }).filter(item => {
      return item.nodoDto.codigoNodoTipo == 'ACTIVIDAD' && item.fechaRealiza != null
    });

    const compuertaPendiente = proceso.procesoNodos.find(item => {
      return item.codigoUsuarioValida == null
        && item.fechaValida == null
        && item.nodoDto.codigoNodoTipo == 'COMPUERTA'
        && item.codigoTipoCompuerta == 'BASADA_EVENTOS';
    });


    if (compuertaPendiente != null) {
      this.compuertaEvento = compuertaPendiente;
    } else {
      this.compuertaEvento = new ProcesoNodo();
    }



    //Validar estatus y permisos para mostrar botones
    if (this.anuenciaValidacion.estatusAnuenciaDto.codigo == 'CALIFICADA'
      || (this.anuenciaValidacion.cumpleDocumentos != null
        && this.anuenciaValidacion.cumpleDocumentos != null
        && this.anuenciaValidacion.cumpleDocumentos != null
        && this.anuenciaValidacion.cumpleDocumentos != null)) {
      if (this.compuertaEvento.id != null && this.compuertaEvento.nodoDto.codigo == this.Const.CALIFICACION) {
        this.canCalificar = true;
      } else {
        this.canCalificar = false;
      }
    } else {
      if (this.compuertaEvento.id != null) {
        this.canCalificar = true;
      } else {
        this.canCalificar = false;
      }
    }

	console.log("valor canAprobar:"+this.canAprobar);
    console.log("valor estatusAnuencia:"+this.anuenciaValidacion.estatusAnuenciaDto.codigo);
    console.log("valor cumpleDocto:"+this.anuenciaValidacion.cumpleDocumentos);
    console.log("valor cumpleLineam:"+this.anuenciaValidacion.cumpleLineamientos);
    console.log("valor cumplePrecio:"+this.anuenciaValidacion.cumplePrecioMercado);
    console.log("valor cumpleFac:"+this.anuenciaValidacion.cumpleFactibilidad);
    console.log("valor cumplePres:"+this.anuenciaValidacion.autorizacionPresupuesto);
    console.log("valor compuertaEvento:"+this.compuertaEvento.id);
    console.log("valor canCalificar:"+this.canCalificar);
	console.log("valor canParaFirma:"+this.canParaFirma);
    console.log("valor canFirmaDictamen:"+this.canFirmaDictamen);

    //Setear los radios de la calificacion
    this.anuenciaValidacion.cumpleDocumentos ? this.radioDocYes.nativeElement.checked = true : this.radioDocNo.nativeElement.checked = true;

    this.anuenciaValidacion.cumpleLineamientos ? this.radioLinesYes.nativeElement.checked = true : this.radioLinesNo.nativeElement.checked = true;
      /*if (this.anuenciaValidacion.cumpleLineamientos){
        this.radioLinesYes.nativeElement.checked = true;
      }
      else{
        this.radioLinesNo.nativeElement.checked = true;
      }
    }*/

    this.anuenciaValidacion.cumplePrecioMercado ? this.radioPrecioYes.nativeElement.checked = true : this.radioPrecioNo.nativeElement.checked = true;

    this.anuenciaValidacion.cumpleFactibilidad ? this.radioFactYes.nativeElement.checked = true : this.radioFactNo.nativeElement.checked = true;


    //if (this.anuenciaValidacion.autorizacionPresupuesto != null) {
    if (this.anuenciaValidacion.tipoAnuenciaDto.codigo == 'DICTAMEN'){
      this.anuenciaValidacion.autorizacionPresupuesto ? this.radioPresupuestoSi.nativeElement.checked = true : this.radioPresupuestoNo.nativeElement.checked = true;
    }


    if ((this.anuenciaValidacion.estatusAnuenciaDto.codigo == 'AUTORIZADA'
      || this.anuenciaValidacion.estatusAnuenciaDto.codigo == 'RECHAZADA'
      || this.anuenciaValidacion.estatusAnuenciaDto.codigo != 'CALIFICADA') || this.canCalificar) {
      this.canAprobar = false;
    } else {
      if (this.compuertaEvento.id != null) {
        this.canAprobar = true;
      } else {
        this.canAprobar = false;
      }
    }

	console.log("valor canAprobar:"+this.canAprobar);
    if (this.anuenciaValidacion.estatusAnuenciaDto.codigo != 'CALIFICADA' || this.canCalificar) {
      this.canEditar = false;
    } else {
      if (this.compuertaEvento.id) {
        this.canEditar = true;
      } else {
        this.canEditar = false;
      }
    }

    if ((this.anuenciaValidacion.estatusAnuenciaDto.codigo == 'CALIFICADA'
        || this.anuenciaValidacion.estatusAnuenciaDto.codigo == 'AUTORIZADA'
        || this.anuenciaValidacion.estatusAnuenciaDto.codigo == 'RECHAZADA'
        || this.anuenciaValidacion.estatusAnuenciaDto.codigo == 'FINALIZADA') && this.compuertaEvento.id) {
      this.canDesValidar = true;
    }else{
      this.canDesValidar = false;
    }
  console.log("valor canDesValidar:"+this.canDesValidar);
  console.log("valor canDesValidar2:"+this.canDesValidar2);
  }

  formatearFechas(data: Anuencia) {
    //Conversion de fechaOficio
    this.anuenciaValidacion.fechaOficioSolicitud !== null && this.anuenciaValidacion.fechaOficioSolicitud !== undefined ?
      this.anuenciaValidacion.fechaOficioSolicitud = this.datePipe.transform(data.fechaOficioSolicitud, 'yyyy-MM-dd') :
      this.anuenciaValidacion.fechaOficioSolicitud = data.fechaOficioSolicitud;

    //conversion de fechaSolicitud
    this.anuenciaValidacion.fechaSolicitud !== null && this.anuenciaValidacion.fechaSolicitud !== undefined ?
      this.anuenciaValidacion.fechaSolicitud = this.datePipe.transform(data.fechaSolicitud, 'yyyy-MM-dd') :
      this.anuenciaValidacion.fechaSolicitud = data.fechaSolicitud;
  }

  setCumpleDocs(value: boolean): void {
    this.anuenciaValidacion.cumpleDocumentos = value;
  }

  setCumpleLines(value: boolean): void {
    this.anuenciaValidacion.cumpleLineamientos = value;
  }

  setCumplePrecio(value: boolean): void {
    this.anuenciaValidacion.cumplePrecioMercado = value;
  }

  setCumpleFact(value: boolean): void {
    this.anuenciaValidacion.cumpleFactibilidad = value;
  }

  setCumplePresupuesto(value: boolean): void {
    this.anuenciaValidacion.autorizacionPresupuesto = value;
  }

  calificar(): void {
    let anuenciaUpdate = new Anuencia();
    anuenciaUpdate.id = this.anuenciaValidacion.id;
    anuenciaUpdate.cumpleDocumentos = this.anuenciaValidacion.cumpleDocumentos;
    anuenciaUpdate.cumpleLineamientos = this.anuenciaValidacion.cumpleLineamientos;
    anuenciaUpdate.cumplePrecioMercado = this.anuenciaValidacion.cumplePrecioMercado;
    anuenciaUpdate.cumpleFactibilidad = this.anuenciaValidacion.cumpleFactibilidad;
    anuenciaUpdate.autorizacionPresupuesto = this.anuenciaValidacion.autorizacionPresupuesto;
    anuenciaUpdate.observacionAutorizacion = this.anuenciaValidacion.observacionAutorizacion;

    Swal.fire({
      text: '¿Desea validar la anuencia?',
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
      // en caso de confirmar se califica la anuencia
      if (result.value) {
        let esPreValidacion = this.anuenciaValidacion.preValidacion ? 'EN_PREVALIDACION' : 'EN_VALIDACION';

        this.anuenciaService.calificarAnuencia(anuenciaUpdate, sessionStorage.getItem("user")).subscribe((response) => {
          if (response) {
            this.anuenciaValidacion = response;
            Swal.fire({
              position: 'top',
              type: 'success',
              text: 'La anuencia se validó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            }).then((value) => {
              if (this.compuertaEvento != null && (this.compuertaEvento.nodoDto.codigo == this.Const.CALIFICACION || this.compuertaEvento.nodoDto.codigo == this.Const.AUTORIZACION)) {
                /*const Toast = Swal.mixin({
                  toast: true,
                  position: 'bottom-end',
                  showConfirmButton: false,
                  timer: 3000
                });*/
                this.procesoService.validarCompuertaEvento(this.compuertaEvento, this.reValidacion ? this.Const.CALIFICACION_AUTORIZA : this.Const.CALIFICACION_VALIDADOR, sessionStorage.getItem("user")).subscribe(
                  (response) => {
                    //Realizar la tarea del proceso que corresponde al evento
                    if (response) {
                      /*Toast.fire({
                        type: 'success',
                        title: 'La compuerta se validó correctamente'
                      })*/
                      this.reValidacion = false;

                      let compuertaExclusivaPendiente = response.procesoNodos.find(item => {
                        return item.codigoUsuarioValida == null
                          && item.fechaValida == null
                          && item.nodoDto.codigoNodoTipo == this.Const.COMPUERTA
                          && item.nodoDto.codigo == 'ES_PREVALIDACION';
                      });

                      let tareaCompuertaVE = response.procesoNodos.find(item => {
                        return item.codigoUsuarioRealiza == null
                          && item.fechaRealiza == null
                          && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
                      });

                      if (compuertaExclusivaPendiente) { //Aplica para la preValidacion
                        this.procesoService.validarCompuertaExclusiva(compuertaExclusivaPendiente, esPreValidacion, sessionStorage.getItem("user")).subscribe((response) => {
                          if (response) {
                            //Realizar la tarea de validacion o prevalidacion
                            let tareaCompuertaEx = response.procesoNodos.find(item => {
                              return item.codigoUsuarioRealiza == null
                                && item.fechaRealiza == null
                                && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
                            });

                            if (tareaCompuertaEx) {
                              this.procesoService.realizarActividad(tareaCompuertaEx, sessionStorage.getItem("user")).subscribe((response) => {
                                if (response) {
                                  //Validacion de la segunda compuerta. Aplica en caso de prevalidacion
                                  if (esPreValidacion == 'EN_PREVALIDACION') {
                                    let compuertaExclusivaPreValidacion = response.procesoNodos.find(item => {
                                      return item.codigoUsuarioValida == null
                                        && item.fechaValida == null
                                        && item.nodoDto.codigoNodoTipo == this.Const.COMPUERTA
                                        && item.nodoDto.codigo == 'ES_PREVALIDADA';
                                    });

                                    if (compuertaExclusivaPreValidacion) {
                                      this.procesoService.validarCompuertaExclusiva(compuertaExclusivaPreValidacion, this.anuenciaValidacion.estatusAnuenciaDto.codigo, sessionStorage.getItem("user")).subscribe((response) => {

                                      });
                                    }
                                  }

                                  /*let notificacion: Notificacion = {
                                    id: null,
                                    fechaLectura: null,
                                    fechaRegistro: null,
                                    remitente: sessionStorage.getItem('user'),
                                    destinatario: 'recepcionista_SA',
                                    mensaje: tareaCompuertaEx.nodoDto.descripcion,
                                    codigoEstatusAnuencia: this.anuenciaValidacion.estatusAnuenciaDto.codigo,
                                    idAnuencia: this.anuenciaValidacion.id,
                                    folioInterno: null,
                                    formatoSalidaEstatus: null
                                  };

                                  this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

                                  });*/

                                  this.actualizarVista(response);

                                  /*Toast.fire({
                                    type: 'success',
                                    title: 'La actividadd se realizó correctamente'
                                  })*/
                                }
                              }, error => {
                                /*Toast.fire({
                                  type: 'error',
                                  title: 'Ocurrió un error al realizar la actividad'
                                })*/
                              });
                            }
                          }
                        }, error => {
                          /*Toast.fire({
                            type: 'error',
                            title: 'Ocurrió un error al realizar la actividad'
                          })*/
                        });
                      } else if (tareaCompuertaVE) {
                        this.procesoService.realizarActividad(tareaCompuertaVE, sessionStorage.getItem("user")).subscribe((response) => {
                          if (response) {
                            /*let notificacion: Notificacion = {
                              id: null,
                              fechaLectura: null,
                              fechaRegistro: null,
                              remitente: sessionStorage.getItem('user'),
                              destinatario: 'recepcionista_SA',
                              mensaje: tareaCompuertaVE.nodoDto.descripcion,
                              codigoEstatusAnuencia: this.anuenciaValidacion.estatusAnuenciaDto.codigo,
                              idAnuencia: this.anuenciaValidacion.id,
                              folioInterno: null,
                              formatoSalidaEstatus: null
                            };

                            this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

                            });*/

                            this.actualizarVista(response);

                            /*Toast.fire({
                              type: 'success',
                              title: 'La actividadd se realizó correctamente'
                            })*/
                          }
                        }, error => {
                          /*Toast.fire({
                            type: 'error',
                            title: 'Ocurrió un error al realizar la actividad'
                          })*/
                        });
                      }
                    }

                    this.actualizarVista(response);

                  }, error => {
                    /*Toast.fire({
                      type: 'error',
                      title: 'Ocurrió un error al validar la compuerta'
                    })*/
                  }
                )
              } else {
                this.actualizarVista(response.proceso);
              }
            });
          }
        }, error => {
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error al validar la anuencia',
            footer: error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        });

      }
    })
  }


  enviarAFirma(){
      let anuenciaUpdate = new Anuencia();
      anuenciaUpdate.id = this.anuenciaValidacion.id;

      Swal.fire({
       text: '¿Desea validar para firma la anuencia?',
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
       // en caso de confirmar se califica la anuencia
       if (result.value) {
          /**/
       this.anuenciaService.validarParaFirma(anuenciaUpdate, sessionStorage.getItem("user")).subscribe((response) => {
         if (response) {
           this.anuenciaValidacion = response;
           Swal.fire({
             position: 'top',
             type: 'success',
             text: 'La anuencia se validó para firma correctamente',
             showConfirmButton: true,
             allowOutsideClick: false,
             width: 500
           }).then((value) => {
             if (this.compuertaEvento != null && (this.compuertaEvento.nodoDto.codigo == this.Const.EVENTO_VALIDACION_PARA_FIRMA
                 || this.compuertaEvento.nodoDto.codigo == this.Const.AUTORIZACION)) {
               this.procesoService.validarCompuertaEvento(this.compuertaEvento, /*'VALIDACION_REVISOR'*/ this.Const.VALIDACION_REVISOR, sessionStorage.getItem("user")).subscribe(
                 (response) => {
                   //Realizar la tarea del proceso que corresponde al evento
                   if (response) {
                     this.reValidacion = false;

                     let tareaCompuertaVE = response.procesoNodos.find(item => {
                       return item.codigoUsuarioRealiza == null
                         && item.fechaRealiza == null
                         && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD'
                         ;
                     });

                     if (tareaCompuertaVE) {
                        this.procesoService.realizarActividad(tareaCompuertaVE, sessionStorage.getItem("user")).subscribe((response) => {
                         if (response) {
                           this.actualizarVista(response);
                         }
                       }, error => {

                       });
                     }
                   }
                   this.actualizarVista(response);

                 }, error => {

                 }
               )
             } else {
               this.actualizarVista(response.proceso);
             }
           });
         }
       }, error => {
         Swal.fire({
           position: 'top',
           type: 'error',
           text: 'Ocurrió un error al validar la anuencia',
           footer: error.message,
           showConfirmButton: true,
           allowOutsideClick: false,
           width: 500
         });
       });
          /**/

       }
     })
  }

    //fnWidget = require('../../../assets/firma-tabasco.js');
  firmarDictamen(){
      let anuenciaUpdate = new Anuencia();
      anuenciaUpdate.id = this.anuenciaValidacion.id;
      Swal.fire({
        text: '¿Desea firmar el dictamen de la anuencia?',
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
        // en caso de confirmar se genera el Hash de la anuencia
        if (result.value) {
          this.anuenciaService.generarHash(anuenciaUpdate).subscribe((response) => {
                 if (response) {
                    this.anuenciaValidacion = response;
                    /**Antes de Autorizar solicitar credenciales **/
                    this.openModalUpload(this.anuenciaValidacion,this.hashDocumentosAnuencia,this.hashDocumentosLote);
                    /*this.anuenciaService.obtenerToken().subscribe((dataToken) => {
                      //this.addWidget("../../src/assets/firma-tabasco.js");
                      widgetFirmaTabasco({
                        accesstoken: dataToken.access_token,
                        appendTo: document.getElementById('widgets'),
                        hash: this.hashDocumentosAnuencia+this.hashDocumentosLote,
                        onSuccess: (data:any) => {
                          console.log(data);
                        },
                        onError: (error:any) => {
                          console.log(error);
                        }
                      });
                    });*/
                 }
              }, error => {
                Swal.fire({
                  type: 'warning',
                  text: error.error.message,
                  position: 'top',
                });
              }
          );
        }
      });
  }

  habilitarCalificacion(): void {
    this.canCalificar = true;
    this.canEditar = false;
    this.canAprobar = false;

    this.reValidacion = true;
  }

  openModalUpload(element: Anuencia, hashDoc: string, hashLote: string) {
    this.modalFirma.abrirModal();
  }

  aprobarCalificacion(): void {
    let anuenciaUpdate = new Anuencia();
    anuenciaUpdate.id = this.anuenciaValidacion.id;
    anuenciaUpdate.id = this.anuenciaValidacion.id;
    anuenciaUpdate.cumpleDocumentos = this.anuenciaValidacion.cumpleDocumentos;
    anuenciaUpdate.cumpleLineamientos = this.anuenciaValidacion.cumpleLineamientos;
    anuenciaUpdate.cumplePrecioMercado = this.anuenciaValidacion.cumplePrecioMercado;
    anuenciaUpdate.cumpleFactibilidad = this.anuenciaValidacion.cumpleFactibilidad;
    anuenciaUpdate.observacionAutorizacion = this.anuenciaValidacion.observacionAutorizacion;
    anuenciaUpdate.autorizacionPresupuesto = this.anuenciaValidacion.autorizacionPresupuesto;
    anuenciaUpdate.tipoAnuenciaDto = this.anuenciaValidacion.tipoAnuenciaDto;

    Swal.fire({
      text: '¿Desea aprobar la validación de la anuencia?',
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
      // en caso de confirmar se aprueba la calificacion de la anuencia
      if (result.value) {

        this.anuenciaService.autorizarAnuencia(anuenciaUpdate, sessionStorage.getItem("user")).subscribe((response) => {
          if (response) {
            this.anuenciaValidacion = response;

            Swal.fire({
              position: 'top',
              type: 'success',
              text: 'La validación de la anuencia se aprobó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            }).then((value) => {
              if (this.compuertaEvento != null && this.compuertaEvento.nodoDto.codigo == this.Const.AUTORIZACION) {
                /*const Toast = Swal.mixin({
                  toast: true,
                  position: 'bottom-end',
                  showConfirmButton: false,
                  timer: 3000
                })*/
                this.procesoService.validarCompuertaEvento(this.compuertaEvento, this.Const.APROBACION, sessionStorage.getItem("user")).subscribe(
                  (response) => {
                    if (response) {
                      /*Toast.fire({
                        type: 'success',
                        title: 'La compuerta se validó correctamente'
                      })*/

                      let tareaEvento = response.procesoNodos.find(item => {
                        return item.codigoUsuarioRealiza == null
                          && item.fechaRealiza == null
                          && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
                      });

                      if (tareaEvento) {
                        this.procesoService.realizarActividad(tareaEvento, sessionStorage.getItem("user")).subscribe((response) => {
                          if (response) {
                            //Generacion de notificacion
                            /*let notificacion: Notificacion = {
                              id: null,
                              fechaLectura: null,
                              fechaRegistro: null,
                              remitente: sessionStorage.getItem('user'),
                              destinatario: 'recepcionista_SA',
                              mensaje: tareaEvento.nodoDto.descripcion,
                              codigoEstatusAnuencia: this.anuenciaValidacion.estatusAnuenciaDto.codigo,
                              idAnuencia: this.anuenciaValidacion.id,
                              folioInterno: null,
                              formatoSalidaEstatus: null
                            };

                            this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

                            });*/

                            this.actualizarVista(response);

                            /*Toast.fire({
                              type: 'success',
                              title: 'La actividadd se realizó correctamente'
                            })*/
                          }
                        }, error => {
                          /*Toast.fire({
                            type: 'error',
                            title: 'Ocurrió un error al realizar la actividad'
                          })*/
                        });
                      }
                    }
                  }, error => {
                    /*Toast.fire({
                      type: 'error',
                      title: 'Ocurrió un error al validar la compuerta'
                    })*/
                  }
                )
              } else {
                this.actualizarVista(response.proceso);
              }
            });
          }
        }, error => {
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error al aprobar la validación de la anuencia.',
            footer: error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        });

      }
    });
  }

  autorizarAnuencia(selloAnuencia: any): void{

  }

  cerrarModal() {
    this.refreshDataSourceBandeja.emit(this.anuenciaValidacion);
    this.validacionService.cerrarModal();
  }

  validarCalifacion(): void {
    this.observacionService.getCountSinValidarObservacion(this.anuenciaValidacion.id).subscribe((data) => {
      if (data != null) {

        if (data.contador != null && data.contador > 0) {
          this.canCalificar = false;

          Swal.fire({
            type: 'info',
            position: 'top',
            text: 'No puede realizar el proceso de validación tiene pendiente' + '(' + data.contador + ')' + ' observacion(es) por validar.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        }
      }
    }, error => {
      Swal.fire({
        position: 'top',
        type: 'error',
        text: 'Ocurrió un error al aprobar la validación de la anuencia',
        footer: error.message,
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });
    });

  }

  // desvalida anuencia afectando estatus y sin modificar o agregar seguimiento
  desValidarV2(): void{
    let anuenciaUpdate = new Anuencia();
    anuenciaUpdate.id = this.anuenciaValidacion.id;
    let observa: string;
    /***/
    Swal.fire({
      text: '¿Desea des-validar la anuencia?',
      type: 'warning',
      position: 'top',
      input: 'textarea',
      showCancelButton: true,
      confirmButtonText: 'Si',
      cancelButtonText: 'No',
      confirmButtonColor: '#3085d6',
      allowOutsideClick: false,
      width: 500,
      cancelButtonColor: '#d33'
    }).then((result) => {
      // en caso de confirmar se regresa En Validacion
      if (result.value) {
        observa = result.value;
        this.alertWorkingService.alertWorking('Procesando...');
        this.anuenciaService.desValidarAnuencia(this.anuenciaValidacion, sessionStorage.getItem("user")).subscribe((response) => {
          if (response) {
            this.anuenciaValidacion = response;
            Swal.fire({
              position: 'top',
              type: 'success',
              text: 'La anuencia se des-validó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            }).then((value) => {
              if (response) {
                //realizar actividad
                this.procesoService.creaProcesoNodoDesValida(this.anuenciaValidacion.proceso, observa, sessionStorage.getItem("user")).subscribe((response) => {
                    //Realizar la tarea del proceso que corresponde al evento
                    if (response) {
                      this.actualizarVista(response);
                    }
                  }, error => {
                    this.alertWorkingService.cerrarAlertWorking();
                  }
                )
              } else {
                this.actualizarVista(response.proceso);
              }
            });
          }
        }, error => {
          this.alertWorkingService.cerrarAlertWorking();
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error al des-validar la anuencia',
            footer: error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        });

      }
    })
    /***/
  }

  desValidar(): void {
    let anuenciaUpdate = new Anuencia();
    anuenciaUpdate.id = this.anuenciaValidacion.id;

    Swal.fire({
      text: '¿Desea des-validar la anuencia?',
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
      // en caso de confirmar se califica la anuencia
      if (result.value) {
        //let esPreValidacion = this.anuenciaValidacion.preValidacion ? 'EN_PREVALIDACION' : 'EN_VALIDACION';

        this.anuenciaService.desValidarAnuencia(this.anuenciaValidacion, sessionStorage.getItem("user")).subscribe((response) => {
          if (response) {
            this.anuenciaValidacion = response;
            Swal.fire({
              position: 'top',
              type: 'success',
              text: 'La anuencia se des-validó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            }).then((value) => {
              if (this.compuertaEvento &&
                    (this.compuertaEvento.nodoDto.codigo == this.Const.AUTORIZACION
                      || this.compuertaEvento.nodoDto.codigo == this.Const.FINALIZACION
                      || this.compuertaEvento.nodoDto.codigo == this.Const.POS_FINALIZACION)) {
                /*const Toast = Swal.mixin({
                  toast: true,
                  position: 'bottom-end',
                  showConfirmButton: false,
                  timer: 3000
                });*/
                this.procesoService.validarCompuertaEvento(this.compuertaEvento, this.Const.DES_VALIDACION, sessionStorage.getItem("user")).subscribe(
                  (response) => {
                    //Realizar la tarea del proceso que corresponde al evento
                    if (response) {
                      /*Toast.fire({
                        type: 'success',
                        title: 'La compuerta se validó correctamente'
                      })*/

                      let tareaCompuertaVE = response.procesoNodos.find(item => {
                        return item.codigoUsuarioRealiza == null
                          && item.fechaRealiza == null
                          && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
                      });

                      if (tareaCompuertaVE) {
                        this.procesoService.realizarActividad(tareaCompuertaVE, sessionStorage.getItem("user")).subscribe((response) => {
                          if (response) {
                            /*let notificacion: Notificacion = {
                              id: null,
                              fechaLectura: null,
                              fechaRegistro: null,
                              remitente: sessionStorage.getItem('user'),
                              destinatario: 'recepcionista_SA',
                              mensaje: tareaCompuertaVE.nodoDto.descripcion,
                              codigoEstatusAnuencia: this.anuenciaValidacion.estatusAnuenciaDto.codigo,
                              idAnuencia: this.anuenciaValidacion.id,
                              folioInterno: null,
                              formatoSalidaEstatus: null
                            };

                            this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

                            });*/

                            this.actualizarVista(response);

                            /*Toast.fire({
                              type: 'success',
                              title: 'La actividadd se realizó correctamente'
                            })*/
                          }
                        }, error => {
                          /*Toast.fire({
                            type: 'error',
                            title: 'Ocurrió un error al realizar la actividad'
                          })*/
                        });
                      }
                    }

                    this.actualizarVista(response);

                  }, error => {
                    /*Toast.fire({
                      type: 'error',
                      title: 'Ocurrió un error al validar la compuerta'
                    })*/
                  }
                )
              } else {
                this.actualizarVista(response.proceso);
              }
            });
          }
        }, error => {
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error al des-validar la anuencia',
            footer: error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        });

      }
    })
  }

  openModalSeguimiento(): void {
    this.anuenciaSeguimientoSend = this.anuenciaValidacion;
    this.validacionService.cerrarModal();
    this.openModalSeguimientoAtajo.emit(this.anuenciaValidacion);
  }
}
