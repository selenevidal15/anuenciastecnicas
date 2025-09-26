import { Component, ElementRef, OnInit, Input, Output, EventEmitter, ViewChild } from '@angular/core';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import { ModalUploadCatArticulosService } from './modal-carga-cat-articulos.service';
import { Router } from '@angular/router';
import { Articulo } from 'src/app/model/articulo';
import {DatatableConfigGeneral} from '../../data-table-config/data-tabla-collapse';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-carga-cat-articulos',
  templateUrl: './modal-carga-cat-articulos.component.html',
  styleUrls: ['./modal-carga-cat-articulos.component.css',
  '../../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CargaCatArticulosComponent implements OnInit {

  listaErrorSource = new MatTableDataSource<Articulo>([]);
  displayedColumnsError: string[] = [ 'codigoArticulo', 'nombreArticulo', 'unidadMedida', 'mensaje' ];

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  expandedElement: Articulo = new Articulo();
  archivoSeleccionado: File;
  @ViewChild('fileInput') fileInput: ElementRef;
  @Output() fileLoaded = new EventEmitter();
  @Input() listaCargaError : Articulo[] = [];
  paqueteEnvio: any = {};
  idDocumento: number;
  valor: any;
  banderaFiltro = false;
  descripcionDocumento: string = '';

  constructor(public modalUploadArticulo: ModalUploadCatArticulosService,
              public router: Router) {}

  ngOnInit() {
      this.listaErrorSource = new MatTableDataSource<Articulo>(this.listaCargaError);
      this.listaErrorSource.sort = this.sort;
      this.listaErrorSource.paginator = this.paginator;
  }

  seleccionarArchivo(event) {
    var mimeType = event.target.files[0].type;
    console.log("type:"+mimeType);
    if (mimeType.match(/excel\/*/) == null) {
      Swal.fire({
        type: 'warning',
        text: 'Solo se permite seleccionar excel.',
        position: 'top',
      });
    }
    else{
      this.archivoSeleccionado = event.target.files[0];
    }
  }

  limpiarFile() {
    this.fileInput.nativeElement.value = '';
    this.archivoSeleccionado = null;
  }

  cerrarModal() {
    this.modalUploadArticulo.cerrarModal();
  }

  enviarArchivo() {
      this.paqueteEnvio.archivo = this.archivoSeleccionado;
      this.fileLoaded.emit(this.paqueteEnvio);
      this.modalUploadArticulo.cerrarModal();
  }

  habilitarFiltro() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else  {
      this.banderaFiltro = true;
    }
  }

  filterArticulo(filterValue: KeyboardEvent) {
    this.listaErrorSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaErrorSource.filter = '';
    this.valor = '';
  }

}
