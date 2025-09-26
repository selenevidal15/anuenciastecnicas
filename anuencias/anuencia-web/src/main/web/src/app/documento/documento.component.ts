import { Component, OnInit, ViewChild, Input } from '@angular/core';
import { Documento } from '../model/documento';
import { MatTableDataSource, MatPaginator, MatSort } from '@angular/material';
import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';
import { DocumentoService } from '../services/documento.service';
import { ModalDocumentoService } from './alta-edicion-documento/modal-documento.service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-documento',
  templateUrl: './documento.component.html',
  styleUrls: ['./documento.component.css', '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})
export class DocumentoComponent implements OnInit {

  listaDocumentos: Documento[] = [];
  listaDocumentoSource = new MatTableDataSource<Documento>([]);
  displayedColumnsDocumentos: string[] = [
    '#', 'codigo', 'descripcion', 'tipo', 'activo',
    'requiereProveedor', 'subtipoDocumento'
  ]

  banderaFiltro = false;
  valor: any;

  expandedElement: Documento = new Documento();

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  @Input() documentoSend: Documento = new Documento();
  @Input() index: number = null;

  constructor(public documentoService: DocumentoService,
    public modalDocumentoService: ModalDocumentoService,
    private router: Router) { }

  ngOnInit() {
    Swal.fire({
      text: 'Cargando...',
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();
      }
    });

    this.getDocumentos();
  }

  getDocumentos(): void {
    this.documentoService.list().subscribe((data) => {
      if (data.length > 0) {
        this.listaDocumentos = data;

        this.listaDocumentos.sort((a, b) => {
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

        this.listaDocumentoSource = new MatTableDataSource<Documento>(this.listaDocumentos);
        this.listaDocumentoSource.sort = this.sort;
        this.listaDocumentoSource.paginator = this.paginator;

        Swal.close();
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

  recibirDocumento(documento: Documento): void {
    let asigned: Boolean = false;

    this.listaDocumentos.forEach(item => {
      if (item.id === documento.id) {
        Object.assign(item, documento);
        asigned = true;
      }
    })

    if (!asigned) {
      this.listaDocumentos.push(documento);
    }

    this.listaDocumentoSource = new MatTableDataSource<Documento>(this.listaDocumentos);
    this.listaDocumentoSource.sort = this.sort;
    this.listaDocumentoSource.paginator = this.paginator;
  }

  cambiarEstado(documento: Documento): void {
    let mensaje = '';

    if (documento.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: '¿Desea ' + mensaje + ' el documento?',
      type: 'warning',
      position: 'top',
      showCancelButton: true,
      confirmButtonText: 'Sí',
      cancelButtonText: 'No',
      confirmButtonColor: '#3085d6',
      cancelButtonColor: '#d33',
      allowOutsideClick: false,
      width: 500,
    }).then((result) => {

      if (result.value) {
        let estado = false;

        if (documento.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        this.documentoService.cambiarEstado(documento, estado).subscribe((response) => {
          if (response) {
            let mensajeEstado = response.activo ? 'activado' : 'desactivado';

            Swal.fire({
              title: mensajeEstado.toLocaleUpperCase(),
              type: 'success',
              text: 'El documento ' + response.descripcion + ' se ha ' + mensajeEstado + '.',
              position: 'top',
              onAfterClose: () => {
                this.getDocumentos();
              }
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

  abrirModalDocumento(): void {
    this.documentoSend = null;
    this.modalDocumentoService.abrirModal();
  }

  editarDocumento(documento: Documento, index: number): void {
    this.index = index;
    this.documentoSend = documento;
    this.modalDocumentoService.abrirModal();
  }

  habilitarFiltro() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filterDocumento(filterValue: KeyboardEvent) {
    this.listaDocumentoSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaDocumentoSource.filter = '';
    this.valor = '';
  }

}
