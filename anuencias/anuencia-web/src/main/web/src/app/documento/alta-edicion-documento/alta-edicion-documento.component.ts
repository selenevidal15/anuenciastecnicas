import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { Documento } from 'src/app/model/documento';
import { TipoDocumento } from 'src/app/model/tipo-documento';
import { DocumentoService } from 'src/app/services/documento.service';
import { TipoDocumentoService } from 'src/app/services/tipo-documento.service';
import { SubtipoDocumentoService } from 'src/app/services/subtipo-documento.service';
import { ModalDocumentoService } from './modal-documento.service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { SubtipoDocumento } from 'src/app/model/subtipo-documento';

@Component({
  selector: 'app-alta-edicion-documento',
  templateUrl: './alta-edicion-documento.component.html',
  styleUrls: ['./alta-edicion-documento.component.css']
})
export class AltaEdicionDocumentoComponent implements OnInit {

  documento: Documento = new Documento();
  listaTiposDocumento: TipoDocumento[] = [];
  listaSubtiposDocumento: SubtipoDocumento[] = [];

  idTipoDocumento: number;
  idSubtipoDocumento: number;

  @Input() documentoReceive: Documento;
  @Input() index: number;

  @Output() documentoSaved = new EventEmitter<any>();

  constructor(public documentoService: DocumentoService,
    public tipoDocumentoService: TipoDocumentoService,
    public subtipoDocumentoService: SubtipoDocumentoService,
    public modalDocumentoService: ModalDocumentoService,
    private router: Router) { }

  ngOnInit() {
    if (this.documentoReceive != null && this.documentoReceive.id != null && this.documentoReceive.id !== undefined) {
      this.getDocumento();
      this.getTiposDocumento();
      this.getSubtiposDocumento();
    }
    else {
      this.getTiposDocumento();
    }
  }

  getDocumento() {
    this.documentoService.getById(this.documentoReceive.id).subscribe((data) => {
      if (data != null) {
        this.documento = data;
        this.idTipoDocumento = this.documento.tipo.id;
        this.idSubtipoDocumento = this.documento.subtipoDocumento.id;
      }
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.message
      });
    });
  }

  getTiposDocumento() {
    this.tipoDocumentoService.list().subscribe((data) => {
      if (data.length > 0) {
        this.listaTiposDocumento = data;

        this.listaTiposDocumento.sort((a, b) => {
          if (a.id > b.id) {
            return 1;
          }
          else if (a.id < b.id) {
            return -1;
          }
          else {
            return 0;
          }
        });
      }
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.message
      });
    })
  }

  getSubtiposDocumento(): void {
    this.subtipoDocumentoService.list().subscribe((data) => {
      if (data.length > 0) {
        this.listaSubtiposDocumento = data;
      }
    })
  }

  getSubtiposDocumentoByTipo(): void {
    if (this.idTipoDocumento != null && this.idTipoDocumento !== 0) {
      this.idSubtipoDocumento = null;

      this.subtipoDocumentoService.getByTipoDocumento(this.idTipoDocumento).subscribe((data) => {
        if (data.length > 0) {
          this.listaSubtiposDocumento = data;

          this.listaSubtiposDocumento.sort((a, b) => {
            if (a.id > b.id) {
              return 1;
            }
            else if (a.id < b.id) {
              return -1;
            }
            else {
              return 0;
            }
          });
        }
      }, error => {
        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: error.message
        });
      })
    }
  }

  onTipoDocumentoSelected(): void {
    if (this.idTipoDocumento != null && this.idTipoDocumento !== 0) {
      this.getSubtiposDocumentoByTipo();

      let tipoDocumento = new TipoDocumento();
      tipoDocumento.id = this.idTipoDocumento;
      this.documento.tipo = tipoDocumento;
    }
  }

  onSubtipoDocumentoSelected(): void {
    if (this.idSubtipoDocumento != null && this.idSubtipoDocumento !== 0) {
      let subtipoDocumento = new SubtipoDocumento();
      subtipoDocumento.id = this.idSubtipoDocumento;
      this.documento.subtipoDocumento = subtipoDocumento;
    }
  }

  guardar(): void {
    this.documentoService.guardar(this.documento).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'Registro Guardado Exitosamente.',
          position: 'top',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.documentoSaved.emit(data);
        this.modalDocumentoService.cerrarModal();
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
    this.documentoService.actualizar(this.documento).subscribe((data) => {
      if (data) {
        Swal.fire({
          title: 'Actualizado',
          type: 'success',
          text: 'Registro Actualizado  Exitosamente.',
          position: 'top',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.documentoSaved.emit(data);
        this.modalDocumentoService.cerrarModal();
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

  onSubmit() {
    if (this.documento.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }

  textRestriccion($event: any ): void {
    if (this.documento.codigo != null && this.documento.codigo !== '') {
      this.documento.codigo = this.documento.codigo.toUpperCase().replace(' ', '');
    }
  }

}
