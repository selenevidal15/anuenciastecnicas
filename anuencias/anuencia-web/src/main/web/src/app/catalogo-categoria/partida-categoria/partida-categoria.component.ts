import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {ProyectoPartida} from '../../model/proyecto-partida';
import {Proyecto} from '../../model/proyecto';
import {Partida} from '../../model/partida';
import {CatProyectoService} from '../../services/cat-proyecto.service';
import {CatalogoPartidaService} from '../../services/catalogo-partida.service';
import Swal from "sweetalert2";
import {PartidaCategoria} from '../../model/partida-categoria';
import {ModalPartidaCategoriaService} from './modal-partida-categoria.service';
import {PartidaCategoriaService} from '../../services/partida-categoria.service';
import {SubCategoria} from '../../model/sub-categoria';
import {DatatableConfigGeneral} from '../../data-table-config/data-tabla-collapse';

@Component({
  selector: 'app-partida-categoria',
  templateUrl: './partida-categoria.component.html',
  styleUrls: ['./partida-categoria.component.css',
    '../../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class PartidaCategoriaComponent implements OnInit {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() subCategoriaReceive: SubCategoria = new SubCategoria();

  listaCategoriaPartidaSource = new MatTableDataSource<PartidaCategoria>([]);

  displayedColumnsProyectoPartida: string[] = ['#', 'codigo', 'partida'];
  expandedElement: PartidaCategoria = new PartidaCategoria();

  @Input() partidaCategoriaReceive: PartidaCategoria = new PartidaCategoria();
  listaPartida: Partida[] = [];
  listaPartidaCategoria: PartidaCategoria[] = [];

  submitted: boolean;
  idProyecto: any;
  idPartida: any;
  banderaFiltro: any;
  valor: any;

  constructor(
      public modalPartidaCategoriaService: ModalPartidaCategoriaService,
      public proyectoService: CatProyectoService,
      public partidaService: CatalogoPartidaService,
      public partidaCategoriaService: PartidaCategoriaService
  ) {
  }

  ngOnInit() {
    this.getPartidasCategoria();
    this.getPartidas();
  }

  guardar(): void {
    if (this.idPartida == null) {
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

    const subCategoria = new SubCategoria();
    subCategoria.id = this.subCategoriaReceive.id;
    console.log(this.subCategoriaReceive, 'para ver si se envia la subcategoria')

    const partida = new Partida();
    partida.id = this.idPartida;

    const partidaCategoria = new PartidaCategoria();

    partidaCategoria.subCategoriaDto = subCategoria;
    partidaCategoria.partidaDto = partida;

    this.partidaCategoriaService.guardar(partidaCategoria).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'Se guardo correctamente el registro.',
          position: 'top',
        });

        this.idPartida = null;
        this.refreshPartidaCategoria(data);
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

  getPartidasCategoria() {

    if (this.subCategoriaReceive != null && this.subCategoriaReceive !== undefined) {
      console.log(this.subCategoriaReceive);
      this.partidaCategoriaService.listByCat(this.subCategoriaReceive.id).subscribe((data) => {
        if (data) {
          this.listaPartidaCategoria = data;
          console.log(data);
          // @ts-ignore
          this.listaCategoriaPartidaSource = new MatTableDataSource<ProyectoPartida>(this.listaPartidaCategoria);
          this.listaCategoriaPartidaSource.sort = this.sort;
          this.listaCategoriaPartidaSource.paginator = this.paginator;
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

  refreshPartidaCategoria(partidaSubCategoria: PartidaCategoria): void {
    let asigned = false;

    this.listaPartidaCategoria.forEach(item => {
      if (item.id === partidaSubCategoria.id) {
        Object.assign(item, partidaSubCategoria);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaPartidaCategoria.push(partidaSubCategoria);
    }

    // @ts-ignore
    this.listaCategoriaPartidaSource = new MatTableDataSource<ProyectoPartida>(this.listaPartidaCategoria);
    this.listaCategoriaPartidaSource.sort = this.sort;
    this.listaCategoriaPartidaSource.paginator = this.paginator;
  }

  eliminarPartidaSubcategoria(partidaSubcategoria: PartidaCategoria): void{

    Swal.fire({
      text: '¿Desea eliminar la partida?',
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
        this.partidaCategoriaService.eliminarpartidaSubcategoria(partidaSubcategoria).subscribe(
          (data) => {
            Swal.fire({
              type: 'success',
              text: 'La partida se elimino correctamente.',
              position: 'top',
            });
            this.getPartidasCategoria();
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


  cambiarEstadoPartidaSubcategoria(partidaSubcategoria: PartidaCategoria) {
    let mensaje = '';

    if (partidaSubcategoria.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }


    // @ts-ignore
    Swal.fire({
      text: '¿Desea '  + mensaje + ' la partida?',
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

        if (partidaSubcategoria.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        let partidaChange = new PartidaCategoria();
        partidaChange = partidaSubcategoria;
        partidaChange.activo = estado;

        this.partidaCategoriaService.actualizar(partidaChange).subscribe((response) => {
          if (response) {
            const mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'La partida se ha ' + mesajeEstado,
              position: 'top',
            });

            this.refreshPartidaCategoria(response);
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
