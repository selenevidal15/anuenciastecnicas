import {Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import {ModalUploadLoteService} from './modal-upload-lote.service';
import {Proveedor} from 'src/app/model/proveedor';
import {AnuenciaService} from 'src/app/services/anuencia.service';
import {AnuenciaDocumentoService} from 'src/app/services/anuencia-documento.service';
import {DatePipe} from '@angular/common';
import {ModalObservacionService} from '../observaciones/modal-observacion.service';
import {ObservacionService} from '../../services/observacion.service';
import {ParamObservacion} from '../../model/param-observacion';
import Swal from 'sweetalert2';
import * as $ from 'jquery';
import {AnuenciaObservacion} from '../../model/anuencia-observacion';
import {ValidaGenericUtilService} from '../../util/valida-generic-util.service';
import {ConstModule} from '../../util/const-module';
import {Anuencia} from '../../model/anuencia';
import {PermisoService} from '../../services/permiso.service';
import {SubCategoriaDocumentoDto} from '../../model/sub-categoria-documento';
import {AnuenciaLote} from '../../model/anuencia-lote';
import {AnuenciaLotesService} from 'src/app/services/anuencia-lotes.service';
import {ProveedorService} from '../../services/proveedor.service';
import {FormControl} from '@angular/forms';

@Component({
  selector: 'app-upload-file-lote',
  templateUrl: './upload-file-lote.component.html',
  styleUrls: ['./upload-file-lote.component.css']
})
export class UploadFileLoteComponent implements OnInit {
  archivoSeleccionado: File;
  @Output() fileLoaded = new EventEmitter();
  @Output() fileLoadedLote = new EventEmitter();
  @ViewChild('fileInput') fileInput: ElementRef;

  proveedorSelected: Proveedor;
  paqueteEnvio: any = {};
  idDocumento: number;
  nombreDocumento: string;
  descripcionDocumento: string = '';
  idProveedor: number;
  idDocRequerido: number;
  fechaDocumento: any;
  @Input() paqueteReceiveLote: SubCategoriaDocumentoDto;
  @Input() paramObservacionSend: ParamObservacion = new ParamObservacion();
  @Input() paramAnuenciaUpl: Anuencia = new Anuencia();
  @Input() requiereProveedor: boolean = false;
  observacionDetalle: AnuenciaObservacion = new AnuenciaObservacion();
  observacion: AnuenciaObservacion = new AnuenciaObservacion();
  MODULOCONF = ConstModule;
  validList: AnuenciaObservacion[] = [];
  anuencia: Anuencia = new Anuencia();
  banderaProveedor: boolean = false;
  @Input() paramAnuenciaLoteUpl: AnuenciaLote;

  // componete de busqueda.
  searchProveedor: FormControl = new FormControl();
  proveedores: Proveedor[] = [];
  maxDate: string;

  constructor(public modalUploadLote: ModalUploadLoteService,
              public anuenciaService: AnuenciaService,
              public anuenciaDocumentoService: AnuenciaDocumentoService,
              private datePipe: DatePipe,
              public modalObservacion: ModalObservacionService,
              public permisoService: PermisoService,
              public validaService: ValidaGenericUtilService,
              public observacionService: ObservacionService,
              public anuenciaLotesService: AnuenciaLotesService,
              public proveedorService: ProveedorService) {
  }


  ngOnInit() {
    $('#detalleObserv').hide();
    this.maxDate = this.MODULOCONF.getMaxDate();

  if (this.paqueteReceiveLote != null) {
      this.anuenciaLotesService.getSubcategoriaDocumento(this.paqueteReceiveLote.id).subscribe((response) => {
        this.idProveedor = response.proveedor? response.proveedor.id : null;
        this.idDocRequerido = response.idDocumentoRequerido;
        this.idDocumento = response.id;
        this.nombreDocumento = response.nombre;
        this.descripcionDocumento = response.descripcion;
        this.fechaDocumento = this.formatearFecha(response.fecha);
        this.obtenerObservacionesASolventar(this.paramAnuenciaUpl.id);

        if (response.proveedor != null) {
          this.proveedorSelected = response.proveedor;
          this.searchProveedor.setValue(response.proveedor.rfc  + ' - ' + response.proveedor.nombre);
        }
      });
    }else{
      this.fechaDocumento = this.formatearFecha(new Date());
    }

    /**
     * Buscador dinamico bajo demanda de los proveedores.
     */
    this.searchProveedor.valueChanges.subscribe(
        term => {
          if (term !== '' && term.length > 0 && term.length >= 4) {
            this.proveedorService.search(term).subscribe((data) => {
              if (data !== undefined && data.length > 0) {
                this.proveedores = [];
                this.proveedores = data;
              }
            }, error => err => {
              this.proveedores = [];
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

  formatearFecha(fecha: any): any {
     return this.datePipe.transform(fecha, 'yyyy-MM-dd');
  }

  cerrarModal() {
    this.fileLoadedLote.emit(null);
    this.modalUploadLote.cerrarModal();
  }

  seleccionarArchivo(event) {
    this.archivoSeleccionado = event.target.files[0];
    //  this.subirArchivo(this.archivoSeleccionado, this.anuencia.id)

    if (this.validaService.validarEditarColumnaObservacion(this.paramAnuenciaUpl) &&  this.idDocumento != null) {
      this.validarDocumento();
    }
  }

  enviarArchivo() {
    if(this.validarEnvioArchivo()) {
      this.paqueteEnvio.idDocumento = this.idDocumento;
      this.paqueteEnvio.nombreDocumento = this.nombreDocumento;
      this.paqueteEnvio.fechaDocumento = this.fechaDocumento;
      this.paqueteEnvio.proveedor = this.proveedorSelected;
      this.paqueteEnvio.archivo = this.archivoSeleccionado;

      this.fileLoadedLote.emit(this.paqueteEnvio);
      this.modalUploadLote.cerrarModal();
    }
  }

  validarEnvioArchivo(): boolean {
    let validado = true;

    if(this.nombreDocumento === undefined || this.nombreDocumento === null
       || this.nombreDocumento === '' || this.nombreDocumento === ' '){
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario agregar un nombre al documento.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      validado = false;
      return validado;
    }

    if(this.fechaDocumento === undefined || this.fechaDocumento === null || this.fechaDocumento === ''){
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario agregar o corregir la fecha del documento.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      validado = false;
      return validado;
    }

    if(!this.MODULOCONF.validarFechaLesserToday(this.fechaDocumento)){
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'La fecha del documento es invalida.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return false;
    }

    if (this.requiereProveedor && this.proveedorSelected == null) {
      Swal.fire({
        position: 'top',
        type: 'info',
        text: 'El proveedor es requerido',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });

      validado = false;
      return validado;
    }

    return validado;
  }

  /*Inicia observación*/

  openObservacion(modulo: string, columna: string, idEntidadGenerica: number, datoInicial: any) {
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
      this.paramObservacionSend.modulo = modulo;
      this.paramObservacionSend.columna = columna;
      this.paramObservacionSend.idEntidadGenerica = idEntidadGenerica;
      this.paramObservacionSend.datoInicial = datoInicial.toString();
      this.paramObservacionSend.anuencia.id = this.paramAnuenciaUpl.id;

      this.modalObservacion.abrirModal();
    }
  }

  detalleObservacion(modulo: string, columna, idEntidadGenerica: number, datoFinal: any) {
    // @ts-ignore
    this.observacionDetalle = this.validaService.getDetalleObservacion(this.validList, modulo, columna, idEntidadGenerica, datoFinal);

    if (this.observacionDetalle.id) {
      $('#detalleObserv').show();
    }
  }


  cerrarModalDetalle() {
    $('#detalleObserv').hide();
  }

  public obtieneSolventaObservacion(modulo: string, columna, idEntidadGenerica: number, datoFinal: any): void {

    if (this.validaService.validarEditarColumnaObservacion(this.paramAnuenciaUpl)) {
      this.observacion = new AnuenciaObservacion();

      if (this.validList !== undefined &&
          this.validList.length > 0) {

        this.observacion = this.validaService.getGenericObservacion(this.validList, modulo, columna, idEntidadGenerica, datoFinal, null);

        if (this.observacion != null && this.observacion.datoFinal != null) {
          if (modulo === this.MODULOCONF.ANUENCIA_SUB_CAT_DOC) {
            this.solventarDocumentoObservacion();
          }
        } else if (this.observacion == null) {
          if (modulo === this.MODULOCONF.ANUENCIA_SUB_CAT_DOC) {

            this.observacion = new AnuenciaObservacion();
            this.observacion.datoFinal = datoFinal;
            this.observacion.modulo = modulo;
            this.observacion.nombreColumna = columna;

            if(columna === this.MODULOCONF.SUBCATEGORIA_DOC_CVE) {
              this.observacion.pivoteTipoObservacion = this.MODULOCONF.MODIFICO_DOCUMENTO;
            } else {
              this.observacion.pivoteTipoObservacion = this.MODULOCONF.MODIFICO_DATO;
            }

            if (this.observacion.datoFinal != null && this.observacion.modulo != null && this.observacion.nombreColumna) {
              this.solventarDocumentoObservacion();
            }
          }
        }
      }
    }
  }

  obtenerObservacionesASolventar(id): void {
    this.observacionService.obtenerObservacionesSolventar(id).subscribe((response) => {
      if (response) {
        this.validList = response;
      }
    });
  }

  solventarDocumentoObservacion() {
    const formData = new FormData();

    formData.append('archivo', this.archivoSeleccionado != null ? this.archivoSeleccionado : null);
    formData.append('id_lote', '' + this.paqueteReceiveLote.idAnuenciaLote);
    formData.append('id_docRequerido', '' + this.idDocRequerido);
    formData.append('id_SubcategoriaDocumento', '' + this.idDocumento);
    formData.append('proveedor', '' + (this.proveedorSelected !== undefined && this.proveedorSelected !== null ?  this.proveedorSelected.id : 0));
    formData.append('nombreDocumento', this.nombreDocumento);
    formData.append('fechaDocumento', new Date(this.datePipe.transform(this.fechaDocumento, 'yyyy-MM-dd z')).toString());
    formData.append('usuario', sessionStorage.getItem('user'));
    formData.append('observacion', this.observacion != null ? JSON.stringify(this.observacion) : JSON.stringify(new AnuenciaObservacion()));

    this.anuenciaLotesService.subirArchivoLote(formData, this.paqueteReceiveLote.idAnuenciaLote, this.idDocRequerido).subscribe(
        (data) => {
          Swal.fire({
            position: 'top',
            type: 'success',
            text: 'Observacion solventada correctamente',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
          this.obtenerObservacionesASolventar(this.paramAnuenciaUpl.id);
          this.archivoSeleccionado = null;
        }, error => {
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error',
            footer: error.error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        }
    );
  }

  /**
   * Metodo para valdiar el documento en caso de haber cambio o no.
   */
  validarDocumento() {

    if (this.archivoSeleccionado != null) {
      const formData = new FormData();

      formData.append('archivo', this.archivoSeleccionado);
      formData.append('id_anuencia', '' + this.paramAnuenciaUpl.id);
      formData.append('id_docRequerido', '' + this.idDocRequerido);
      formData.append('id_documento', '' + this.idDocumento);
      formData.append('nombreDocumento', this.nombreDocumento);
      formData.append('modulo', this.MODULOCONF.ANUENCIA_SUB_CAT_DOC);

      this.anuenciaDocumentoService.validarDocumento(formData).subscribe(
          (data) => {
            if (data.validar === 'VALIDADO') {
              this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_SUB_CAT_DOC, this.MODULOCONF.SUBCATEGORIA_DOC_CVE, this.idDocumento, this.descripcionDocumento);
            }
          }, error => {
            Swal.fire({
              position: 'top',
              type: 'error',
              text: 'Ocurrió un error',
              footer: error.error.message,
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            });

            this.fileInput.nativeElement.value = '';
            this.archivoSeleccionado = null;
          }
      );
    }
  }

  elegirProveedor($event: any, proveedor: Proveedor) {
    if (proveedor != null && proveedor.id) {
      this.proveedorSelected = proveedor;

      this.searchProveedor.setValue(proveedor.rfc  + ' - ' + proveedor.nombre);
      this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_SUB_CAT_DOC, this.MODULOCONF.SUBCATEGORIA_DOC_CVE_PROVEEDOR, this.idDocumento, this.proveedorSelected.nombre);
    }
  }

  refreshObservaciones(event:any) {
    this.obtenerObservacionesASolventar(this.paramAnuenciaUpl.id);
  }

  mostrarDetalleObservacion(): boolean {
    let valor = false;

    if (this.paramAnuenciaUpl !== undefined) {
       if (this.paramAnuenciaUpl !== undefined && (this.permisoService.getPermission('CAPTURA', 'SOLVENTAR_OBSERVACION') && this.paramAnuenciaUpl.estatusAnuenciaDto.codigo === 'CONOBSERVACIONES') ||
          (this.permisoService.getPermission('CAPTURA', 'GENERAR_OBSERVACIONES' ) && (this.paramAnuenciaUpl.estatusAnuenciaDto.codigo === 'OBSERVACIONESSOLVENTADAS' || this.paramAnuenciaUpl.estatusAnuenciaDto.codigo === 'ENVALIDACION'))) {
        valor = true;
      } else {
        valor = false;
      }
    } else {
      valor = false;
    }

    return valor;
  }
}
