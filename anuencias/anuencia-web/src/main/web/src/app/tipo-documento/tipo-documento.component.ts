import { Component, OnInit, ViewChild, Input } from '@angular/core';
import { TipoDocumentoService } from '../services/tipo-documento.service';
import { TipoDocumento } from '../model/tipo-documento';
import { MatSort, MatPaginator, MatTableDataSource } from '@angular/material';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';
import { ModalTipoDocumentoService } from './alta-edicion-tipo-documento/modal-tipo-documento.service';
import {Config} from '../config/config';

@Component({
  selector: 'app-tipo-documento',
  templateUrl: './tipo-documento.component.html',
  styleUrls: ['./tipo-documento.component.css', '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})
export class TipoDocumentoComponent implements OnInit {

  rutaImagen: Config = Config.API_ENDPOINT;
  banderaEdicion: boolean = false;
  tipoDocumentoList: TipoDocumento[] = [];
  tipoDocumentoListDataSource = new MatTableDataSource<TipoDocumento>([]);
  tipoDocumentoDisplayedColumns: string[] = ['#', 'descripcion', 'orden', 'estatus',  'color', 'imagen'];

  @Input() tipoDocumentoSend: TipoDocumento = new TipoDocumento();
  @Input() index: number = null;

  banderaFiltro: boolean = false;
  valor: any;

  expandedElement: TipoDocumento = new TipoDocumento();

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  constructor(public tipoDocumentoService: TipoDocumentoService,
    public modalTipoDocumentoService: ModalTipoDocumentoService,
    private router: Router) { }

  ngOnInit() {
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

    this.listTipoDocumento();
  }

  listTipoDocumento(): void {
    this.tipoDocumentoService.listAll().subscribe(
      (data) => {
        if (data) {
          this.tipoDocumentoList = data;

          this.tipoDocumentoList.sort((a, b) => {
            if (a.orden < b.orden) {
              return -1;
            } else if (a.orden > b.orden) {
              return 1;
            } else {
              return 0;
            }
          });

          this.tipoDocumentoListDataSource = new MatTableDataSource<TipoDocumento>(this.tipoDocumentoList);
          this.tipoDocumentoListDataSource.sort = this.sort;
          this.tipoDocumentoListDataSource.paginator = this.paginator;

          Swal.close();
        }
      }, error => {
        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: error.message
        });
      }
    );
  }

  recibirTipoDocumento(tipoDocumento: TipoDocumento): void {
    this.banderaEdicion = true;
    let assigned: Boolean = false;

    this.tipoDocumentoList.forEach(item => {
      if (item.id === tipoDocumento.id) {
        Object.assign(item, tipoDocumento);
        assigned = true;
      }
    });

    if (!assigned) {
      this.tipoDocumentoList.push(tipoDocumento);
    }

    this.tipoDocumentoList.sort((a, b) => {
      if (a.orden < b.orden) {
        return -1;
      } else if (a.orden > b.orden) {
        return 1;
      } else {
        return 0;
      }
    });

    this.tipoDocumentoListDataSource = new MatTableDataSource<TipoDocumento>(this.tipoDocumentoList);
    this.tipoDocumentoListDataSource.sort = this.sort;
    this.tipoDocumentoListDataSource.paginator = this.paginator;
  }

  abrirModalTipoDocumento(): void {
    this.tipoDocumentoSend = null;
    this.banderaEdicion = false;
    this.modalTipoDocumentoService.abrirModal();
  }

  editarTipoDocumento(tipoDocumento: TipoDocumento, index: number): void {
    this.index = index;
    this.tipoDocumentoSend = tipoDocumento;
    this.banderaEdicion = false;
    this.modalTipoDocumentoService.abrirModal();
  }

  habilitarFiltro() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filterTipoDocumento(filterValue: KeyboardEvent) {
    this.tipoDocumentoListDataSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.tipoDocumentoListDataSource.filter = '';
    this.valor = '';
  }

  cambiarEstadoTipoDocumento(tipoDocumento: TipoDocumento) {
    let mensaje = '';

    if (tipoDocumento.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    // @ts-ignore
    Swal.fire({
      text: '¿Desea '  + mensaje + ' el tipo de docuemento?',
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

        if (tipoDocumento.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        let tipoDocumentoChange = new TipoDocumento();
        tipoDocumentoChange = tipoDocumento;
        tipoDocumentoChange.activo = estado;

        this.tipoDocumentoService.actualizar(tipoDocumentoChange).subscribe((response) => {
          if (response) {
            const mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'El tipo de documento se ha ' + mesajeEstado,
              position: 'top',
            });

            this.recibirTipoDocumento(response);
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
