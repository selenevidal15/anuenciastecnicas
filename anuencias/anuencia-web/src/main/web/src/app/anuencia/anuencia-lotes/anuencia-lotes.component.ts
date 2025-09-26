import { Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild } from '@angular/core';
import { ModalLotesService } from './modal-lotes.service';
import { AnuenciaLote } from 'src/app/model/anuencia-lote';
import { AnuenciaLotesService } from 'src/app/services/anuencia-lotes.service';
import Swal from 'sweetalert2';
import { Big } from 'big.js';
import * as ClassicEditor from '@ckeditor/ckeditor5-build-classic';
import { ModalObservacionService } from '../observaciones/modal-observacion.service';
import { ParamObservacion } from '../../model/param-observacion';
import { ConstModule } from '../../util/const-module';
import { AnuenciaLoteSolventaObservacion } from '../../model/anuencia-lote-solventa-observacion';
import { ObservacionService } from '../../services/observacion.service';
import { AnuenciaObservacion } from '../../model/anuencia-observacion';
import { ValidaGenericUtilService } from '../../util/valida-generic-util.service';
import { AlertWorkingService} from '../../util/alert-working.service';
import { Anuencia } from '../../model/anuencia';
import { PermisoService } from '../../services/permiso.service';
import { MatPaginator, MatSort, MatTable, MatTableDataSource, MatPaginatorIntl } from '@angular/material';
import { DatatableConfigGeneral } from '../../data-table-config/data-tabla-collapse';
import { UnidadMedida } from 'src/app/model/unidad_medida';
import { SubCategoria } from 'src/app/model/sub-categoria';
import { SubCategoriaDocumentoRequerido } from 'src/app/model/sub-categoria-documento-requerido';
import { SubCategoriaDocumentoDto } from 'src/app/model/sub-categoria-documento';
import { Categoria } from 'src/app/model/categoria';
import { Proyecto } from 'src/app/model/proyecto';
import { Partida } from 'src/app/model/partida';
import { Articulo } from 'src/app/model/articulo';
import * as $ from 'jquery';
import { ModalUploadLoteService } from '../upload-file-lote/modal-upload-lote.service';
import { Proveedor } from '../../model/proveedor';
import { DatePipe } from '@angular/common';
//import '@ckeditor/ckeditor5-build-classic/build/translations/es';

@Component({
  selector: 'anuencia-lotes',
  templateUrl: './anuencia-lotes.component.html',
  styleUrls: ['./anuencia-lotes.component.css',
    '../../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})

export class AnuenciaLotesComponent implements OnInit {
  @ViewChild('richText') richText: ElementRef;
  @ViewChild('richTextAbrev') richTextAbrev: ElementRef;
  @Output() refreshObservacion = new EventEmitter<any>();
  @Input() paramLote: AnuenciaLote;
  @Input() paramAnuencia: Anuencia;
  @Input() paramAnuenciaLoteSend: SubCategoriaDocumentoDto;

  @Output() loteSaved = new EventEmitter();
  @Input() paramObservacionSend: ParamObservacion = new ParamObservacion();
  @Input() observacionDetalleLote: AnuenciaObservacion = new AnuenciaObservacion();
  @Input() paqueteDocumentoParamLote: SubCategoriaDocumentoDto;

  MODULOCONF = ConstModule;
  validList: AnuenciaObservacion[] = [];
  observacion: AnuenciaObservacion = new AnuenciaObservacion();

  anuenciaLote: AnuenciaLote = new AnuenciaLote();
  incluyeIva = true;
  preciofixed: Big = new Big(0);
  precioDesglosado: Big = new Big(0);

  public Editor = ClassicEditor;
  listaProyectos: Proyecto[];
  listaPartidas: Partida[];
  listaArticulos: Articulo[];
  listaCategorias: Categoria[];
  listaSubCategorias: SubCategoria[];
  listaUnidadesMedida: UnidadMedida[];
  private archivoSeleccionado: File;
  documentoReqSeleccionado: SubCategoriaDocumentoRequerido;
  idDocumentoEdited: number;
  nombreDocumento: string;
  fechaDocumento: any;
  proveedor: Proveedor;

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  @ViewChild('tableDocRecurso') tableDocRecurso: MatTable<any>;
  listaSubCategoriaDocumentos = new MatTableDataSource<SubCategoriaDocumentoRequerido>([]);
  displayedColumnsRecursoDocumento: string[] = ['descripcion', 'opcional', 'nombreArchivo', 'rutaArchivo'];
  paginaDoc: MatPaginatorIntl = new MatPaginatorIntl();
  observacionDetalle: AnuenciaObservacion = new AnuenciaObservacion();
  banderaProveedor: boolean = false;
  proyectoId: any;
  partidaId: any;
  articuloId: any;
  articuloNombre: any;
  unidadMedidaId: any;
  categoriaId: any;
  subCategoriaId: any;
  //expandedElement: AnuenciaDocumentoRequeridoDto = new AnuenciaDocumentoRequeridoDto();

  constructor(public modalLotesService: ModalLotesService,
              public anuenciaLotesService: AnuenciaLotesService,
              private element: ElementRef,
              public modalObservacion: ModalObservacionService,
              public observacionService: ObservacionService,
              public validaService: ValidaGenericUtilService,
              public permisoService: PermisoService,
              public modalUploadLote: ModalUploadLoteService,
              public alertWorkingService: AlertWorkingService,
              private datePipe: DatePipe) {
  }

  contarDescAbrev(event: any){
    var len = this.anuenciaLote.descripcionLoteAbrev.replace(/<("[^"]*"|'[^']*'|[^'">])*>/gi, '')
     .replace(/&nbsp;/gi,' ')
     .replace(/^\s+|\s+$|\.$|,$|\s+$/g, '');
    len = len.trim();
    //console.log("text:"+len);
    //console.log("longitud:"+len.length);
    $('#longitud_abrev').text("Longitud Actual: " + len.length  +" caracteres");
  }

  previousKey: number = -1;
  quitarEspacios(event: any) {
    //console.log(event);
    if (this.previousKey == -1) {
      this.previousKey = event.keyCode;
    } else {
      if (event.keyCode == 32 && this.previousKey == event.keyCode) {
        event.preventDefault();
        return false;
      } else {
        this.previousKey = event.keyCode;
      }
    }
  }

  ngOnInit() {
    $('#detalleObserv').hide();
    this.resetLote();
    //console.log("lote:"+this.paramLote +"idLote:"+ this.paramLote.id);

    this.anuenciaLotesService.getProyectos(this.paramAnuencia.catalogoEntidadesDto.id).subscribe((response) => {
      if (response.length > 0) {

        response = response.sort((a, b): number => {
            if (a.nombre > b.nombre) { return 1; }
            if (a.nombre < b.nombre) { return -1; }
            return 0;
          })

        this.listaProyectos = response;
      }
    });


    if (this.paramLote && this.paramLote.id) {

      if (this.paramLote.proyecto != null) {
         this.anuenciaLotesService.getPartidasByProyecto(this.paramLote.proyecto).subscribe((response) => {
           if (response.length > 0) {

             response = response.sort((a, b): number => {
               if (a.nombre > b.nombre) { return 1; }
               if (a.nombre < b.nombre) { return -1; }
               return 0;
             });

             this.listaPartidas = response;
           }
         });
       }

       if (this.paramLote.partida != null){
         this.anuenciaLotesService.getArticulosByPartidaAndEbsOracle(this.paramLote.partida.id,this.paramAnuencia.catalogoEntidadesDto.ebsOracle).subscribe((response) => {
           this.listaArticulos = [];
           if (response.length > 0){
             response = response.sort((a,b): number => {
               if (a.codigoArticulo > b.codigoArticulo) { return 1; }
               if (a.codigoArticulo < b.codigoArticulo) { return -1; }
               return 0;
             })
             this.listaArticulos = response;
           }
         });
       }

       if(this.paramLote.partida != null){
         this.anuenciaLotesService.getCategoriasByPartida(this.paramLote.partida.id).subscribe((response) => {
           this.listaCategorias = [];
           if (response.length > 0) {
             response = response.sort((a, b): number => {
                 if (a.orden > b.orden) { return 1; }
                 if (a.orden < b.orden) { return -1; }
                 return 0;
               })

             this.listaCategorias = response;
           }
         });
       }


      if (this.paramLote.categoria != null) {
        this.anuenciaLotesService.getSubCategoriasByCategoria(this.paramLote.categoria, this.paramLote.partida.id).subscribe((response) => {
          if (response.length > 0) {
            response = response.sort((a, b): number => {
              if (a.descripcion > b.descripcion) { return 1; }
              if (a.descripcion < b.descripcion) { return -1; }
              return 0;
            });

            this.listaSubCategorias = response;
          }
        });
      }


      if (this.paramLote.subCategoria != null) {
        if(this.paramLote.subCategoria.descripcion == this.MODULOCONF.CATEGORIZACION_COMODIN){
          this.anuenciaLotesService.getUnidadesMedida().subscribe((response) => {
            if (response.length > 0) {
              response = response.sort((a, b): number => {
                  if (a.descripcion > b.descripcion) { return 1; }
                  if (a.descripcion < b.descripcion) { return -1; }
                  return 0;
                })

              this.listaUnidadesMedida = response;
            }
          });

        }else{
            this.listaUnidadesMedida = [];
            if (this.paramAnuencia.catalogoEntidadesDto.ebsOracle != 'N'){
              if (this.paramLote.articulo != null && this.paramLote.articulo.unidadMedida.codigo != 'UNI'){
                 this.listaUnidadesMedida.push(this.paramLote.articulo.unidadMedida);
              }else{
                this.anuenciaLotesService.getUnidadesMedidaBySubCategoria(this.paramLote.subCategoria.id).subscribe((response) => {
                    if (response.length > 0) {
                      response = response.sort((a, b): number => {
                        if (a.descripcion > b.descripcion) { return 1; }
                        if (a.descripcion < b.descripcion) { return -1; }
                        return 0;
                      });
                      this.listaUnidadesMedida = response;
                    }
                });
              }
            }
            else{
                this.anuenciaLotesService.getUnidadesMedidaBySubCategoria(this.paramLote.subCategoria.id).subscribe((response) => {
                    if (response.length > 0) {
                      response = response.sort((a, b): number => {
                        if (a.descripcion > b.descripcion) { return 1; }
                        if (a.descripcion < b.descripcion) { return -1; }
                        return 0;
                      });
                      this.listaUnidadesMedida = response;
                    }
                });
            }
        }
      }

      this.anuenciaLotesService.getAnuenciaLote(this.paramLote.id).subscribe(
        (response) => {
          this.anuenciaLote = response;
          this.proyectoId =  this.anuenciaLote.proyecto.id;
          this.partidaId =  this.anuenciaLote.partida.id;
          if (this.anuenciaLote.articulo != null){
              this.articuloId = this.anuenciaLote.articulo.id;
              this.articuloNombre = this.anuenciaLote.articulo.nombreArticulo;
          }

          this.unidadMedidaId =  this.anuenciaLote.unidadMedidaDto.id;
          this.categoriaId =  this.anuenciaLote.categoria.id;
          this.subCategoriaId =  this.anuenciaLote.subCategoria.id;
          this.obtenerObservacionesASolventar();

          if ( response.subCategoria.documentosRequeridos != null) {
            response.subCategoria.documentosRequeridos = response.subCategoria.documentosRequeridos.sort((a, b): number => {
              if (a.id > b.id) { return 1; }
              if (a.id < b.id) { return -1; }
              return 0;
            });

            // tslint:disable-next-line:max-line-length
            this.listaSubCategoriaDocumentos = new MatTableDataSource<SubCategoriaDocumentoRequerido>(response.subCategoria.documentosRequeridos);
            this.listaSubCategoriaDocumentos.sort = this.sort;
            this.listaSubCategoriaDocumentos.paginator = this.paginator;
          }

          if (this.anuenciaLote.precioUnitario === this.anuenciaLote.precioFinal) {
            //Cambiar a verdadero el custom-switch
            //this.firstChild.nativeElement.checked = true;
            this.incluyeIva = true;
          }
        }, error => {
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error al obtener el lote',
            footer: error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        }
      );
    } else {
      if (this.paramLote.idAnuencia) {
        this.anuenciaLote.idAnuencia = this.paramLote.idAnuencia;
        this.anuenciaLote.numeroLote = this.paramLote.numeroLote;
      }
    }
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

          $('#richTextAbrev > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > span.ck-file-dialog-button > button').css({
            display: 'none'
          });

          $('#richTextAbrev > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > div:nth-child(10) > button').css({
            display: 'none'
          });

          $('#richTextAbrev > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > div:nth-child(11)').css({
            display: 'none'
          });

          $('#richTextAbrev > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > div:nth-child(11)').css({
            display: 'none'
          });

          $('#richTextAbrev > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > button:nth-child(9)').css({
            display: 'none'
          });

          $('#richTextAbrev > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > button:nth-child(12)').css({
            display: 'none'
          });

                                //ck ck-reset ck-editor ck-rounded-            //ck ck-editor__top ck-reset_all
          $('#richTextAbrev > div.ck.ck-reset.ck-editor.ck-rounded-corners > div.ck.ck-editor__top.ck-reset_all > div > div.ck.ck-sticky-panel__content > div > button.ck.ck-button.ck-disabled.ck-off').css({
            display: 'none'
          });

        },
        150);
  }

  resetLote(): void {
    this.anuenciaLote.cantidad = 1;
    this.anuenciaLote.precioUnitario = new Big(0.00);
    this.anuenciaLote.valorUnitario = new Big(0.00);
    this.anuenciaLote.baseCalculoIva = new Big(0.00);
    this.anuenciaLote.iva = new Big(0.00);
    this.anuenciaLote.precioFinal = new Big(0.00);
    this.anuenciaLote.monto = new Big(0.00);
    this.anuenciaLote.activo = true;
    this.anuenciaLote.descripcionLote = null;
    this.anuenciaLote.descripcionLoteAbrev = null;

    this.preciofixed = new Big(0);
    this.precioDesglosado = new Big(0);
  }

  guardar(): void {
    if (this.validarLote()) {
      this.alertWorkingService.alertWorking('Guardando...');

      this.anuenciaLotesService.guardarAnuenciaLote(this.anuenciaLote).subscribe(
          (response) => {
            this.alertWorkingService.cerrarAlertWorking();

            this.loteSaved.emit(response);
            Swal.fire({
              position: 'top',
              type: 'success',
              text: 'El lote se guardó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            }).then((result) => {
              if (result.value) {
                this.anuenciaLote = new AnuenciaLote();
                this.modalLotesService.cerrarModal();
              }
            });
          }, error => {
            this.alertWorkingService.cerrarAlertWorking();
            Swal.fire({
              position: 'top',
              type: 'error',
              text: 'Ocurrió un error al guardar el lote',
              footer: error.message,
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            });
          }
      );
    }
  }

  actualizar(): void {
    if (this.validarLote()) {
      this.alertWorkingService.alertWorking('Actualizando...');

      this.anuenciaLotesService.actualizarAnuenciaLote(this.anuenciaLote).subscribe(
          (response) => {
            this.alertWorkingService.cerrarAlertWorking();

            this.loteSaved.emit(response);
            Swal.fire({
              position: 'top',
              type: 'success',
              text: 'El lote se actualizó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            }).then((result) => {
              if (result.value) {
                this.anuenciaLote = new AnuenciaLote();
                this.modalLotesService.cerrarModal();
              }
            });
          }, error => {
            this.alertWorkingService.cerrarAlertWorking();

            Swal.fire({
              position: 'top',
              type: 'error',
              text: 'Ocurrió un error al actualizar el lote',
              footer: error.message,
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            });
          }
      );
    }
  }

  changeDesgloseIva(): void {
    this.incluyeIva = !this.incluyeIva;
    this.recalculo(null);
  }

  /*Función que recalcula los montos de la partida
    1.- Resetear los valores de la tabla
    2.- Debe existir cantidad y precio unitario para realizar el recalculo
  */
  recalculo(event: any) { // without type info
    this.anuenciaLote.baseCalculoIva = new Big(0.00);
    this.anuenciaLote.iva = new Big(0.00);
    this.anuenciaLote.precioFinal = new Big(0.00);
    this.anuenciaLote.monto = new Big(0.00);
    this.preciofixed = new Big(0);
    this.precioDesglosado = new Big(0);

    if (this.anuenciaLote.cantidad != null && this.anuenciaLote.precioUnitario != null) {

      this.anuenciaLote.precioUnitario = new Big(this.anuenciaLote.precioUnitario);

      if (this.anuenciaLote.cantidad > 0 && this.anuenciaLote.precioUnitario.gt(new Big(0))) {

        this.preciofixed = new Big(this.anuenciaLote.precioUnitario.toFixed(2));

        if (this.incluyeIva) {
          // ajustar el valor y desglosar el iva al precioUnitario
          if (this.anuenciaLote.precioUnitario.gt(this.preciofixed) || this.anuenciaLote.precioUnitario.lt(this.preciofixed)) {
            this.anuenciaLote.precioUnitario = new Big(this.anuenciaLote.precioUnitario.toFixed(2));
          }

          this.precioDesglosado = this.anuenciaLote.precioUnitario.div(new Big(1.16));
          this.anuenciaLote.precioFinal = this.anuenciaLote.precioUnitario;
          this.anuenciaLote.valorUnitario = new Big(this.precioDesglosado.toFixed(2));
        } else {
          this.anuenciaLote.precioFinal = new Big(this.anuenciaLote.precioUnitario.mul(new Big(1.16)).toFixed(2));
          this.anuenciaLote.valorUnitario = new Big(this.anuenciaLote.precioUnitario);
        }

        this.anuenciaLote.baseCalculoIva = new Big((this.precioDesglosado.gt(new Big(0)) ? this.precioDesglosado : this.anuenciaLote.precioUnitario).mul(this.anuenciaLote.cantidad).toFixed(6));
        this.anuenciaLote.iva = new Big(this.anuenciaLote.baseCalculoIva.mul(new Big(0.16)).toFixed(2));

        // monto = precioFinal * cantidad
        this.anuenciaLote.monto = this.anuenciaLote.precioFinal.mul(this.anuenciaLote.cantidad);
      }
    }
  }

  // FUNCIONES GENERALES PARA EL MECANISMO DE SOLVENTACION DE OBSERVACIONES.
  obtenerObservacionesASolventar(): void {
    this.observacionService.obtenerObservacionesSolventar(this.anuenciaLote.idAnuencia).subscribe((response) => {
      if (response) {
        this.validList = response;
      }
    });
  }

  /**
   * Metodos para las observaciones.
   * @param ANUENCIA
   * @param ANUENCIA_JUST
   * @param idEntidadGenerica
   * @param datoInicial
   */
  openObservacion(ANUENCIA: string, ANUENCIA_JUST: string, idEntidadGenerica: number, datoInicial: any) {
    // Envio de parametros para la alta o edicion de una columna a observar.

    if (datoInicial === undefined || datoInicial === null || datoInicial === '') {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'No hay informacion que observar',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    } else {
      this.paramObservacionSend = new ParamObservacion();
      this.paramObservacionSend.modulo = ANUENCIA;
      this.paramObservacionSend.columna = ANUENCIA_JUST;
      this.paramObservacionSend.idEntidadGenerica = idEntidadGenerica;
      this.paramObservacionSend.datoInicial = datoInicial.toString();
      this.paramObservacionSend.anuencia.id = this.anuenciaLote.idAnuencia;

      this.modalObservacion.abrirModal();
    }
  }

  soventarObservacionAnuenciaLote(): void {
    const solventa: AnuenciaLoteSolventaObservacion = new AnuenciaLoteSolventaObservacion();

    solventa.lote = this.anuenciaLote;
    solventa.observacion = this.observacion;

    this.observacionService.soventarObservacionAnuenciaLote(solventa).subscribe((response) => {
      if (response != null && response.observacion != null) {
        this.anuenciaLote = response.lote;

        this.obtenerObservacionesASolventar();

        Swal.fire({
          position: 'top',
          type: 'success',
          text: 'Ajuste de observacion registrado.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    });
  }

  public obtieneSolventaObservacion(modulo: string, columna, idEntidadGenerica: number, datoFinal: any): void {

    if (this.validaService.validarEditarColumnaObservacion(this.paramAnuencia)) {
      this.observacion = new AnuenciaObservacion();

      if (this.validList !== undefined &&
          this.validList.length > 0) {

        this.observacion = this.validaService.getGenericObservacion(this.validList, modulo, columna, idEntidadGenerica, datoFinal, null);

        if (this.observacion != null && this.observacion.datoFinal != null) {
          if (modulo === this.MODULOCONF.ANUENCIA_LOT) {
            this.soventarObservacionAnuenciaLote();
          }
        } else if (this.observacion == null) {
          if (modulo === this.MODULOCONF.ANUENCIA_LOT) {

            this.observacion = new AnuenciaObservacion();
            this.observacion.datoFinal = datoFinal;
            this.observacion.modulo = modulo;
            this.observacion.nombreColumna = columna;
            this.observacion.idAnuenciaLote = this.anuenciaLote.id;
            this.observacion.idAnuencia = this.paramAnuencia.id;

            if (this.observacion.datoFinal != null && this.observacion.modulo != null && this.observacion.nombreColumna) {
              this.soventarObservacionAnuenciaLote();
            }
          }
        }
      }
    }
  }

  consultarAnuenciaLote(idLote: number) {
    this.anuenciaLotesService.getAnuenciaLote(idLote).subscribe(
      (response) => {
        response.subCategoria.documentosRequeridos = response.subCategoria.documentosRequeridos.sort((a, b): number => {
            if (a.id > b.id) { return 1; }
            if (a.id < b.id) { return -1; }
            return 0;
          })

        this.listaSubCategoriaDocumentos = new MatTableDataSource<SubCategoriaDocumentoRequerido>(response.subCategoria.documentosRequeridos);
        this.listaSubCategoriaDocumentos.sort = this.sort;
        this.listaSubCategoriaDocumentos.paginator = this.paginator;
      }, error => {
        Swal.fire({
          position: 'top',
          type: 'error',
          text: 'Ocurrió un error al obtener el lote',
          footer: error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    );
  }

  // seleccionarArchivo(event) {
  //   this.archivoSeleccionado = event.target.files[0];
  // }

  subirArchivo(archivo: File, idLote: number, docReq: SubCategoriaDocumentoRequerido) {

    if ((this.archivoSeleccionado == null && this.idDocumentoEdited == null) || this.nombreDocumento == null || this.fechaDocumento == null) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Sin archivo que guardar.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    }

    this.alertWorkingService.alertWorking("Cargando...");

    const formData = new FormData();

    let observacion: AnuenciaObservacion = new AnuenciaObservacion();

    if (this.paramAnuencia.estatusAnuenciaDto.codigo === this.MODULOCONF.ESTATUS_ANUENCIA_CONOBSERVACION) {
      this.observacion = new AnuenciaObservacion();
      observacion.datoFinal = this.archivoSeleccionado.name;
      observacion.modulo = this.MODULOCONF.ANUENCIA_SUB_CAT_DOC;
      observacion.nombreColumna = this.MODULOCONF.SUBCATEGORIA_DOC_CVE;
    }

    formData.append('archivo', this.archivoSeleccionado);
    formData.append('id_lote', "" + this.anuenciaLote.id);
    formData.append('id_docRequerido', "" + docReq.id);
    formData.append('id_SubcategoriaDocumento', '' + (this.idDocumentoEdited ?  this.idDocumentoEdited : 0));
    formData.append('proveedor', '' + (this.proveedor !== undefined && this.proveedor !== null ?  this.proveedor.id : 0));
    formData.append('nombreDocumento', this.nombreDocumento);
    formData.append('fechaDocumento', new Date(this.datePipe.transform(this.fechaDocumento, 'yyyy-MM-dd z')).toString());
    formData.append('usuario', sessionStorage.getItem('user'));
    formData.append('observacion', observacion != null ? JSON.stringify(observacion) : JSON.stringify(new AnuenciaObservacion()));
    // @ts-ignore
    this.anuenciaLotesService.subirArchivoLote(formData, this.anuenciaLote.id, docReq.id).subscribe(
      (data) => {
        this.alertWorkingService.cerrarAlertWorking();

        Swal.fire({
          position: 'top',
          type: 'success',
          text: 'El Archivo se guardo correctamente',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.archivoSeleccionado = null;
        this.consultarAnuenciaLote(this.anuenciaLote.id);
      }, error => {
        this.alertWorkingService.cerrarAlertWorking();

        Swal.fire({
          position: 'top',
          type: 'error',
          text: 'Ocurrió un error al guardar el archivo',
          footer: error.error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    );
  }

  eliminarDocumento(idRecursoDocumento: number) {
    Swal.fire({
      text: '¿Desea eliminar el documento?',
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
        this.anuenciaLotesService.elimnarRecursoDocumento(idRecursoDocumento, this.MODULOCONF.SUBCATEGORIA_DOC_CVE).subscribe(
          (data) => {
            Swal.fire({
              position: 'top',
              type: 'success',
              text: 'El Archivo se eliminó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            });

            this.consultarAnuenciaLote(this.anuenciaLote.id);
          }, error => {
            Swal.fire({
              position: 'top',
              type: 'error',
              text: 'Ocurrió un error al eliminar el archivo',
              footer: error.error.message,
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            });
          }
        );
      }
    });
  }

  descargarDocumento(id: number) {
    this.anuenciaLotesService.descargarRecursoDocumento(id).subscribe(
      (data) => {
        if (data) {
          let byteCharacters = atob(data.file);
          let byteNumbers = new Array(byteCharacters.length);

          for (var i = 0; i < byteCharacters.length; i++) {
            byteNumbers[i] = byteCharacters.charCodeAt(i);
          }

          var byteArray = new Uint8Array(byteNumbers);
          var file = new Blob([byteArray]);
          var fileURL = URL.createObjectURL(file);

          const anchor = document.createElement('a');
          anchor.download = data.fileName;
          anchor.href = fileURL;
          anchor.click();
        }
      }, error => {
        alert(error);
      });
  }

  onProyectoSelected($event: any): void {
    if (this.proyectoId != null && this.proyectoId !== undefined) {
      let proyecto = new Proyecto();
      proyecto.id = this.proyectoId;
      this.anuenciaLote.proyecto = proyecto;

      const proyectoSolventacion = this.listaProyectos.find(item => {
            return item.id === this.proyectoId;
        });

        if (proyectoSolventacion != null) {
            this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_LOT, this.MODULOCONF.ANUENCIA_LOTE_CVE_PROYECTO, this.anuenciaLote.id, proyectoSolventacion.nombre);
        }

      this.buscarPartidasByProyecto(proyecto);
    }
  }

  onpartidaSelected($event: any): void {

    if(this.partidaId != null && this.partidaId !== undefined) {
      let partida = new Partida();

      partida.id =  this.partidaId;
      this.anuenciaLote.partida = partida;

      const partidaSeleccionada = this.listaPartidas.find(item => {
            return item.id === this.partidaId;
        });

      if (partidaSeleccionada != null) {
          this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_LOT, this.MODULOCONF.ANUENCIA_LOTE_CVE_PARTIDA, this.anuenciaLote.id, partidaSeleccionada.nombre);
      }

      if (this.paramAnuencia.catalogoEntidadesDto.ebsOracle != 'N')
         this.buscarArticuloByPartida(partida,this.paramAnuencia.catalogoEntidadesDto.ebsOracle);
      this.buscarCategoriaByPartida(partida);
    }
  }

  onarticuloSelected($event: any):void{
    if(this.articuloId != null && this.articuloId !== undefined){
      let articulo = new Articulo();
      articulo.id = this.articuloId;
      this.anuenciaLote.articulo = articulo;

      const articuloSeleccionado = this.listaArticulos.find(item => {
            return item.id === this.articuloId;
      });

      if (articuloSeleccionado != null){
          this.articuloNombre = articuloSeleccionado.nombreArticulo;
          articulo.unidadMedida = articuloSeleccionado.unidadMedida;
          //this.unidadMedidaId = articuloSeleccionado.unidadMedida.id;
          this.listaUnidadesMedida = new Array();
          if (articuloSeleccionado.unidadMedida.codigo != 'UNI'){
            this.listaUnidadesMedida.push(articuloSeleccionado.unidadMedida);
            this.unidadMedidaId = articuloSeleccionado.unidadMedida.id;
          }
          this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_LOT, this.MODULOCONF.ANUENCIA_LOTE_CVE_ARTICULO, this.anuenciaLote.id, articuloSeleccionado.nombreArticulo);
      }

    }
  }

  onUnidadMedidaSelected($event: any): void {
    if(this.unidadMedidaId !== null && this.unidadMedidaId !== undefined) {
      let unidadM = new UnidadMedida();
      unidadM.id = this.unidadMedidaId;

      this.anuenciaLote.unidadMedidaDto = unidadM;

      const unidaMedidaSeleccionada = this.listaUnidadesMedida.find(item => {
            return item.id === this.unidadMedidaId;
        });

      if(unidaMedidaSeleccionada != null) {
          this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_LOT, this.MODULOCONF.ANUENCIA_LOTE_CVE_UNIDAD_MED, this.anuenciaLote.id, unidaMedidaSeleccionada.descripcion);
      }
    }
  }

  onCategoriaSelected($event: any): void {

    if(this.categoriaId != null && this.categoriaId !== undefined) {
      let categoria = new Categoria();
      categoria.id = this.categoriaId;

      this.anuenciaLote.categoria = categoria;

        const categoriaSeleccionada = this.listaCategorias.find(item => {
            return item.id === this.categoriaId;
        });

        if (categoriaSeleccionada != null) {
            this.anuenciaLote.categoria.descripcion = categoriaSeleccionada.descripcion;
            this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_LOT, this.MODULOCONF.ANUENCIA_LOTE_CVE_CAT, this.anuenciaLote.id, categoriaSeleccionada.descripcion);
        }

      this.buscarSubCategoriasByCategoria(categoria);
    }
  }

  onSubCategoriaSelected($event: any): void {
    if (this.subCategoriaId != null && this.subCategoriaId !== undefined)  {
      let subCategoria = new SubCategoria();
      subCategoria.id = this.subCategoriaId;

      this.anuenciaLote.subCategoria = subCategoria;

        const subCatSeleccionada = this.listaSubCategorias.find(item => {
            return item.id === this.subCategoriaId;
        });

        if (subCatSeleccionada != null) {
          this.anuenciaLote.subCategoria.descripcion = subCatSeleccionada.descripcion;
          this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_LOT, this.MODULOCONF.ANUENCIA_LOTE_CVE_SUBCAT, this.anuenciaLote.id, subCatSeleccionada.descripcion);
        }

        if (this.paramAnuencia.catalogoEntidadesDto.ebsOracle != 'S' || (this.anuenciaLote.articulo != null && this.anuenciaLote.articulo.unidadMedida != null
              && this.anuenciaLote.articulo.unidadMedida.codigo == 'UNI')){
           this.buscarunidadMedidaBySubCategoria(subCategoria);
        }
    }
  }

  buscarPartidasByProyecto(proyectoSelected: Proyecto): void {
    if (proyectoSelected != null) {
      this.anuenciaLotesService.getPartidasByProyecto(proyectoSelected).subscribe((response) => {
        this.listaPartidas = response;
        this.partidaId = null;
        this.categoriaId = null;
        this.subCategoriaId = null;
        this.unidadMedidaId = null;


        if (this.paramAnuencia != null && this.paramAnuencia.estatusAnuenciaDto.codigo !== this.MODULOCONF.ESTATUS_ANUENCIA_CONOBSERVACION){
          this.anuenciaLote.partida = null;
          this.anuenciaLote.categoria = null;
          this.anuenciaLote.subCategoria = null;
        }
      });
    }
  }

  buscarArticuloByPartida(partidaSelect: Partida, ebsOracle: string){
    if (partidaSelect != null){
        /**/
        //this.anuenciaLotesService.getArticulosByPartida(partidaSelect.id).subscribe((response) => {
        this.anuenciaLotesService.getArticulosByPartidaAndEbsOracle(partidaSelect.id, ebsOracle).subscribe((response) => {
          this.listaArticulos = [];
          this.articuloId = null;
          this.articuloNombre = null;
          this.unidadMedidaId = null;

          if (response.length > 0) {
            response = response.sort((a, b): number => {
                if (a.codigoArticulo > b.codigoArticulo) { return 1; }
                if (a.codigoArticulo < b.codigoArticulo) { return -1; }
                return 0;
              })

            this.listaArticulos = response;

            if (this.paramAnuencia != null && this.paramAnuencia.estatusAnuenciaDto.codigo !== this.MODULOCONF.ESTATUS_ANUENCIA_CONOBSERVACION){
              this.anuenciaLote.categoria = null;
              this.anuenciaLote.subCategoria = null;
            }
          }
        });
        /**/
    }
  }


  buscarCategoriaByPartida(partidaSelect: Partida){
      if (partidaSelect != null) {
    this.anuenciaLotesService.getCategoriasByPartida(partidaSelect.id).subscribe((response) => {
      this.listaCategorias = [];
      if (response.length > 0) {
        response = response.sort((a, b): number => {
            if (a.orden > b.orden) { return 1; }
            if (a.orden < b.orden) { return -1; }
            return 0;
          })


          this.categoriaId = null;
          this.subCategoriaId = null;
          this.unidadMedidaId = null;


        this.listaCategorias = response;

        if (this.paramAnuencia != null && this.paramAnuencia.estatusAnuenciaDto.codigo !== this.MODULOCONF.ESTATUS_ANUENCIA_CONOBSERVACION){
          this.anuenciaLote.categoria = null;
          this.anuenciaLote.subCategoria = null;
        }
      }
    });
  }
  }

  buscarSubCategoriasByCategoria(categoriaSelected: Categoria): void {
    if (categoriaSelected != null) {
      this.anuenciaLotesService.getSubCategoriasByCategoria(categoriaSelected, this.partidaId).subscribe((response) => {
        this.listaSubCategorias = response;
        this.subCategoriaId = null;
        //this.unidadMedidaId = null;

        if (this.paramAnuencia != null && this.paramAnuencia.estatusAnuenciaDto.codigo !== this.MODULOCONF.ESTATUS_ANUENCIA_CONOBSERVACION){
          this.anuenciaLote.subCategoria = null;
        }
      });
    }
  }

  buscarunidadMedidaBySubCategoria(subCategoriaSelected: SubCategoria): void {
    if (subCategoriaSelected != null) {
      this.listaUnidadesMedida = [];
      this.unidadMedidaId = null;
      if(subCategoriaSelected.descripcion == this.MODULOCONF.CATEGORIZACION_COMODIN){
        this.unidadMedidaId = null;
        this.anuenciaLotesService.getUnidadesMedida().subscribe((response) => {
          if (response.length > 0) {

            response = response.sort((a, b): number => {
                if (a.descripcion > b.descripcion) { return 1; }
                if (a.descripcion < b.descripcion) { return -1; }
                return 0;
              })

            this.listaUnidadesMedida = response;
          }
        });

      }else{
        //busca las unidades de medida asociadas a la subcategoria
         this.anuenciaLotesService.getUnidadesMedidaBySubCategoria(subCategoriaSelected.id).subscribe((response) => {
           if (response.length > 0) {
              response = response.sort((a, b): number => {
                if (a.descripcion > b.descripcion) { return 1; }
                if (a.descripcion < b.descripcion) { return -1; }
                return 0;
              })
              this.listaUnidadesMedida = response;
           }

         });
      }
    }
  }

  validaComodinCategoria(): boolean {
    if(this.anuenciaLote.categoria) {
      if(this.anuenciaLote.categoria.descripcion == this.MODULOCONF.CATEGORIZACION_COMODIN) {
        return true;
      }else{
        return false;
      }
    }else{
      return false;
    }
  }

  validaComodinSubCategoria(): boolean {
    if (this.anuenciaLote.subCategoria) {
      if (this.anuenciaLote.subCategoria.descripcion == this.MODULOCONF.CATEGORIZACION_COMODIN) {
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  detalleObservacion(modulo: string, columna, idEntidadGenerica: number, datoFinal: any) {
    // @ts-ignore
    this.observacionDetalle = this.validaService.getDetalleObservacion(this.validList, modulo, columna, idEntidadGenerica, datoFinal);

    if (this.observacionDetalle.id) {
      $('#detalleObserv').show();
    }
  }

  cerrarModal() {
    $('#detalleObserv').hide();
  }

  cerrarModalLote() {
    if (this.anuenciaLote.id) {
      if (this.validarLote()) {
        this.loteSaved.emit(this.anuenciaLote);
        this.refreshObservacion.emit(null);

        this.modalLotesService.cerrarModal();
      }
    } else {
      this.refreshObservacion.emit(null);
      this.modalLotesService.cerrarModal();
    }
  }

  openModalUploadLote(element: SubCategoriaDocumentoRequerido) {
    this.documentoReqSeleccionado = element;
    this.paqueteDocumentoParamLote = null;
    this.banderaProveedor = element.requiereProveedor;
    this.modalUploadLote.abrirModal();
  }

  recibirFileLote($event: any): void {

    if($event != null) {
      this.idDocumentoEdited = $event.idDocumento;
      this.archivoSeleccionado = $event.archivo;
      this.nombreDocumento = $event.nombreDocumento;
      this.fechaDocumento = $event.fechaDocumento;
      this.proveedor = $event.proveedor;
      this.subirArchivo(null, null, this.documentoReqSeleccionado);
    } else {
      this.consultarAnuenciaLote(this.anuenciaLote.id);
    }
  }

  obtenerExtension(nombreDocumento:string):any{
   let lastIndexOf = nombreDocumento.lastIndexOf(".");
   let extension =  nombreDocumento.substring(lastIndexOf).toLowerCase();

   return extension;
  }

  sendDocumentoLote(element: SubCategoriaDocumentoDto) {
    this.paramLote = this.paramLote;
    this.paqueteDocumentoParamLote = element;
    this.documentoReqSeleccionado = new SubCategoriaDocumentoRequerido();
    this.documentoReqSeleccionado.id = element.idDocumentoRequerido;
    this.banderaProveedor = element.requiereProveedor;
    this.modalUploadLote.abrirModal();
  }

  validarLote(): boolean {
    let validado = true;

    if (this.proyectoId !== undefined && this.proyectoId != null) {

      this.anuenciaLote.proyecto.id = this.proyectoId;
    }

    if (this.partidaId !== undefined && this.partidaId !== null) {

      this.anuenciaLote.partida.id = this.partidaId;
    }

    if (this.paramAnuencia.catalogoEntidadesDto.ebsOracle != 'N'){
      if (this.articuloId !== undefined && this.articuloId != null){
           this.anuenciaLote.articulo.id = this.articuloId;
      }
    }

    if (this.unidadMedidaId !== undefined && this.unidadMedidaId !== null) {

      this.anuenciaLote.unidadMedidaDto.id = this.unidadMedidaId;
    }

    if (this.categoriaId !== undefined && this.categoriaId !== null) {

      this.anuenciaLote.categoria.id = this.categoriaId;
    }

    if (this.subCategoriaId !== undefined && this.subCategoriaId !== null) {

      this.anuenciaLote.subCategoria.id = this.subCategoriaId;
    }

    if (this.paramAnuencia.tipoAnuenciaDto.codigo === this.MODULOCONF.TIPO_DICTAMEN ) {

      if (this.proyectoId === undefined || this.proyectoId === null) {
        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'Es necesario seleccionar un proyecto.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });

        validado = false;
        return validado;
      }

      if (this.partidaId === undefined || this.partidaId === null) {
        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'Es necesario seleccionar una partida.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });

        validado = false;
        return validado;
      }
    }

    if (this.paramAnuencia.catalogoEntidadesDto.ebsOracle != 'N'){
      if (this.articuloId === undefined || this.articuloId === null) {
        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'Es necesario seleccionar un articulo.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });

        validado = false;
        return validado;
      }
    }



    if(this.anuenciaLote.cantidad === undefined || this.anuenciaLote.cantidad === null || this.anuenciaLote.cantidad === 0){
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario agregar una cantidad mayor a 0.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      validado = false;
      return validado;
    }

    if(this.anuenciaLote.unidadMedidaDto === undefined || this.anuenciaLote.unidadMedidaDto === null
       || this.unidadMedidaId === undefined || this.unidadMedidaId === null){
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario agregar una unidad de medida.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      validado = false;
      return validado;
    }

    if(this.anuenciaLote.precioUnitario === undefined || this.anuenciaLote.precioUnitario === null ||
      (this.anuenciaLote.precioUnitario !== null ? this.anuenciaLote.precioUnitario.toFixed(2).toString() === '0.00' : true)){
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario agregar un precio mayor a 0.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      validado = false;
      return validado;
    }

    if(this.anuenciaLote.categoria === undefined || this.anuenciaLote.categoria === null
       ||this.categoriaId === undefined || this.categoriaId === null){
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario agregar una categoría.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      validado = false;
      return validado;
    }

    if(this.anuenciaLote.subCategoria === undefined || this.anuenciaLote.subCategoria === null
       ||this.subCategoriaId === undefined || this.subCategoriaId === null){
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario agregar una SubCategoría.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      validado = false;
      return validado;
    }

    if (this.anuenciaLote.descripcionLoteAbrev === undefined || this.anuenciaLote.descripcionLoteAbrev === null
       || this.anuenciaLote.descripcionLoteAbrev === '' || this.anuenciaLote.descripcionLoteAbrev === ' '){
         Swal.fire({
           type: 'info',
           position: 'top',
           text: 'Es necesario agregar una descripción abreviada.',
           showConfirmButton: true,
           allowOutsideClick: false,
           width: 500,
         });
         validado = false;
         return validado;
    }
    else{
          if (this.anuenciaLote.descripcionLoteAbrev != undefined && this.anuenciaLote.descripcionLoteAbrev != null
                && this.anuenciaLote.descripcionLoteAbrev != '' && this.anuenciaLote.descripcionLoteAbrev != ' '){
              var len = this.anuenciaLote.descripcionLoteAbrev.replace(/<("[^"]*"|'[^']*'|[^'">])*>/gi, '')
              .replace(/&nbsp;/gi,' ')
              .replace(/^\s+|\s+$|\.$|,$|\s+$/g, '');
              len = len.trim();
              //console.log("a1:"+len)
              //console.log("a2:"+len.length);
              if (len.length < 100 || len.length > 240){
                Swal.fire({
                  type: 'info',
                  position: 'top',
                  text: 'La descripción abreviada debe ser de 100 a 240 caracteres máximo',
                  showConfirmButton: true,
                  allowOutsideClick: false,
                  width: 500,
                });
                validado = false;
                return validado;
              }
          }
    }

    if (this.anuenciaLote.descripcionLote === undefined || this.anuenciaLote.descripcionLote === null
       || this.anuenciaLote.descripcionLote.trim() === ''){
         this.anuenciaLote.descripcionLote = '<p></p>';
    }

    return validado;
  }

  /**
   * Funciones para los ngSelect
   */
  clearModelProyecto() {
    if (this.proyectoId === undefined || this.proyectoId === null) {

      this.anuenciaLote.proyecto = null;
      this.anuenciaLote.partida = null;
      this.partidaId = null;
    }
  }

  refreshObservaciones(event:any) {
    this.obtenerObservacionesASolventar();
  }

  mostrarDetalleObservacion(): boolean {
    let valor = false;

    if (this.paramAnuencia != undefined && (this.permisoService.getPermission('CAPTURA', 'SOLVENTAR_OBSERVACION') && this.paramAnuencia.estatusAnuenciaDto.codigo === 'CONOBSERVACIONES') ||
        (this.permisoService.getPermission('CAPTURA', 'GENERAR_OBSERVACIONES' ) && (this.paramAnuencia.estatusAnuenciaDto.codigo === 'OBSERVACIONESSOLVENTADAS' || this.paramAnuencia.estatusAnuenciaDto.codigo === 'ENVALIDACION'))) {
      valor = true;
    } else {
      valor = false;
    }
    return valor;
  }

  disableCkEditor(): boolean {
    let valor = true;

    if (this.paramAnuencia !== undefined && this.paramAnuencia.estatusAnuenciaDto.codigo === 'REGISTROINTERNO') {
      valor = false;

      return valor;
    }

    if (this.paramAnuencia != undefined && (this.permisoService.getPermission('CAPTURA', 'SOLVENTAR_OBSERVACION') && this.paramAnuencia.estatusAnuenciaDto.codigo === 'CONOBSERVACIONES')) {
      valor = false;
    } else {
      valor = true;
    }
    return valor;
  }
}
