import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {ModalProveedorService} from './modal-proveedor.service';
import {ProveedorService} from '../services/proveedor.service';
import {Proveedor} from '../model/proveedor';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';

@Component({
  selector: 'app-catalogo-proveedores',
  templateUrl: './catalogo-proveedores.component.html',
  styleUrls: ['./catalogo-proveedores.component.css',
  '../data-table-config/css/data-table-animation.css'],
animations: [DatatableConfigGeneral],
})
export class CatalogoProveedorComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() proveedorSend: Proveedor = new Proveedor();

  listaProveedor: Proveedor[] = [];
  expandedElement: Proveedor = new Proveedor();
  listaProveedorSource = new MatTableDataSource<Proveedor>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsProveedor: string[] = ['#', 'rfc', 'nombre'];

  constructor(
      public proveedorService: ProveedorService,
      public modalProveedorService: ModalProveedorService
  ) {
  }

  ngOnInit() {
    this.obtenerProveedores();
  }

  edicionProveedor(proveedor: Proveedor): void {
    this.proveedorSend = proveedor;
    this.modalProveedorService.abrirModal();    
  }


  obtenerProveedores(): void {
    this.proveedorService.list().subscribe(
        (data) => {
          if (data) {
            this.listaProveedor = data;

            this.listaProveedor.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaProveedorSource = new MatTableDataSource<Proveedor>(this.listaProveedor);
            this.listaProveedorSource.sort = this.sort;
            this.listaProveedorSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  abrirModalProveedor() {
    this.proveedorSend = null;
    this.modalProveedorService.abrirModal();
  }

  recibirProveedor(proveedor: Proveedor) {
    let asigned = false;

    this.listaProveedor.forEach(item => {
      if (item.id === proveedor.id) {
        Object.assign(item, proveedor);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaProveedor.push(proveedor);
    }

    this.listaProveedorSource = new MatTableDataSource<Proveedor>(this.listaProveedor);
    this.listaProveedorSource.sort = this.sort;
    this.listaProveedorSource.paginator = this.paginator;
  }

    filtroProveedorActivar() {
      if (this.banderaFiltro != null && this.banderaFiltro === true) {
        this.banderaFiltro = false;
      } else {
        this.banderaFiltro = true;
      }
    }

  filterProveedor($event: KeyboardEvent) {
    this.listaProveedorSource.filter = this.valor.trim().toLowerCase();
  }

    limpiarFilter() {
        this.listaProveedorSource.filter = '';
        this.valor = '';
    }
}
