import { Component, OnInit, ViewChild, Input } from '@angular/core';
import { CatalogoImagenesService } from 'src/app/services/catalogo-imagenes.service';
import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';
import { MatPaginatorIntl, MatSort, MatTable, MatTableDataSource } from '@angular/material';
import { MatPaginator } from '@angular/material/paginator';
import { CatalogoImagenes } from '../model/catalogo-imagenes';
import {AlertWorkingService} from '../util/alert-working.service';
import {PeriodoAdministracionService} from '../services/periodo-administracion.service';
import {Config} from '../config/config';
import {ModalCatalogoImagenService} from '../alta-edicion-catalogo-imagen/modal-catalogo-imagen.service';
import Swal from "sweetalert2";

@Component({
  selector: 'app-catalogo-imagenes',
  templateUrl: './catalogo-imagenes.component.html',
  styleUrls: ['./catalogo-imagenes.component.css',
    '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CatalogoImagenesComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  listaImagenes: CatalogoImagenes[] = [];
  @Input() catImagenesSend: CatalogoImagenes = new CatalogoImagenes();
  @Input() moduloSend: string;

  @ViewChild('tableCatalogoImagenes') tableCatalogoImagenes: MatTable<any>;
  listaCatImagenesDataSource = new MatTableDataSource<CatalogoImagenes>([]);
  displayedColumnsCatImagenes: string[] = ['#', 'nombre', 'imagen', 'ruta'];
  pagina: MatPaginatorIntl = new MatPaginatorIntl();
  expandedElement: CatalogoImagenes = new CatalogoImagenes();
  rutaImagen: Config = Config.API_ENDPOINT;

  banderaFiltro = false;
  valor: any;

  @Input() catalogoImagenesSend: CatalogoImagenes;

  constructor(public catalogoImagenesService: CatalogoImagenesService,
              public alertWorkingService:AlertWorkingService,
              public periodoAdministracion: PeriodoAdministracionService,
              public modalCatalogoImagen: ModalCatalogoImagenService) { }

  ngOnInit() {
    this.obtenerLIstaImagenes();
  }

  obtenerLIstaImagenes(): void{
    this.alertWorkingService.alertWorking("Buscando...");

    this.catalogoImagenesService.listCatalogoImagenes().subscribe(
      (data) => {
        if (data) {
          //console.log(data, 'soy lista de image3nes')
          data = data.sort((a, b): number => {
            if (a.id < b.id) { return 1; }
            if (a.id > b.id) { return -1; }
            return 0;
          })

          this.listaImagenes = data;

          this.listaCatImagenesDataSource = new MatTableDataSource<CatalogoImagenes>(this.listaImagenes);
          this.listaCatImagenesDataSource.sort = this.sort;
          this.listaCatImagenesDataSource.paginator = this.paginator;

          this.alertWorkingService.cerrarAlertWorking();
        }
      }, error => {
        this.alertWorkingService.cerrarAlertWorking();
        alert(error);
      });
  }

  abrirModalCatImagen() {
    this.catImagenesSend = null;
    this.moduloSend = "AdminCatImagen";
    this.modalCatalogoImagen.abrirModal();
  }

  filtroActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filter($event: KeyboardEvent) {
    this.listaCatImagenesDataSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaCatImagenesDataSource.filter = '';
    this.valor = '';
  }

  recibirCatImagenes(catImagenSend: CatalogoImagenes){
    this.obtenerLIstaImagenes();
  }

  editarImagen(catImagen: CatalogoImagenes): void{
    this.catImagenesSend = catImagen;
    this.moduloSend = "AdminCatImagen";

    this.modalCatalogoImagen.abrirModal();

  }

  eliminarImagen(catalogoImagen:CatalogoImagenes): void{

    Swal.fire({
      text: '¿Desea eliminar la imagen?',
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
        this.catalogoImagenesService.eliminarImagen(catalogoImagen).subscribe(
          (data) => {
            Swal.fire({
              type: 'success',
              text: 'La imagen se elimino correctamente.',
              position: 'top',
            });
            this.obtenerLIstaImagenes();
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

  deleteCatImagenes(catImagendelete: CatalogoImagenes){
    this.catalogoImagenesService.eliminarImagen(catImagendelete).subscribe(
      (data) => {
        Swal.fire({
          type: 'success',
          text: 'La imagen se elimino correctamente.',
          position: 'top',
        });
        this.obtenerLIstaImagenes();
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
