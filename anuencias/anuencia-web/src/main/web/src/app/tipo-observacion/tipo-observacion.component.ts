import { Component, Input, OnInit, ViewChild } from '@angular/core';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {TipoObservacion} from '../model/tipo-observacion';
import Swal from "sweetalert2";
import {TipoObservacionService} from '../services/tipo-observacion.service';
import {ModalAltaEdicionTipoObservacionService} from './alta-edicion-tipo-observacion/modal-alta-edicion-tipo-observacion.service';


@Component({
  selector: 'app-tipo-observacion',
  templateUrl: './tipo-observacion.component.html',
  styleUrls: ['./tipo-observacion.component.css',
  '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class TipoObservacionComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() tipoObservacionSend: TipoObservacion = new TipoObservacion();

  listaTipoobservacion: TipoObservacion[] = [];
  expandedElement: TipoObservacion = new TipoObservacion();
  listaTipoObservacionSource = new MatTableDataSource<TipoObservacion>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsTipoObservacion: string[] = ['#', 'codigo', 'descripcion', 'estatus'];

  constructor(public tipoObservacionService: TipoObservacionService,
              public modalAltaEdicionTipoObservacion: ModalAltaEdicionTipoObservacionService) { }

  ngOnInit() {
    this.obtenerTipoObservacion();
  }

  obtenerTipoObservacion(): void {
    this.tipoObservacionService.listAll().subscribe(
        (data) => {
          if (data) {
            this.listaTipoobservacion = data;

            this.listaTipoobservacion.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaTipoObservacionSource = new MatTableDataSource<Proyecto>(this.listaTipoobservacion);
            this.listaTipoObservacionSource.sort = this.sort;
            this.listaTipoObservacionSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  edicionTipoObservacion(tipoObservacion: TipoObservacion): void {
    this.tipoObservacionSend = tipoObservacion;

    this.modalAltaEdicionTipoObservacion.abrirModal();
  }

  abrirModalTipoObservacion() {
    this.tipoObservacionSend = null;
    this.modalAltaEdicionTipoObservacion.abrirModal();
  }


      recibirTipoObservacion(tipoObservacionSend: TipoObservacion) {
        let asigned = false;

        this.listaTipoobservacion.forEach(item => {
          if (item.id === tipoObservacionSend.id) {
            Object.assign(item, tipoObservacionSend);
            asigned = true;
          }
        });

        if (!asigned) {
          this.listaTipoobservacion.push(tipoObservacionSend);
        }

        this.listaTipoObservacionSource = new MatTableDataSource<TipoObservacion>(this.listaTipoobservacion);
        this.listaTipoObservacionSource.sort = this.sort;
        this.listaTipoObservacionSource.paginator = this.paginator;
      }

      filtroActivar() {
        if (this.banderaFiltro != null && this.banderaFiltro === true) {
          this.banderaFiltro = false;
        } else {
          this.banderaFiltro = true;
        }
      }

      filter($event: KeyboardEvent) {
        this.listaTipoObservacionSource.filter = this.valor.trim().toLowerCase();
      }

      limpiarFilter() {
        this.listaTipoObservacionSource.filter = '';
        this.valor = '';
      }

      cambiarEstadoTipoObservacion(tipoObservacion: TipoObservacion) {
        let mensaje = '';

        if (tipoObservacion.activo === true) {
          mensaje = 'desactivar';
        } else {
          mensaje = 'activar';
        }

        // @ts-ignore
        Swal.fire({
          text: '¿Desea '  + mensaje + ' el tipo de observación ?',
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

            if (tipoObservacion.activo === true) {
              estado = false;
            } else {
              estado = true;
            }

            let tipoObservacionChange = new TipoObservacion();
            tipoObservacionChange = tipoObservacion;
            tipoObservacionChange.activo = estado;

            this.tipoObservacionService.actualizar(tipoObservacionChange).subscribe((response) => {
              if (response) {
                const mesajeEstado = response.activo ? 'activado' :  'desactivado';

                Swal.fire({
                  type: 'success',
                  text: 'El tipo de observación se ha ' + mesajeEstado,
                  position: 'top',
                });

                this.recibirTipoObservacion(response);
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
