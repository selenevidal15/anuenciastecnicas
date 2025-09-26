import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {CatalogoEntidadesDto} from '../model/catalogo-entidades-dto';
import {CatalogoEntidadService} from '../services/catalogo-entidad.service';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';
import { ModalCatEntidadesService } from './alta-edicion-cat-entidades/modal-cat-entidades.service';
import {Config} from '../config/config';

@Component({
  selector: 'app-catalogo-entidad',
  templateUrl: './catalogo-entidad.component.html',
  styleUrls: ['./catalogo-entidad.component.css', '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CatalogoEntidadComponent implements OnInit {

  listaEntidades: CatalogoEntidadesDto[] = [];
  listaEntidadesSource = new MatTableDataSource<CatalogoEntidadesDto>([]);
  displayedColumnsEntidades: string[] = [
    '#', 'codigo', 'formatoSalida', 'rfc', 'tipoEntidad', 'activo', 'imagen'
  ];

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  expandedElement: CatalogoEntidadesDto = new CatalogoEntidadesDto();

  @Input() entidadSend: CatalogoEntidadesDto = new CatalogoEntidadesDto();
  @Input() index: number = null;
  banderaFiltro = false;
  valor: any;
  rutaImagen: Config = Config.API_ENDPOINT;
  banderaEdicion: boolean = false;

  constructor(public catalogoEntidadService: CatalogoEntidadService,
              public modalCatalogoEntidades: ModalCatEntidadesService,
              public router: Router) { }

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
    this.getEntidades();
  }

  getEntidades(): void {
    this.catalogoEntidadService.listAll().subscribe((data) => {
      if(data) {
        this.listaEntidades = data;

        this.listaEntidades.sort((a,b) => {
          if(a.formatoSalida > b.formatoSalida) {
            return 1;
          }
          if(a.formatoSalida < b.formatoSalida) {
            return -1;
          }
          else {
            return 0;
          }
        });

        this.listaEntidadesSource = new MatTableDataSource<CatalogoEntidadesDto>(this.listaEntidades);
        this.listaEntidadesSource.sort = this.sort;
        this.listaEntidadesSource.paginator = this.paginator;

        Swal.close();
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

  recibirEntidad(entidad: CatalogoEntidadesDto): void{
    this.banderaEdicion = true;
    let asigned = false;

    this.listaEntidades.forEach(item => {
      if (item.id === entidad.id) {
        Object.assign(item, entidad);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaEntidades.push(entidad);
    }

    this.listaEntidadesSource = new MatTableDataSource<CatalogoEntidadesDto>(this.listaEntidades);
    this.listaEntidadesSource.sort = this.sort;
    this.listaEntidadesSource.paginator = this.paginator;
  }

  cambiarEstadoEntidad(entidad: CatalogoEntidadesDto): void {
    let mensaje = '';

    if (entidad.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: '¿Desea '  + mensaje + ' la Entidad?',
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

        if (entidad.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        this.catalogoEntidadService.cambiarEstado(entidad, estado).subscribe((response) => {
          if (response) {
            let mensajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'La entidad ' + response.formatoSalida + ' se ha ' + mensajeEstado + '.',
              position: 'top',
              onAfterClose: () => {
                this.getEntidades();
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

  abrirModalEntidad(): void {
    this.entidadSend = null;
    this.banderaEdicion = false;
    this.modalCatalogoEntidades.abrirModal();
  }

  editarEntidad(entidad: CatalogoEntidadesDto, index: number): void {
    this.index = index;
    this.entidadSend = entidad;
    this.banderaEdicion = false;
    this.modalCatalogoEntidades.abrirModal();
  }

  habilitarFiltro() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else  {
      this.banderaFiltro = true;
    }
  }

  filterEntidad(filterValue: KeyboardEvent) {
    this.listaEntidadesSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaEntidadesSource.filter = '';
    this.valor = '';
  }
}
