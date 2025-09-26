import { Component, Input, OnInit, ViewChild } from '@angular/core';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {UnidadMedida} from '../model/unidad_medida';
import Swal from "sweetalert2";
import {UnidadMedidaService} from '../services/unidad-medida.service';
import {ModalAltaEdicionUnidadMedidaService} from './alta-edicion-catalogo-unidad-medida/modal-alta-edicion-unidad-medida.service';

@Component({
  selector: 'app-catalogo-unidad-medida',
  templateUrl: './catalogo-unidad-medida.component.html',
  styleUrls: ['./catalogo-unidad-medida.component.css',
    '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CatalogoUnidadMedidaComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() unidadMedidaSend: UnidadMedida = new UnidadMedida();

  listaUnidadMedida: UnidadMedida[] = [];
  expandedElement: UnidadMedida = new UnidadMedida();
  listaUnidadMedidaSource = new MatTableDataSource<UnidadMedida>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsUnidadMedida: string[] = ['#', 'codigo', 'descripcion', 'codigoEbs', 'estatus'];

  constructor(public unidadMedidaService: UnidadMedidaService,
              public modalAltaEdicionUnidadMedida: ModalAltaEdicionUnidadMedidaService) { }

  ngOnInit() {
    this.obtenerUnidadesMedidas();
  }

  obtenerUnidadesMedidas(): void {
    this.unidadMedidaService.listAll().subscribe(
        (data) => {
          if (data) {
            this.listaUnidadMedida = data;

            this.listaUnidadMedida.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaUnidadMedidaSource = new MatTableDataSource<Proyecto>(this.listaUnidadMedida);
            this.listaUnidadMedidaSource.sort = this.sort;
            this.listaUnidadMedidaSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  edicionUnidadMedida(unidadMedida: UnidadMedida): void {
    this.unidadMedidaSend = unidadMedida;

    this.modalAltaEdicionUnidadMedida.abrirModal();
  }

  abrirModalUnidadMedida() {
    this.unidadMedidaSend = null;
    this.modalAltaEdicionUnidadMedida.abrirModal();
  }


    recibirUnidadMedida(unidadMedidaSend: UnidadMedida) {
      let asigned = false;

      this.listaUnidadMedida.forEach(item => {
        if (item.id === unidadMedidaSend.id) {
          Object.assign(item, unidadMedidaSend);
          asigned = true;
        }
      });

      if (!asigned) {
        this.listaUnidadMedida.push(unidadMedidaSend);
      }

      this.listaUnidadMedidaSource = new MatTableDataSource<UnidadMedida>(this.listaUnidadMedida);
      this.listaUnidadMedidaSource.sort = this.sort;
      this.listaUnidadMedidaSource.paginator = this.paginator;
    }

  filtroActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filter($event: KeyboardEvent) {
    this.listaUnidadMedidaSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaUnidadMedidaSource.filter = '';
    this.valor = '';
  }


    cambiarEstadoUnidadMedida(unidadMedida: UnidadMedida) {
      let mensaje = '';

      if (unidadMedida.activo === true) {
        mensaje = 'desactivar';
      } else {
        mensaje = 'activar';
      }

      // @ts-ignore
      Swal.fire({
        text: '¿Desea '  + mensaje + ' la unidad de medida?',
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

          if (unidadMedida.activo === true) {
            estado = false;
          } else {
            estado = true;
          }

          let unidadMedidaChange = new UnidadMedida();
          unidadMedidaChange = unidadMedida;
          unidadMedidaChange.activo = estado;

          this.unidadMedidaService.actualizar(unidadMedidaChange).subscribe((response) => {
            if (response) {
              const mesajeEstado = response.activo ? 'activado' :  'desactivado';

              Swal.fire({
                type: 'success',
                text: 'La unidad de medida se ha ' + mesajeEstado,
                position: 'top',
              });

              this.recibirUnidadMedida(response);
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
