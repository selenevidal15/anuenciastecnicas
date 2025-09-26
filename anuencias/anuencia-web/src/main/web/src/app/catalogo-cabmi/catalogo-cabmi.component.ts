import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import Swal from "sweetalert2";
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {CatalogoCabmi} from '../model/catalogo-cabmis';
import {CatalogoCabmiService} from '../services/catalogo-cabmi.service';
import {ModalCabmiArticuloService} from './cabmi-articulo/modal-cabmi-articulo.service';
import {AlertWorkingService} from '../util/alert-working.service';
import {ModalCatCabmiService} from './alta-edicion-cat-cabmi/modal-cat-cabmi.service';

@Component({
  selector: 'app-catalogo-cabmi',
  templateUrl: './catalogo-cabmi.component.html',
  styleUrls: ['./catalogo-cabmi.component.css',
  '../data-table-config/css/data-table-animation.css'],
animations: [DatatableConfigGeneral],
})
export class CatalogoCabmiComponent implements OnInit {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @Input() cabmiSend: CatalogoCabmi = new CatalogoCabmi();

  listaCabmi: CatalogoCabmi[] = [];
  expandedElement: CatalogoCabmi = new CatalogoCabmi();
  listaCabmiSource = new MatTableDataSource<CatalogoCabmi>([]);
  banderaFiltro = false;
  valor: any;
  displayedColumnsCabmi: string[] = ['#', 'codigo', 'nombre','partida','activo'];

  banderaEdicion: boolean = false;

  constructor(
      public cabmiService: CatalogoCabmiService,
      public modalCabmiArticuloService: ModalCabmiArticuloService,
      public modalCatalogoCabmiService: ModalCatCabmiService,
      public alertWorkingService: AlertWorkingService
  ) {
  }

  ngOnInit() {
    this.obtenerCabmis();
  }

  asociarArticulo(cabmi: CatalogoCabmi): void {
    this.cabmiSend = cabmi;
    this.modalCabmiArticuloService.abrirModal();
  }

  obtenerCabmis(): void {
    this.cabmiService.list().subscribe(
        (data) => {
          if (data) {
            this.listaCabmi = data;

            this.listaCabmi.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });
            // @ts-ignore
            this.listaCabmiSource = new MatTableDataSource<CatalogoCabmi>(this.listaCabmi);
            this.listaCabmiSource.sort = this.sort;
            this.listaCabmiSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  migrarCabmi(){
    this.alertWorkingService.alertWorking('Procesando...');
    this.cabmiService.migrarCabmi().subscribe(
        (data) => {
          if (data.body) {
            this.cabmiService.merge(data.body).subscribe((response) => {
              if (response){
                this.alertWorkingService.cerrarAlertWorking();
                Swal.fire({
                  type: 'success',
                  text: ' El proceso se realizo correctamente.',
                  position: 'top',
                });
              }
            });
          }
        }, error => {
          this.alertWorkingService.cerrarAlertWorking();
          alert(error);
        }
    );
  }

  abrirModalCabmi(): void {
    this.cabmiSend = null;
    this.banderaEdicion = false;
    this.modalCatalogoCabmiService.abrirModal();
  }

  cambiarEstado(cabmi: CatalogoCabmi): void {
    let mensaje = '';

    if (cabmi.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: '¿Desea '  + mensaje + ' el Cabmi?',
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

        if (cabmi.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        this.cabmiService.cambiarEstado(cabmi, estado).subscribe((response) => {
          if (response) {
            let mensajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'El CABMI ' + response.codigoCabmi + ' se ha ' + mensajeEstado + '.',
              position: 'top',
              onAfterClose: () => {
                this.obtenerCabmis();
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

  recibirCabmi(cabmi: CatalogoCabmi): void{
    this.obtenerCabmis();
  }

  filtroActivar() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else {
      this.banderaFiltro = true;
    }
  }

  filterCabmi($event: KeyboardEvent) {
    this.listaCabmiSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
      this.listaCabmiSource.filter = '';
      this.valor = '';
  }

}
