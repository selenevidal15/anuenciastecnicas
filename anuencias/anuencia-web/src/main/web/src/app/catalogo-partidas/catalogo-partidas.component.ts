import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {ModalPartidaService} from './modal-partida.service';
import {CatalogoPartidaService} from '../services/catalogo-partida.service';
import {Partida} from '../model/partida';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';

@Component({
  selector: 'app-catalogo-partidas',
  templateUrl: './catalogo-partidas.component.html',
  styleUrls: ['./catalogo-partidas.component.css',
  '../data-table-config/css/data-table-animation.css'],
animations: [DatatableConfigGeneral],
})
export class CatalogoPartidasComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() partidaSend: Partida = new Partida();

  listaPartida: Partida[] = [];
  expandedElement: Partida = new Partida();
  listaPartidaSource = new MatTableDataSource<Partida>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsPartida: string[] = ['#', 'codigo', 'nombre', 'ejercicio'];

  constructor(
      public partidaService: CatalogoPartidaService,
      public modalPartidaService: ModalPartidaService
  ) {
  }

  ngOnInit() {
    this.obtenerPartidas();
  }

  edicionPartida(partida: Partida): void {
    this.partidaSend = partida;
    this.modalPartidaService.abrirModal();
  }

  obtenerPartidas(): void {
    this.partidaService.listPartida().subscribe(
        (data) => {
          if (data) {
            this.listaPartida = data;

            this.listaPartida.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaPartidaSource = new MatTableDataSource<Partida>(this.listaPartida);
            this.listaPartidaSource.sort = this.sort;
            this.listaPartidaSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  abrirModalPartida() {
    this.partidaSend = null;
    this.modalPartidaService.abrirModal();
  }

  recibirPartida(partida: Partida) {
    let asigned = false;

    this.listaPartida.forEach(item => {
      if (item.id === partida.id) {
        Object.assign(item, partida);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaPartida.push(partida);
    }

    this.listaPartidaSource = new MatTableDataSource<Partida>(this.listaPartida);
    this.listaPartidaSource.sort = this.sort;
    this.listaPartidaSource.paginator = this.paginator;
  }


  filtroPartidaActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filterPartida($event: KeyboardEvent) {
    this.listaPartidaSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaPartidaSource.filter = '';
    this.valor = '';
  }


}
