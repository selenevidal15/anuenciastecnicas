import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {PlantillaSolicitud} from '../model/plantilla-solicitud';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {PlantillaSolicitudService} from '../services/plantilla-solicitud.service';
import {ModalPlantillaSolicitudService} from './alta-edicion-plantilla-solicitud/modal-plantilla-solicitud.service';
import Swal from "sweetalert2";

@Component({
    selector: 'app-plantilla-solicitud',
    templateUrl: './plantilla-solicitud.component.html',
    styleUrls: ['./plantilla-solicitud.component.css',
        '../data-table-config/css/data-table-animation.css'],
    animations: [DatatableConfigGeneral],
})
export class PlantillaSolicitudComponent implements OnInit {
    @ViewChild(MatPaginator) paginator: MatPaginator;
    @ViewChild(MatSort) sort: MatSort;
    @Input() plantillaSolicitudSend: PlantillaSolicitud = new PlantillaSolicitud();

    listaPlantillaSolicitud: PlantillaSolicitud[] = [];
    expandedElement: PlantillaSolicitud = new PlantillaSolicitud();
    listaPlantillaSolicitudSource = new MatTableDataSource<PlantillaSolicitud>([]);

    displayedColumnsSolicitud: string[] = ['#', 'tipo', 'usuarioDestinario', 'usuarioAtencion', 'cuerpoPlantilla', 'nota', 'fechaInicioVigencia', 'estatus'];

    constructor(
        public plantillaSolicitudService: PlantillaSolicitudService,
        public modalPlantillaSolicitudService: ModalPlantillaSolicitudService
    ) {
    }

    ngOnInit() {
        this.obtenerPlantillaSolicitudes();
    }

    edicionPlantillaSolicitud(plantilla: PlantillaSolicitud): void {
        this.plantillaSolicitudSend = plantilla;

        this.modalPlantillaSolicitudService.abrirModal();
    }

    obtenerPlantillaSolicitudes(): void {
        this.plantillaSolicitudService.list().subscribe(
            (data) => {
                if (data) {
                    this.listaPlantillaSolicitud = data;

                    this.listaPlantillaSolicitud.sort((a, b) => {
                        if (a.id > b.id) {
                            return -1;
                        } else if (a.id < b.id) {
                            return 1;
                        } else {
                            return 0;
                        }
                    });
                    // @ts-ignore
                    this.listaPlantillaSolicitudSource = new MatTableDataSource<PlantillaOficio>(this.listaPlantillaSolicitud);
                    this.listaPlantillaSolicitudSource.sort = this.sort;
                    this.listaPlantillaSolicitudSource.paginator = this.paginator;
                }

            }, error => {
                alert(error);
            });
    }

    abrirModalPlantillaSolicitud() {
        this.plantillaSolicitudSend = null;
        this.modalPlantillaSolicitudService.abrirModal();
    }

    cambiarEstadoPlantilla(plantilla: PlantillaSolicitud) {
      let mensaje = '';

      if (plantilla.activo === true) {
        mensaje = 'desactivar';
      } else {
        mensaje = 'activar';
      }

      // @ts-ignore
      Swal.fire({
        text: '¿Desea '  + mensaje + ' la plantilla?',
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

          if (plantilla.activo === true) {
            estado = false;
          } else {
            estado = true;
          }

          let plantillaChange = new PlantillaSolicitud();
          plantillaChange = plantilla;
          plantillaChange.activo = estado;

          this.plantillaSolicitudService.actualizar(plantillaChange).subscribe((response) => {
            if (response) {
              const mesajeEstado = response.activo ? 'activado' :  'desactivado';

              Swal.fire({
                type: 'success',
                text: 'La plantilla se ha ' + mesajeEstado,
                position: 'top',
              });

              this.recibirPlantillaSolicitud(response);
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

    recibirPlantillaSolicitud(plantilla: PlantillaSolicitud) {
        let asigned = false;

        this.listaPlantillaSolicitud.forEach(item => {
            if (item.id === plantilla.id) {
                Object.assign(item, plantilla);
                asigned = true;
            }
        });

        if (!asigned) {
            this.listaPlantillaSolicitud.push(plantilla);
        }

        this.listaPlantillaSolicitudSource = new MatTableDataSource<PlantillaSolicitud>(this.listaPlantillaSolicitud);
        this.listaPlantillaSolicitudSource.sort = this.sort;
        this.listaPlantillaSolicitudSource.paginator = this.paginator;
    }
}
