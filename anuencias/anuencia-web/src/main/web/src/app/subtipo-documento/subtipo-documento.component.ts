import { Component, OnInit, ViewChild, Input } from '@angular/core';
import { MatTableDataSource, MatPaginator, MatSort } from '@angular/material';
import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';
import { SubtipoDocumento } from '../model/subtipo-documento';
import { SubtipoDocumentoService } from '../services/subtipo-documento.service';
import { ModalSubtipoDocumentoService } from './alta-edicion-subtipo-documento/modal-subtipo-documento.service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import {Config} from '../config/config';

@Component({
  selector: 'app-subtipo-documento',
  templateUrl: './subtipo-documento.component.html',
  styleUrls: ['./subtipo-documento.component.css', '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})
export class SubtipoDocumentoComponent implements OnInit {

  listaSubtiposDocumento: SubtipoDocumento[] = [];
  listaSubtiposDocumentoSource = new MatTableDataSource<SubtipoDocumento>([]);
  displayedColumnsSubtiposDocumento: string[] = ['#', 'descripcion', 'orden',
    'tipoDocumento', 'estatus', 'color', 'imagen'
  ];

  banderaFiltro = false;
  valor: any;
  rutaImagen: Config = Config.API_ENDPOINT;
  banderaEdicion: boolean = false;

  expandedElement: SubtipoDocumento = new SubtipoDocumento();

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  @Input() subtipoDocumentoSend: SubtipoDocumento = new SubtipoDocumento();
  @Input() index: number = null;

  constructor(public subtipoDocumentoService: SubtipoDocumentoService,
    public modalSubtipoDocumentoService: ModalSubtipoDocumentoService,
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

    this.getSubtiposDocumento();
  }

  getSubtiposDocumento(): void {
    this.subtipoDocumentoService.listAll().subscribe((data) => {
      if (data.length > 0) {
        this.listaSubtiposDocumento = data;

        this.listaSubtiposDocumento.sort((a, b) => {
          if (a.orden > b.orden) {
            return 1;
          }
          else if (a.orden < b.orden) {
            return -1;
          }
          else {
            return 0;
          }
        });

        this.listaSubtiposDocumentoSource = new MatTableDataSource<SubtipoDocumento>(this.listaSubtiposDocumento);
        this.listaSubtiposDocumentoSource.sort = this.sort;
        this.listaSubtiposDocumentoSource.paginator = this.paginator;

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

  recibirSubtipoDocumento(subtipoDocumento: SubtipoDocumento): void {
    this.banderaEdicion = true;
    let asigned: Boolean = false;

    this.listaSubtiposDocumento.forEach(item => {
      if (item.id === subtipoDocumento.id) {
        Object.assign(item, subtipoDocumento);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaSubtiposDocumento.push(subtipoDocumento);
    }

    this.listaSubtiposDocumento.sort((a, b) => {
      if (a.orden > b.orden) {
        return 1;
      }
      else if (a.orden < b.orden) {
        return -1;
      }
      else {
        return 0;
      }
    });

    this.listaSubtiposDocumentoSource = new MatTableDataSource<SubtipoDocumento>(this.listaSubtiposDocumento);
    this.listaSubtiposDocumentoSource.sort = this.sort;
    this.listaSubtiposDocumentoSource.paginator = this.paginator;
  }

  abrirModal(): void {
    this.subtipoDocumentoSend = null;
    this.banderaEdicion = false;
    this.modalSubtipoDocumentoService.abrirModal();
  }

  editarSubtipoDocumento(subtipoDocumento: SubtipoDocumento, index: number): void {
    this.index = index;
    this.subtipoDocumentoSend = subtipoDocumento;
    this.banderaEdicion = false;
    this.modalSubtipoDocumentoService.abrirModal();
  }

  habilitarFiltro() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filterSubtipoDocumento(filterValue: KeyboardEvent) {
    this.listaSubtiposDocumentoSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaSubtiposDocumentoSource.filter = '';
    this.valor = '';
  }

  cambiarEstadoSubDocumento(subtipoDocumento: SubtipoDocumento) {
    let mensaje = '';

    if (subtipoDocumento.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    // @ts-ignore
    Swal.fire({
      text: '¿Desea '  + mensaje + ' el subtipo docuemtno?',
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

        if (subtipoDocumento.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        let subtipoDocumentoChange = new SubtipoDocumento();
        subtipoDocumentoChange = subtipoDocumento;
        subtipoDocumentoChange.activo = estado;

        this.subtipoDocumentoService.actualizar(subtipoDocumentoChange).subscribe((response) => {
          if (response) {
            const mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'El subtipo docuemnto se ha ' + mesajeEstado,
              position: 'top',
            });

            this.recibirSubtipoDocumento(response);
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
