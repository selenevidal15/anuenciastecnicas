import { Component, Input, OnInit, ViewChild } from '@angular/core';
import { MatPaginator, MatSort, MatTableDataSource } from '@angular/material';
import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';
import { Notificaciones } from '../model/notificaciones';
import { AdminNotificacionesService } from "../services/notificaciones.service";
import { ModalAdminNotificacionService } from "./modal-admin-notificacion.service";
import Swal from "sweetalert2";

@Component({
  selector: 'app-admin-notificaciones',
  templateUrl: './admin-notificacion.component.html',
  styleUrls: ['./admin-notificacion.component.css',
  '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})

export class NotificacionesComponent implements OnInit{

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() notificacionSend: Notificaciones = new Notificaciones();

  listaNotificacion: Notificaciones[] = [];
  expandedElement: Notificaciones = new Notificaciones();
  listaNotificacionSource = new MatTableDataSource<Notificaciones>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsNotificacion: string[] = ['#', 'notificacionAbrev', 'fechaInicio', 'fechaFin', 'activo'];

  constructor(
      public notificacionesService: AdminNotificacionesService,
      public modalAdminNotificacionService: ModalAdminNotificacionService
  ) {
  }

  ngOnInit() {
    this.obtenerNotificaciones();
  }

  obtenerNotificaciones(): void {
    this.notificacionesService.list().subscribe(
        (data) => {
          if (data) {
            this.listaNotificacion = data;
            this.listaNotificacion.sort((a, b) => {
              if (a.fechaInicio > b.fechaInicio) {
                return -1;
              } else if (a.fechaInicio < b.fechaInicio) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaNotificacionSource = new MatTableDataSource<Notificaciones>(this.listaNotificacion);
            this.listaNotificacionSource.sort = this.sort;
            this.listaNotificacionSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  edicionNotificacion(notificacion: Notificaciones): void {
    this.notificacionSend = notificacion;
    this.modalAdminNotificacionService.abrirModal();
  }

  asociarNotificacionEntidad(notificacion: Notificaciones): void {
    this.notificacionSend = notificacion;
    /*this.modalProyectoPartidaService.abrirModal();*/
  }

  filtroNotificacionActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  abrirModalNotificacion() {
    this.notificacionSend = null;
    this.modalAdminNotificacionService.abrirModal();
  }

  recibirNotificacion(notificacion: Notificaciones) {
    let asigned = false;

    this.listaNotificacion.forEach(item => {
      if (item.id === notificacion.id) {
        Object.assign(item, notificacion);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaNotificacion.push(notificacion);
    }

    this.listaNotificacionSource = new MatTableDataSource<Notificaciones>(this.listaNotificacion);
    this.listaNotificacionSource.sort = this.sort;
    this.listaNotificacionSource.paginator = this.paginator;
  }

  cambiarEstado(notificacion: Notificaciones) {
    let mensaje = '';

    if (notificacion.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    // @ts-ignore
    Swal.fire({
      text: '¿Desea '  + mensaje + ' la notificación?',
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

        if (notificacion.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        let notificacionChange = new Notificaciones();
        notificacionChange = notificacion;
        notificacionChange.activo = estado;

        this.notificacionesService.actualizar(notificacionChange).subscribe((response) => {
          if (response) {
            const mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'La unidad de medida se ha ' + mesajeEstado,
              position: 'top',
            });

            this.recibirNotificacion(response);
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

  filterNotificacion($event: KeyboardEvent) {
    this.listaNotificacionSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaNotificacionSource.filter = '';
    this.valor = '';
  }

}
