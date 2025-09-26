import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {Proyecto} from '../../model/proyecto';
import {CatProyectoService} from '../../services/cat-proyecto.service';
import {DatatableConfigGeneral} from '../../data-table-config/data-tabla-collapse';
import {Partida} from '../../model/partida';
import {ModalProyectoPartidaService} from './modal-proyecto-partida.service';
import {CatalogoPartidaService} from '../../services/catalogo-partida.service';
import {ProyectoPartida} from '../../model/proyecto-partida';
import {ProyectoPartidaService} from '../../services/proyecto-partida.service';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import Swal from "sweetalert2";
import {AnuenciaLote} from '../../model/anuencia-lote';

@Component({
  selector: 'app-proyecto-partida',
  templateUrl: './proyecto-partida.component.html',
  styleUrls: ['./proyecto-partida.component.css',
    '../../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class ProyectoPartidaComponent implements OnInit {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  listaProyectoPartidaSource = new MatTableDataSource<ProyectoPartida>([]);

  displayedColumnsProyectoPartida: string[] = ['#', 'partida'];
  expandedElement: ProyectoPartida = new ProyectoPartida();

  @Input() proyectoReceive: Proyecto = new Proyecto();
  listaProyecto: Proyecto[] = [];
  listaPartida: Partida[] = [];
  listaProyectoPartida: ProyectoPartida[] = [];

  submitted: boolean;
  idProyecto: any;
  idPartida: any;
  banderaFiltro: any;
  valor: any;

  constructor(
      public modalProyectoPartidaService: ModalProyectoPartidaService,
      public proyectoService: CatProyectoService,
      public partidaService: CatalogoPartidaService,
      public proyectoPartidaService: ProyectoPartidaService
  ) {
  }

  ngOnInit() {
    this.getProyectoPartidas();
    this.getProyectos();
    this.getPartidas();
  }

  guardar(): void {
    if(this.idPartida == null) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario seleccionar una partida.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return;
    }

    const proyecto = new Proyecto();
    proyecto.id = this.proyectoReceive.id;

    const partida = new Partida();
    partida.id = this.idPartida;

    const proyectoPartida = new ProyectoPartida();

    proyectoPartida.proyecto = proyecto;
    proyectoPartida.partida = partida;

    this.proyectoPartidaService.guardar(proyectoPartida).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'Se guardo correctamente el registro.',
          position: 'top',
        });

        this.idPartida = null;

        this.getProyectoPartidas();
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

  getPartidas() {
    this.partidaService.listPartida().subscribe((data) => {
      if (data) {
        this.listaPartida = data;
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

  getProyectos() {

    this.proyectoService.list().subscribe((data) => {
      if (data) {
        this.listaProyecto = data;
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

  getProyectoPartidas() {
    if (this.proyectoReceive != null && this.proyectoReceive !== undefined) {
      this.proyectoPartidaService.listPorProyecto(this.proyectoReceive.id).subscribe((data) => {
        if (data) {
          this.listaProyectoPartida = data;

          // @ts-ignore
          this.listaProyectoPartidaSource = new MatTableDataSource<ProyectoPartida>(this.listaProyectoPartida);
          this.listaProyectoPartidaSource.sort = this.sort;
          this.listaProyectoPartidaSource.paginator = this.paginator;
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

    cambiarEstadoPartida(changeProyectoPartida: ProyectoPartida) {
      let mensaje = '';

      if (changeProyectoPartida.activo === true) {
        mensaje = 'desactivar';
      } else {
        mensaje = 'activar';
      }

      // @ts-ignore
      Swal.fire({
        text: '¿Desea '  + mensaje + ' la partida: ?',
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

          if (changeProyectoPartida.activo === true) {
            estado = false;
          } else {
            estado = true;
          }

          let proyectoPartida = new ProyectoPartida();
          proyectoPartida = changeProyectoPartida;
          proyectoPartida.activo = estado;

          this.proyectoPartidaService.actualizar(proyectoPartida).subscribe((response) => {
            if (response) {
              const mesajeEstado = response.activo ? 'activado' :  'desactivado';

              Swal.fire({
                type: 'success',
                text: 'EL registro se ha' + mesajeEstado,
                position: 'top',
              });

              this.refreshProyectoPartida(response);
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

    refreshProyectoPartida(proyectoPartida: ProyectoPartida): void {
      let asigned = false;

      this.listaProyectoPartida.forEach(item => {
        if (item.id === proyectoPartida.id) {
          Object.assign(item, proyectoPartida);
          asigned = true;
        }
      });

      if (!asigned) {
        this.listaProyectoPartida.push(proyectoPartida);
      }

      // @ts-ignore
      this.listaProyectoPartidaSource = new MatTableDataSource<ProyectoPartida>(this.listaProyectoPartida);
      this.listaProyectoPartidaSource.sort = this.sort;
      this.listaProyectoPartidaSource.paginator = this.paginator;
    }

  filtroProyectoPartidaActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filterProyectoPartida($event: KeyboardEvent) {
    this.listaProyectoPartidaSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaProyectoPartidaSource.filter = '';
    this.valor = '';
  }
}
