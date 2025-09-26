import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {CatalogoCabmi} from '../../model/catalogo-cabmis';
import {DatatableConfigGeneral} from '../../data-table-config/data-tabla-collapse';
import {Articulo} from '../../model/articulo';
import {ModalCabmiArticuloService} from './modal-cabmi-articulo.service';
import {CatalogoArticuloService} from '../../services/catalogo-articulo.service';
import {CabmiArticulo} from '../../model/cabmi-articulo';
import {CabmiArticuloService} from '../../services/cabmi-articulo.service';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import Swal from "sweetalert2";

@Component({
  selector: 'app-cabmi-articulo',
  templateUrl: './cabmi-articulo.component.html',
  styleUrls: ['./cabmi-articulo.component.css',
    '../../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CabmiArticuloComponent implements OnInit {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  listaCabmiArticuloSource = new MatTableDataSource<CabmiArticulo>([]);

  displayedColumnsCabmiArticulo: string[] = ['#', 'articulo'];
  expandedElement: CabmiArticulo = new CabmiArticulo();

  @Input() cabmiReceive: CatalogoCabmi = new CatalogoCabmi();
  listaCabmi: CatalogoCabmi[] = [];
  listaArticulo: Articulo[] = [];
  listaCabmiArticulo: CabmiArticulo[] = [];

  submitted: boolean;
  idArticulo: any;
  banderaFiltro: any;
  valor: any;

  constructor(
      public modalCabmiArticuloService: ModalCabmiArticuloService,
      public articuloService: CatalogoArticuloService,
      public cabmiArticuloService: CabmiArticuloService
  ) {
  }

  ngOnInit() {
    this.getCabmiArticulos();
    this.getArticulos();
  }

  guardar(): void {
    if(this.idArticulo == null) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario seleccionar un articulo.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return;
    }

    const cabmi = new CatalogoCabmi();
    cabmi.id = this.cabmiReceive.id;

    const articulo = new Articulo();
    articulo.id = this.idArticulo;

    const cabmiArticulo = new CabmiArticulo();

    cabmiArticulo.cabmi = cabmi;
    cabmiArticulo.articulo = articulo;

    this.cabmiArticuloService.guardar(cabmiArticulo).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'Se guardo correctamente el registro.',
          position: 'top',
        });

        this.idArticulo = null;

        this.getCabmiArticulos();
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

  //Solo los articulos partida 5000
  getArticulos() {
    this.articuloService.listArticuloByPartida().subscribe((data) => {
      if (data) {
        this.listaArticulo = data;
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


  getCabmiArticulos() {
    if (this.cabmiReceive != null && this.cabmiReceive !== undefined) {
      this.cabmiArticuloService.listPorCabmi(this.cabmiReceive.id).subscribe((data) => {
        if (data) {
          this.listaCabmiArticulo = data;

          // @ts-ignore
          this.listaCabmiArticuloSource = new MatTableDataSource<CabmiArticulo>(this.listaCabmiArticulo);
          this.listaCabmiArticuloSource.sort = this.sort;
          this.listaCabmiArticuloSource.paginator = this.paginator;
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

    cambiarEstado(changeCabmiArticulo: CabmiArticulo) {
      let mensaje = '';

      if (changeCabmiArticulo.activo === true) {
        mensaje = 'desactivar';
      } else {
        mensaje = 'activar';
      }

      // @ts-ignore
      Swal.fire({
        text: '¿Desea '  + mensaje + ' el articulo: ?',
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

          if (changeCabmiArticulo.activo === true) {
            estado = false;
          } else {
            estado = true;
          }

          let cabmiArticulo = new CabmiArticulo();
          cabmiArticulo = changeCabmiArticulo;
          cabmiArticulo.activo = estado;

          this.cabmiArticuloService.actualizar(cabmiArticulo).subscribe((response) => {
            if (response) {
              const mesajeEstado = response.activo ? 'activado' :  'desactivado';

              Swal.fire({
                type: 'success',
                text: 'EL registro se ha' + mesajeEstado,
                position: 'top',
              });

              this.refreshCabmiArticulo(response);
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

    refreshCabmiArticulo(cabmiArticulo: CabmiArticulo): void {
      let asigned = false;

      this.listaCabmiArticulo.forEach(item => {
        if (item.id === cabmiArticulo.id) {
          Object.assign(item, cabmiArticulo);
          asigned = true;
        }
      });

      if (!asigned) {
        this.listaCabmiArticulo.push(cabmiArticulo);
      }

      // @ts-ignore
      this.listaCabmiArticuloSource = new MatTableDataSource<CabmiArticulo>(this.listaCabmiArticulo);
      this.listaCabmiArticuloSource.sort = this.sort;
      this.listaCabmiArticuloSource.paginator = this.paginator;
    }

  filtroCabmiArticuloActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filterCabmiArticulo($event: KeyboardEvent) {
    this.listaCabmiArticuloSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaCabmiArticuloSource.filter = '';
    this.valor = '';
  }
}
