import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {PlantillaOficio} from '../model/plantilla-oficio';
import {PlantillaDictamenVb} from '../model/plantilla-dictamen-vb';
import {PlantillaOficioService} from '../services/plantilla-oficio.service';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {ModalDictVbService} from '../plantilla-dictamen-visto-bueno/alta-edicion-dict-vb/modal-dict-vb.service';
import {ModalAltaEdicionOficioService} from './alta-edicion-oficio/modal-alta-edicion-oficio.service';
import Swal from "sweetalert2";

@Component({
  selector: 'app-administrador-plantillas',
  templateUrl: './plantilla-oficio-dictamen-vb.component.html',
  styleUrls: ['./plantilla-oficio-dictamen-vb.component.css',
    '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class PlantillaOficioDictamenVbComponent implements OnInit {
  listaPlantillaOficios: PlantillaOficio[] = [];


  listaOficioSource = new MatTableDataSource<PlantillaOficio>([]);
  displayedColumnsOficios: string[] = ['#', 'tipo', 'usuario', 'contenidoPlantilla', 'fechaInicioVigencia','estatus'];
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  expandedElement: PlantillaOficio = new PlantillaOficio();
  @Input() plantillaOficionSend: PlantillaOficio = new PlantillaOficio();

  expandedElementVbDic: PlantillaDictamenVb = new PlantillaDictamenVb();


  constructor(public plantillaOficioService: PlantillaOficioService,
              public modalDictVbService: ModalDictVbService,
              public modalAltaEdicionOficioService: ModalAltaEdicionOficioService) { }

  ngOnInit() {
    this.obtenerPlantillaOficio();
  }

  edicionPlantillaOficio(plantilla: PlantillaOficio): void {
    this.plantillaOficionSend = plantilla;

    this.modalAltaEdicionOficioService.abrirModal();
  }

  obtenerPlantillaOficio(): void {
    this.plantillaOficioService.list().subscribe(
        (data) => {
          if (data) {
            this.listaPlantillaOficios = data;

            this.listaPlantillaOficios.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaOficioSource = new MatTableDataSource<PlantillaOficio>(this.listaPlantillaOficios);
            this.listaOficioSource.sort = this.sort;
            this.listaOficioSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  abrirModalPlantillaOficio() {
    this.plantillaOficionSend = null;
    this.modalAltaEdicionOficioService.abrirModal();
  }


  cambiarEstadoPlantilla(plantilla: PlantillaOficio) {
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

        let plantillaChange = new PlantillaOficio();
        plantillaChange = plantilla;
        plantillaChange.activo = estado;

        this.plantillaOficioService.actualizar(plantillaChange).subscribe((response) => {
          if (response) {
            const mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'La plantilla se ha ' + mesajeEstado,
              position: 'top',
            });

            this.recibirPlantillaOficio(response);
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




  recibirPlantillaOficio(plantilla: PlantillaOficio) {
    let asigned = false;

    this.listaPlantillaOficios.forEach(item => {
      if (item.id === plantilla.id) {
        Object.assign(item, plantilla);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaPlantillaOficios.push(plantilla);
    }

    this.listaOficioSource = new MatTableDataSource<PlantillaOficio>(this.listaPlantillaOficios);
    this.listaOficioSource.sort = this.sort;
    this.listaOficioSource.paginator = this.paginator;
  }
}
