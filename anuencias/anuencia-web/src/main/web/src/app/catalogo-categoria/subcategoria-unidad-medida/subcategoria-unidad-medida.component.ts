import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import Swal from "sweetalert2";
import {DatatableConfigGeneral} from '../../data-table-config/data-tabla-collapse';
import {SubCategoria} from '../../model/sub-categoria';
import { SubCategoriaUnidadMedida } from "src/app/model/subcategoria-unidad-medida";
import { ModalSubCategoriaUnidadService } from "./modal-subcategoria-unidad-medida.service";
import { UnidadMedida } from "src/app/model/unidad_medida";
import { SubCategoriaUnidadService } from "src/app/services/subcategoria-unidad.service";
import {UnidadMedidaService} from '../../services/unidad-medida.service';

@Component({
  selector: 'app-unidad-subcategoria',
  templateUrl: './subcategoria-unidad-medida.component.html',
  styleUrls: ['./subcategoria-unidad-medida.component.css',
    '../../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class SubCategoriaUnidadComponent implements OnInit {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() subCategoriaReceive: SubCategoria = new SubCategoria();

  listaSubCategoriaUnidadSource = new MatTableDataSource<SubCategoriaUnidadMedida>([]);

  displayedColumnsSubCategoriaUnidad: string[] = ['#', 'codigo', 'partida', 'codigoEbs'];
  expandedElement: SubCategoriaUnidadMedida = new SubCategoriaUnidadMedida();

  //@Input() partidaCategoriaReceive: SubCategoriaUnidadMedida = new SubCategoriaUnidadMedida();
  listaUnidad: UnidadMedida[] = [];
  listaSubCategoriaUnidad: SubCategoriaUnidadMedida[] = [];

  submitted: boolean;
  idUnidad: any;
  banderaFiltro: any;
  valor: any;

  constructor(
      public modalUnidadSubcategoriaService: ModalSubCategoriaUnidadService,
      public unidadService: UnidadMedidaService,
      public subcategoriaUnidadService: SubCategoriaUnidadService
  ) {

  }

  ngOnInit() {
    this.getUnidadesSubCategoria();
    this.getUnidades();
  }

  getUnidadesSubCategoria() {

    if (this.subCategoriaReceive != null && this.subCategoriaReceive !== undefined) {
      //console.log(this.subCategoriaReceive);
      this.subcategoriaUnidadService.listBySubCategoria(this.subCategoriaReceive.id).subscribe((data) => {
        if (data) {
          this.listaSubCategoriaUnidad = data;
          //console.log(data);

          this.listaSubCategoriaUnidadSource = new MatTableDataSource<SubCategoriaUnidadMedida>(this.listaSubCategoriaUnidad);
          this.listaSubCategoriaUnidadSource.sort = this.sort;
          this.listaSubCategoriaUnidadSource.paginator = this.paginator;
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

  getUnidades() {
    this.unidadService.list().subscribe((data) => {
      if (data) {
        this.listaUnidad = data;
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

  eliminarUnidadSubcategoria(subCategoriaUnidadMedida: SubCategoriaUnidadMedida): void{

    Swal.fire({
      text: '¿Desea eliminar la unidad?',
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
        this.subcategoriaUnidadService.eliminarUnidadSubcategoria(subCategoriaUnidadMedida).subscribe(
          (data) => {
            Swal.fire({
              type: 'success',
              text: 'La unidad se elimino correctamente.',
              position: 'top',
            });
            this.getUnidadesSubCategoria();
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

  cambiarEstadoSubcategoriaUnidad(subCategoriaUnidadMedida: SubCategoriaUnidadMedida) {
    let mensaje = '';
    if (subCategoriaUnidadMedida.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }


    Swal.fire({
      text: '¿Desea '  + mensaje + ' la unidad?',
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

        if (subCategoriaUnidadMedida.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        let unidadChange = new SubCategoriaUnidadMedida();
        unidadChange = subCategoriaUnidadMedida;
        unidadChange.activo = estado;

        this.subcategoriaUnidadService.actualizar(unidadChange).subscribe((response) => {
          if (response) {
            const mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'La unidad se ha ' + mesajeEstado,
              position: 'top',
            });

            this.getUnidadesSubCategoria();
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


  guardar(): void {
    if (this.idUnidad == null) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario seleccionar una unidad.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return;
    }

    const subCategoria = new SubCategoria();
    subCategoria.id = this.subCategoriaReceive.id;
    const unidad = new UnidadMedida();
    unidad.id = this.idUnidad;
    const subCategoriaUnidad = new SubCategoriaUnidadMedida();
    subCategoriaUnidad.subCategoriaDto = subCategoria;
    subCategoriaUnidad.unidadMedidaDto = unidad;
    this.subcategoriaUnidadService.guardar(subCategoriaUnidad).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'Se guardo correctamente el registro.',
          position: 'top',
        });

        this.idUnidad = null;
        this.getUnidadesSubCategoria();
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
