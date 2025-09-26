import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {ModalProyectoService} from './modal-proyecto.service';
import {CatProyectoService} from '../services/cat-proyecto.service';
import {Proyecto} from '../model/proyecto';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {ModalProyectoPartidaService} from './proyecto-partida/modal-proyecto-partida.service';

@Component({
  selector: 'app-catalogo-proyectos',
  templateUrl: './catalogo-proyectos.component.html',
  styleUrls: ['./catalogo-proyectos.component.css',
  '../data-table-config/css/data-table-animation.css'],
animations: [DatatableConfigGeneral],
})
export class CatalogoProyectosComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() proyectoSend: Proyecto = new Proyecto();

  listaProyecto: Proyecto[] = [];
  expandedElement: Proyecto = new Proyecto();
  listaProyectoSource = new MatTableDataSource<Proyecto>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsProyecto: string[] = ['#', 'codigo', 'nombre', 'unidadAdministrativa', 'entidad', 'programa'];

  constructor(
      public proyectoService: CatProyectoService,
      public modalProyectoService: ModalProyectoService,
      public modalProyectoPartidaService: ModalProyectoPartidaService
  ) {
  }

  ngOnInit() {
    this.obtenerProyectos();
  }

  edicionProyecto(proyecto: Proyecto): void {
    this.proyectoSend = proyecto;

    this.modalProyectoService.abrirModal();
  }

  asociarProyectoPartida(proyecto: Proyecto): void {
    this.proyectoSend = proyecto;

    this.modalProyectoPartidaService.abrirModal();
  }

  obtenerProyectos(): void {
    this.proyectoService.list().subscribe(
        (data) => {
          if (data) {
            this.listaProyecto = data;

            this.listaProyecto.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaProyectoSource = new MatTableDataSource<Proyecto>(this.listaProyecto);
            this.listaProyectoSource.sort = this.sort;
            this.listaProyectoSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  abrirModalProyecto() {
    this.proyectoSend = null;
    this.modalProyectoService.abrirModal();
  }

  recibirProyecto(proyecto: Proyecto) {
    let asigned = false;

    this.listaProyecto.forEach(item => {
      if (item.id === proyecto.id) {
        Object.assign(item, proyecto);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaProyecto.push(proyecto);
    }

    this.listaProyectoSource = new MatTableDataSource<Proyecto>(this.listaProyecto);
    this.listaProyectoSource.sort = this.sort;
    this.listaProyectoSource.paginator = this.paginator;
  }

    filtroProyectoActivar() {
      if (this.banderaFiltro != null && this.banderaFiltro === true) {
        this.banderaFiltro = false;
      } else {
        this.banderaFiltro = true;
      }
    }

  filterProyecto($event: KeyboardEvent) {
    this.listaProyectoSource.filter = this.valor.trim().toLowerCase();
  }

    limpiarFilter() {
        this.listaProyectoSource.filter = '';
        this.valor = '';
    }
}
