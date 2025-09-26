import {Component, Input, OnInit, QueryList, ViewChild, ViewChildren} from '@angular/core';
import {MatPaginator, MatSort, MatTable, MatTableDataSource} from '@angular/material';
import {AnuenciaDocumentoRequeridoDto} from '../model/anuencia-documento-requeridoDto';
import {DocumentoRequeridoService} from '../services/documento-requerido.service';
import {ModalDocumentoRequeridoService} from './alta-edicion-documento-requerido/modal-documento-requerido.service';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {SubCategoriaDocumentoRequerido} from '../model/sub-categoria-documento-requerido';
import {SubCategoriaDocumentoRequeridoService} from '../services/sub-categoria-documento-requerido.service';
import {ModalSubcategoriaDocRequeridoService} from './alta-edicion-subcategoria-doc-requerido/modal-subcategoria-doc-requerido.service';
import {SubCategoria} from '../model/sub-categoria';
import Swal from "sweetalert2";

@Component({
  selector: 'app-documento-requerido',
  templateUrl: './documento-requerido.component.html',
  styleUrls: ['./documento-requerido.component.css',
    '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class DocumentoRequeridoComponent implements OnInit {
  @ViewChild('tableDocRequeridoAnuencia') tableDocAnuencia: MatTable<any>;
  @ViewChild('tableDocRequerido') tableDoc: MatTable<any>;

  @ViewChildren(MatPaginator) paginatorDocAnuencia = new QueryList<MatPaginator>();
  @ViewChildren(MatSort) sortDocAnuencia = new QueryList<MatSort>();

  @ViewChildren(MatPaginator) paginatorDoc = new QueryList<MatPaginator>();
  @ViewChildren(MatSort) sortDoc = new QueryList<MatSort>();

  @Input() documentoRequeridoSend: AnuenciaDocumentoRequeridoDto = new AnuenciaDocumentoRequeridoDto();

  listaDocumentoRequerido: AnuenciaDocumentoRequeridoDto[] = [];
  expandedElement: AnuenciaDocumentoRequeridoDto = new AnuenciaDocumentoRequeridoDto();
  listaDocumentoRequeridoSource = new MatTableDataSource<AnuenciaDocumentoRequeridoDto>([]);
  displayedColumnsDocRequeridos: string[] = ['#', 'descripcion', 'tipo', 'tipoDocumento' , 'optional', 'activo'];

  listaSubCategoriaDocumento: SubCategoriaDocumentoRequerido[] = [];
  expandedElementSubdDoc: SubCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();
  listaSubCategoriaDocumentoSource = new MatTableDataSource<SubCategoriaDocumentoRequerido>([]);
  displayedColumnssSubDocRequeridos: string[] = ['#', 'documento', 'categoria', 'subcategoria', 'optional', 'activo'];

  @Input() subDocumentoRequeridoSend: SubCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();

  banderaFiltro = false;
  valor: any;
  valorSubCat: any;
  modalOpen = true;

  constructor(
      public documentoRequeridoService: DocumentoRequeridoService,
      public subCategoriaDocReqService: SubCategoriaDocumentoRequeridoService,
      public modalDocumentoRequeridoService: ModalDocumentoRequeridoService,
      public modalSubDocReqService: ModalSubcategoriaDocRequeridoService
  ) {
  }

  ngOnInit() {
    this.obtenerDocumentosRequeridos();

    this.obtenerSubcategoriaDocumentosRequeridos();
  }

  hablitarModalDocAnuencia() {
    this.modalOpen = true;
  }

  hablitarModalSubCat() {
    this.modalOpen = false;
  }

  abrilModal(): void {
    if (this.modalOpen === true) {
      this.abrirModalDocRequerido();
    } else if (this.modalOpen === false) {
      this.nuevoSubDocRequerido();
    }
  }

  edicionDocReqAnuencia(docRequerido: AnuenciaDocumentoRequeridoDto): void {
    this.documentoRequeridoSend = docRequerido;

    this.modalDocumentoRequeridoService.abrirModal();
  }

  edicionSubDocRequerido(docRequerido: SubCategoriaDocumentoRequerido): void {
    this.subDocumentoRequeridoSend = docRequerido;

    this.modalSubDocReqService.abrirModal();
  }

  nuevoSubDocRequerido(): void {
    this.subDocumentoRequeridoSend = null;

    this.modalSubDocReqService.abrirModal();
  }

  obtenerDocumentosRequeridos(): void {
    this.documentoRequeridoService.list().subscribe(
        (data) => {
          if (data) {
            this.listaDocumentoRequerido = data;

            this.listaDocumentoRequerido.sort((a, b) => {
              if (a.id < b.id) {
                return 1;
              } else if (a.id > b.id) {
                return -1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaDocumentoRequeridoSource = new MatTableDataSource<AnuenciaDocumentoRequeridoDto>(this.listaDocumentoRequerido);
            this.listaDocumentoRequeridoSource.sort = this.sortDocAnuencia.toArray()[0];
            this.listaDocumentoRequeridoSource.paginator = this.paginatorDocAnuencia.toArray()[0];
          }

        }, error => {
          alert(error);
        });
  }

  abrirModalDocRequerido() {
    this.documentoRequeridoSend = null;
    this.modalDocumentoRequeridoService.abrirModal();
  }

  recibirDocRequerido(docRequerido: AnuenciaDocumentoRequeridoDto) {
    let asigned = false;

    this.listaDocumentoRequerido.forEach(item => {
      if (item.id === docRequerido.id) {
        Object.assign(item, docRequerido);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaDocumentoRequerido.push(docRequerido);
    }

    this.listaDocumentoRequerido.sort((a, b) => {
      if (a.id < b.id) {
        return 1;
      } else if (a.id > b.id) {
        return -1;
      } else {
        return 0;
      }
    });

    this.listaDocumentoRequeridoSource = new MatTableDataSource<AnuenciaDocumentoRequeridoDto>(this.listaDocumentoRequerido);
    this.listaDocumentoRequeridoSource.sort = this.sortDocAnuencia.toArray()[0];
    this.listaDocumentoRequeridoSource.paginator = this.paginatorDocAnuencia.toArray()[0];
  }

  recibirSubDocRequerido(docRequerido: SubCategoriaDocumentoRequerido) {
    let asigned = false;

    this.listaSubCategoriaDocumento.forEach(item => {
      if (item.id === docRequerido.id) {
        Object.assign(item, docRequerido);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaSubCategoriaDocumento.push(docRequerido);
    }

    this.listaSubCategoriaDocumento.sort((a, b) => {
      if (a.id < b.id) {
        return 1;
      } else if (a.id > b.id) {
        return -1;
      } else {
        return 0;
      }
    });
    // @ts-ignore
    this.listaSubCategoriaDocumentoSource = new MatTableDataSource<SubCategoriaDocumentoRequerido>(this.listaSubCategoriaDocumento);
    this.listaSubCategoriaDocumentoSource.sort = this.sortDoc.toArray()[1];
    this.listaSubCategoriaDocumentoSource.paginator = this.paginatorDoc.toArray()[1];
  }

  filtroActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filter($event: KeyboardEvent) {
    this.listaDocumentoRequeridoSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaDocumentoRequeridoSource.filter = '';
    this.valor = '';
  }

  filterSub($event: KeyboardEvent) {
    this.listaSubCategoriaDocumentoSource.filter = this.valorSubCat.trim().toLowerCase();
  }

  limpiarFilterSub() {
    this.listaSubCategoriaDocumentoSource.filter = '';
    this.valorSubCat = '';
  }

  obtenerSubcategoriaDocumentosRequeridos(): void {

    this.subCategoriaDocReqService.list().subscribe(
        (data) => {
          if (data) {
            this.listaSubCategoriaDocumento = data;

            this.listaSubCategoriaDocumento.sort((a, b) => {
              if (a.id < b.id) {
                return 1;
              } else if (a.id > b.id) {
                return -1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaSubCategoriaDocumentoSource = new MatTableDataSource<SubCategoriaDocumentoRequerido>(this.listaSubCategoriaDocumento);
            this.listaSubCategoriaDocumentoSource.sort = this.sortDoc.toArray()[1];
            this.listaSubCategoriaDocumentoSource.paginator = this.paginatorDoc.toArray()[1];
          }

        }, error => {
          alert(error);
        });
  }
  cambiarEstadoSubCatDocAnuencia(changeSubCategoria: AnuenciaDocumentoRequeridoDto) {
    let mensaje = '';

    if (changeSubCategoria.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    // @ts-ignore
    Swal.fire({
      text: '¿Desea '  + mensaje + ' la configuración de documento requerido?',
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
        let estado = false;

        if (changeSubCategoria.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        let subCategoria = new AnuenciaDocumentoRequeridoDto();
        subCategoria = changeSubCategoria;
        subCategoria.activo = estado;

        this.documentoRequeridoService.actualizar(subCategoria).subscribe((data) => {
          if (data) {
            const mesajeEstado = data.activo ? 'activado' :  'desactivado';

            this.recibirDocRequerido(data);

            Swal.fire({
              type: 'success',
              text: 'El registro se ha ' + mesajeEstado,
              position: 'top',
            });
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
    });
  }

  cambiarEstadoSubCatDocRequerido(changeSubCategoria: SubCategoriaDocumentoRequerido) {
    let mensaje = '';

    if (changeSubCategoria.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    // @ts-ignore
    Swal.fire({
      text: '¿Desea '  + mensaje + ' la configuración de documento requerido?',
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
        let estado = false;

        if (changeSubCategoria.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        let subCategoria = new SubCategoriaDocumentoRequerido();
        subCategoria = changeSubCategoria;
        subCategoria.activo = estado;

        this.subCategoriaDocReqService.actualizar(subCategoria).subscribe((data) => {
          if (data) {
            const mesajeEstado = data.activo ? 'activado' :  'desactivado';

            this.recibirSubDocRequerido(data);

            Swal.fire({
              type: 'success',
              text: 'El registro se ha ' + mesajeEstado,
              position: 'top',
            });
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
    });
  }
}
