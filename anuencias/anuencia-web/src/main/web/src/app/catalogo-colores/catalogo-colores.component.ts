import { Component, Input, OnInit, ViewChild } from '@angular/core';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {CatalogoColores} from '../model/catalogo-colores';
import Swal from "sweetalert2";
import {CatalogoColoresService} from '../services/catalogo-colores.service';
import {ModalAltaEdicionColoresService} from '../alta-edicion-colores/modal-alta-edicion-colores.service';


@Component({
  selector: 'app-catalogo-colores',
  templateUrl: './catalogo-colores.component.html',
  styleUrls: ['./catalogo-colores.component.css',
  '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CatalogoColoresComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() catColoresSend: CatalogoColores = new CatalogoColores();

  listacatColores: CatalogoColores[] = [];
  expandedElement: CatalogoColores = new CatalogoColores();
  listaCatColoresSource = new MatTableDataSource<CatalogoColores>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsCatColores: string[] = ['#', 'codigo', 'nombre', 'orden', 'color', 'estatus'];

  constructor(public catalogoColoresService: CatalogoColoresService,
              public modalAltaEdicionColores: ModalAltaEdicionColoresService) { }

  ngOnInit() {
    this.obtenerCatColores();
  }

  obtenerCatColores(): void {
    this.catalogoColoresService.listAll().subscribe(
        (data) => {
          if (data) {
            this.listacatColores = data;

            this.listacatColores.sort((a, b) => {
              if (a.orden < b.orden) {
                return -1;
              } else if (a.orden > b.orden) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaCatColoresSource = new MatTableDataSource<Proyecto>(this.listacatColores);
            this.listaCatColoresSource.sort = this.sort;
            this.listaCatColoresSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  edicionCatColores(catColores: CatalogoColores): void {
    this.catColoresSend = catColores;

    this.modalAltaEdicionColores.abrirModal();
  }

  abrirModalCatColores() {
    this.catColoresSend = null;
    this.modalAltaEdicionColores.abrirModal();
  }


      recibirCatColores(catColoresSend: CatalogoColores) {
        let asigned = false;

        this.listacatColores.forEach(item => {
          if (item.id === catColoresSend.id) {
            Object.assign(item, catColoresSend);
            asigned = true;
          }
        });

        if (!asigned) {
          this.listacatColores.push(catColoresSend);
        }

        this.listacatColores.sort((a, b) => {
          if (a.orden < b.orden) {
            return -1;
          } else if (a.orden > b.orden) {
            return 1;
          } else {
            return 0;
          }
        });

        this.listaCatColoresSource = new MatTableDataSource<CatalogoColores>(this.listacatColores);
        this.listaCatColoresSource.sort = this.sort;
        this.listaCatColoresSource.paginator = this.paginator;
      }

      filtroActivar() {
        if (this.banderaFiltro != null && this.banderaFiltro === true) {
          this.banderaFiltro = false;
        } else {
          this.banderaFiltro = true;
        }
      }

      filter($event: KeyboardEvent) {
        this.listaCatColoresSource.filter = this.valor.trim().toLowerCase();
      }

      limpiarFilter() {
        this.listaCatColoresSource.filter = '';
        this.valor = '';
      }

      cambiarEstadoCatColores(catColores: CatalogoColores) {
        let mensaje = '';

        if (catColores.activo === true) {
          mensaje = 'desactivar';
        } else {
          mensaje = 'activar';
        }

        // @ts-ignore
        Swal.fire({
          text: '¿Desea '  + mensaje + ' el color ?',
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

            if (catColores.activo === true) {
              estado = false;
            } else {
              estado = true;
            }

            let catColoresChange = new CatalogoColores();
            catColoresChange = catColores;
            catColoresChange.activo = estado;

            this.catalogoColoresService.actualizar(catColoresChange).subscribe((response) => {
              if (response) {
                const mesajeEstado = response.activo ? 'activado' :  'desactivado';

                Swal.fire({
                  type: 'success',
                  text: 'El color se ha ' + mesajeEstado,
                  position: 'top',
                });

                this.recibirCatColores(response);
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
