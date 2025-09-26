import {Component, EventEmitter, Input, OnInit, Output} from '@angular/core';
import {Documento} from '../../model/documento';
import {DocumentoService} from '../../services/documento.service';
import {AnuenciaService} from '../../services/anuencia.service';
import Swal from 'sweetalert2';
import {CatalogoSubCategoriaService} from '../../services/catalogo-sub-categoria.service';
import {SubCategoria} from '../../model/sub-categoria';
import {SubCategoriaDocumentoRequeridoService} from '../../services/sub-categoria-documento-requerido.service';
import {SubCategoriaDocumentoRequerido} from '../../model/sub-categoria-documento-requerido';
import {ModalSubcategoriaDocRequeridoService} from './modal-subcategoria-doc-requerido.service';

@Component({
  selector: 'app-alta-edicion-subcategoria-doc-requerido',
  templateUrl: './alta-edicion-subcategoria-doc-requerido.component.html',
  styleUrls: ['./alta-edicion-subcategoria-doc-requerido.component.css']
})
export class AltaEdicionSubcategoriaDocRequeridoComponent implements OnInit {
  @Input() subCocumentoRequeridoReceive: SubCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();
  @Output() subDocumentoRequeridoSaved = new EventEmitter();
  subDocumentoRequerido: SubCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();

  submitted = false;
  listaDocumentos: Documento[] = [];
  listaSubCategorias: SubCategoria[] = [];
  idDocumento: any;
  idSubCat: any;

  constructor(
      public modalSubcategoriaDocRequeridoService: ModalSubcategoriaDocRequeridoService,
      public subDocumentoRequeridoService: SubCategoriaDocumentoRequeridoService,
      public documentoService: DocumentoService,
      public anuenciaService: AnuenciaService,
      public catalogoSubCategoriaService: CatalogoSubCategoriaService
  ) {
  }

  ngOnInit() {
    this.getSubDocumentoRequerido();
    this.getDocumentos();
    this.consultarSubCategoriaActivas();
  }

  guardar(): void {

    const subCategoria = new SubCategoria();
    subCategoria.id = this.idSubCat;

    this.subDocumentoRequerido.idDocumento = this.idDocumento;
    this.subDocumentoRequerido.subCategoria = subCategoria;

    this.subDocumentoRequeridoService.guardar(this.subDocumentoRequerido).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: ' El registro se guardo correctamente.',
          position: 'top',
        });

        this.subDocumentoRequeridoSaved.emit(data);
        this.modalSubcategoriaDocRequeridoService.cerrarModal();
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

    const subCategoria = new SubCategoria();
    subCategoria.id = this.idSubCat;

    this.subDocumentoRequerido.idDocumento = this.idDocumento;
    this.subDocumentoRequerido.subCategoria = subCategoria;

    this.subDocumentoRequeridoService.actualizar(this.subDocumentoRequerido).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'El registro se actualizó correctamente.',
          position: 'top',
        });

        this.subDocumentoRequeridoSaved.emit(data);
        this.modalSubcategoriaDocRequeridoService.cerrarModal();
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

  getSubDocumentoRequerido(): void {

    if (this.subCocumentoRequeridoReceive != null && this.subCocumentoRequeridoReceive.id !== undefined && this.subCocumentoRequeridoReceive.id !== null) {

      this.subDocumentoRequeridoService.getById(this.subCocumentoRequeridoReceive.id).subscribe((data) => {
        if (data) {
          this.subDocumentoRequerido = data;
          this.idDocumento = data.idDocumento;
          this.idSubCat = data.subCategoria.id;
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
    if (this.subDocumentoRequerido.id) {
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
   *Método para concultar las subcategorias activas para la su configuracion.
   */
  consultarSubCategoriaActivas(): void {
    this.catalogoSubCategoriaService.getbyActivo().subscribe(
        (data) => {
          this.listaSubCategorias = data;
        }, error => {
          alert(error);
        }
    );
  }
}
