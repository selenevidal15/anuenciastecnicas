import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {CatalogoArticuloService} from '../services/catalogo-articulo.service';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';
import { Articulo } from 'src/app/model/articulo';
import { ModalUploadCatArticulosService } from './carga-cat-articulo/modal-carga-cat-articulos.service';
import { ModalCatArticulosService } from './alta-edicion-cat-articulo/modal-cat-articulos.service';
import {AlertWorkingService} from '../util/alert-working.service';

@Component({
  selector: 'app-catalogo-articulo',
  templateUrl: './catalogo-articulo.component.html',
  styleUrls: ['./catalogo-articulo.component.css', '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CatalogoArticuloComponent implements OnInit {

  listaArticulos: Articulo[] = [];
  listaArticulosSource = new MatTableDataSource<Articulo>([]);
  displayedColumnsArticulos: string[] = [ '#', 'codigoArticulo', 'nombreArticulo', 'partida', 'unidadMedida', 'activo' ];

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  expandedElement: Articulo = new Articulo();
  listaCargaError: Articulo[] = [];

  @Input() articuloSend: Articulo = new Articulo();
  @Input() index: number = null;
  banderaFiltro = false;
  valor: any;
  private archivoSeleccionado: File;
  banderaEdicion: boolean = false;

  constructor(public catalogoArticuloService: CatalogoArticuloService,
              public modalUploadArticulo: ModalUploadCatArticulosService,
              public modalCatalogoArticulos: ModalCatArticulosService,
              public alertWorkingService: AlertWorkingService,
              public router: Router) { }

  ngOnInit() {
    Swal.fire({
      text: 'Cargando...',
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();
      }
    });
    this.getArticulos();
  }

  abrirModalArticulo(): void {
    this.articuloSend = null;
    this.banderaEdicion = false;
    this.modalCatalogoArticulos.abrirModal();
  }

  editarArticulo(articulo: Articulo, index: number): void {
    this.index = index;
    this.articuloSend = articulo;
    this.banderaEdicion = false;
    this.modalCatalogoArticulos.abrirModal();
  }

  recibirArticulo(articulo: Articulo): void{    
    this.getArticulos();
  }

  recibirFile($event: any): void {
    this.archivoSeleccionado = $event.archivo;
    this.subirArchivo();
  }

  subirArchivo() {

    if ( (this.archivoSeleccionado == null ) ) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Sin archivo que cargar.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    }

    this.alertWorkingService.alertWorking('Cargando...');
    const formData = new FormData();

    formData.append('archivo', this.archivoSeleccionado);

    this.catalogoArticuloService.subirArchivo(formData).subscribe(
      (data) => {
          if (data.resultado === 'ERROR') {
            this.alertWorkingService.cerrarAlertWorking();
            Swal.fire({
              position: 'top',
              type: 'error',
              text: 'Ocurrió un error al cargar el archivo:',
              footer: data.mensaje,
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            });
          }
          if (data.resultado === 'SUCCESS'){
            this.archivoSeleccionado = null;
            this.alertWorkingService.cerrarAlertWorking();
            Swal.fire({
              type: 'success',
              text: 'El Archivo se cargo correctamente',
              position: 'top',
              onAfterClose: () => {
                this.getArticulos();
              }
            });
         }
         if (data.resultado === 'WARNING'){
           this.alertWorkingService.cerrarAlertWorking();
           //algunos articulos presentan error
           this.listaCargaError = data.articulosError;
           this.listaCargaError.sort((a,b) => {
             if(a.codigoArticulo > b.codigoArticulo) {
               return 1;
             }
             if(a.codigoArticulo < b.codigoArticulo) {
               return -1;
             }
             else {
               return 0;
             }
           });
           Swal.fire({
             type: 'success',
             text: 'Algunos articulos presentan inconsistencia',
             position: 'top',
             onAfterClose: () => {
               this.mostrarErrorModalCarga();
             }
           });

         }
      }, error => {
        this.alertWorkingService.cerrarAlertWorking();
        Swal.fire({
          position: 'top',
          type: 'error',
          text: 'Ocurrió un error al cargar el archivo:',
          footer: error.error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    );
  }


  getArticulos(): void {
    this.catalogoArticuloService.listAll().subscribe((data) => {
      if(data) {
        this.listaArticulos = data;

        this.listaArticulos.sort((a,b) => {
          if(a.codigoArticulo > b.codigoArticulo) {
            return 1;
          }
          if(a.codigoArticulo < b.codigoArticulo) {
            return -1;
          }
          else {
            return 0;
          }
        });

        this.listaArticulosSource = new MatTableDataSource<Articulo>(this.listaArticulos);
        this.listaArticulosSource.sort = this.sort;
        this.listaArticulosSource.paginator = this.paginator;

        Swal.close();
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


  cambiarEstadoArticulo(articulo: Articulo): void {
    let mensaje = '';

    if (articulo.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: '¿Desea '  + mensaje + ' el Articulo?',
      type: 'warning',
      position: 'top',
      showCancelButton: true,
      confirmButtonText: 'Sí',
      cancelButtonText: 'No',
      confirmButtonColor: '#3085d6',
      cancelButtonColor: '#d33',
      allowOutsideClick: false,
      width: 500,
    }).then((result) => {

      if (result.value) {
        let estado = false;

        if (articulo.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        this.catalogoArticuloService.cambiarEstado(articulo, estado).subscribe((response) => {
          if (response) {
            let mensajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'El articulo ' + response.codigoArticulo + ' se ha ' + mensajeEstado + '.',
              position: 'top',
              onAfterClose: () => {
                this.getArticulos();
              }
            });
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


  abrirModalCarga(): void {
    this.listaCargaError = [];
    this.modalUploadArticulo.abrirModal();
  }

  mostrarErrorModalCarga(): void {
    this.listaCargaError = this.listaCargaError;
    this.modalUploadArticulo.abrirModal();
  }

  habilitarFiltro() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else  {
      this.banderaFiltro = true;
    }
  }

  filterArticulo(filterValue: KeyboardEvent) {
    this.listaArticulosSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaArticulosSource.filter = '';
    this.valor = '';
  }

}
