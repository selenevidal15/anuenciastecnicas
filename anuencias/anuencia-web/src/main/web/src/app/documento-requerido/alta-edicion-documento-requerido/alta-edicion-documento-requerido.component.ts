import {Component, EventEmitter, Input, OnInit, Output} from '@angular/core';
import {ModalCatalogoCategoriaService} from '../../catalogo-categoria/alta-edicion-categoria/modal-catalogo-categoria.service';
import Swal from "sweetalert2";
import {AnuenciaDocumentoRequeridoDto} from '../../model/anuencia-documento-requeridoDto';
import {DocumentoRequeridoService} from '../../services/documento-requerido.service';
import {DocumentoService} from '../../services/documento.service';
import {Documento} from '../../model/documento';
import {TipoAnuenciaDto} from '../../model/tipo-anuencia-dto';
import {AnuenciaService} from '../../services/anuencia.service';
import {ModalDocumentoRequeridoService} from './modal-documento-requerido.service';

@Component({
  selector: 'app-alta-edicion-documento-requerido',
  templateUrl: './alta-edicion-documento-requerido.component.html',
  styleUrls: ['./alta-edicion-documento-requerido.component.css']
})
export class AltaEdicionDocumentoRequeridoComponent implements OnInit {
  @Input() documentoRequeridoReceive: AnuenciaDocumentoRequeridoDto = new AnuenciaDocumentoRequeridoDto();
  @Output() documentoRequeridoSaved = new EventEmitter();
  documentoRequerido: AnuenciaDocumentoRequeridoDto = new AnuenciaDocumentoRequeridoDto();
  submitted = false;
  listaDocumentos: Documento[] = [];
  listaTipoAnuencia: TipoAnuenciaDto[] = [];
  idDocumento: any;
  idTipoAnuencia: any;

  constructor(
      public modalDocumentoRequeridoService: ModalDocumentoRequeridoService,
      public documentoRequeridoService: DocumentoRequeridoService,
      public documentoService: DocumentoService,
      public anuenciaService: AnuenciaService
  ) {
  }

  ngOnInit() {
    this.getDocumentoRequerido();
    this.getDocumentos();
    this.consultarTipoAnuencia();
  }

  guardar(): void {

    const tipo = new TipoAnuenciaDto();
    tipo.id = this.idTipoAnuencia;

    this.documentoRequerido.idDocumento = this.idDocumento;
    this.documentoRequerido.tipoAnuenciaDto = tipo;

    this.documentoRequeridoService.guardar(this.documentoRequerido).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: ' El registro se guardo correctamente.',
          position: 'top',
        });

        this.documentoRequeridoSaved.emit(data);
        this.modalDocumentoRequeridoService.cerrarModal();
      }
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.error.message
      });
    });
  }

  actualizar(): void {
    this.documentoRequeridoService.actualizar(this.documentoRequerido).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'El registro se actualizó correctamente.',
          position: 'top',
        });

        this.documentoRequeridoSaved.emit(data);
        this.modalDocumentoRequeridoService.cerrarModal();
      }
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.error.message
      });
    });
  }

  getDocumentoRequerido(): void {

    if (this.documentoRequeridoReceive != null && this.documentoRequeridoReceive.id !== undefined && this.documentoRequeridoReceive.id !== null) {

      this.documentoRequeridoService.getById(this.documentoRequeridoReceive.id).subscribe((data) => {
        if (data) {
          this.documentoRequerido = data;
          this.idDocumento = data.idDocumento;
          this.idTipoAnuencia = data.tipoAnuenciaDto.id;
        }
      }, error => {
        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: error.error.message
        });
      });
    }
  }

  onSumit() {
    if (this.documentoRequerido.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }

  getDocumentos() {
    this.documentoService.listaActivos().subscribe((data) => {
      this.listaDocumentos = data;

    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.error.message
      });
    });
  }

  /**
   *Método para concultar los tipo de anuencia.
   */
  consultarTipoAnuencia(): void {
    this.anuenciaService.obtenerTipoAnuencia().subscribe(
        (data) => {
          this.listaTipoAnuencia = data;
        }, error => {
          alert(error);
        }
    );
  }
}
