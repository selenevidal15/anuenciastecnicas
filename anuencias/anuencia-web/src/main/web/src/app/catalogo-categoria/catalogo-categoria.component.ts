import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {Proyecto} from '../model/proyecto';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {CatalogoCategoriaService} from '../services/catalogo-categoria.service';
import {Categoria} from '../model/categoria';
import {ModalCatalogoCategoriaService} from './alta-edicion-categoria/modal-catalogo-categoria.service';
import {ModalAltaEdicionSubcategoriaService} from './alta-edicion-subcategoria/modal-alta-edicion-subcategoria.service';
import {ModalPartidaCategoriaService} from './partida-categoria/modal-partida-categoria.service';
import {Config} from '../config/config';
import Swal from "sweetalert2";

@Component({
  selector: 'app-catalogo-categoria',
  templateUrl: './catalogo-categoria.component.html',
  styleUrls: ['./catalogo-categoria.component.css',
    '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CatalogoCategoriaComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() categoriaSend: Categoria = new Categoria();

  rutaImagen: Config = Config.API_ENDPOINT;
  banderaEdicion: boolean = false;
  listaCategoria: Categoria[] = [];
  expandedElement: Categoria = new Categoria();
  listaCategoriaSource = new MatTableDataSource<Categoria>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsCategoria: string[] = ['#', 'descripcion', 'orden', 'estatus', 'color', 'imagen'];

  constructor(
      public categoriaService: CatalogoCategoriaService,
      public modalCatalogoCategoria: ModalCatalogoCategoriaService,
      public modalSubcategoria: ModalAltaEdicionSubcategoriaService,
      public modalPartidaCategoria: ModalPartidaCategoriaService
  ) {
  }

  ngOnInit() {
    this.obtenerProyectos();
  }

  edicionCategoria(subCategoria: Categoria): void {
    this.categoriaSend = subCategoria;
    this.banderaEdicion = false;

    this.modalCatalogoCategoria.abrirModal();
  }

  asociarCategoriaSubcategoria(categoria: Categoria): void {
    this.categoriaSend = categoria;

    this.modalSubcategoria.abrirModal();
  }

  // asociarPartidaCategoria(categoria: Categoria): void {
  //   this.categoriaSend = categoria;
  //
  //   this.modalPartidaCategoria.abrirModal();
  // }

  obtenerProyectos(): void {
    this.categoriaService.list().subscribe(
        (data) => {
          if (data) {
            this.listaCategoria = data;

            this.listaCategoria.sort((a, b) => {
              if (a.orden < b.orden) {
                return -1;
              } else if (a.orden > b.orden) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaCategoriaSource = new MatTableDataSource<Proyecto>(this.listaCategoria);
            this.listaCategoriaSource.sort = this.sort;
            this.listaCategoriaSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  abrirModalCategoria() {
    this.categoriaSend = null;
    this.modalCatalogoCategoria.abrirModal();
    this.banderaEdicion = false;
  }

  recibirCateogoria(categoria: Categoria) {
    this.banderaEdicion = true;
    let asigned = false;

    this.listaCategoria.forEach(item => {
      if (item.id === categoria.id) {
        Object.assign(item, categoria);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaCategoria.push(categoria);
    }

    this.listaCategoria.sort((a, b) => {
      if (a.orden < b.orden) {
        return -1;
      } else if (a.orden > b.orden) {
        return 1;
      } else {
        return 0;
      }
    });

    this.listaCategoriaSource = new MatTableDataSource<Categoria>(this.listaCategoria);
    this.listaCategoriaSource.sort = this.sort;
    this.listaCategoriaSource.paginator = this.paginator;
  }

  filtroActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filter($event: KeyboardEvent) {
    this.listaCategoriaSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaCategoriaSource.filter = '';
    this.valor = '';
  }

  cambiarEstadoCategoria(categoria: Categoria) {
    let mensaje = '';

    if (categoria.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    // @ts-ignore
    Swal.fire({
      text: '¿Desea '  + mensaje + ' la categoría?',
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

        if (categoria.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        let categoriaChange = new Categoria();
        categoriaChange = categoria;
        categoriaChange.activo = estado;

        this.categoriaService.actualizar(categoriaChange).subscribe((response) => {
          if (response) {
            const mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'La categoría se ha ' + mesajeEstado,
              position: 'top',
            });

            this.recibirCateogoria(response);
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
