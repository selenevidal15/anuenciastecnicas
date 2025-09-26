import { Component, Input, OnInit, ViewChild } from '@angular/core';
import { MatPaginator, MatSort, MatTableDataSource } from '@angular/material';
import Swal from 'sweetalert2';

import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';

import { UsuarioFirmante } from '../model/usuario-firmante';
import { UsuarioFirmanteService } from '../services/usuario-firmante.service';
import { ModalUsuarioFirmanteService } from "./modal-usuario-firmante.service";

@Component({
  selector: 'app-catalogo-firmante',
  templateUrl: './catalogo-firmante.component.html',
  styleUrls: ['./catalogo-firmante.component.css', '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})
export class CatalogoFirmanteComponent implements OnInit {

  @ViewChild(MatPaginator) paginador: MatPaginator;
  @ViewChild(MatSort) ordenador: MatSort;
  usuarioFirmanteSend: UsuarioFirmante = new UsuarioFirmante();

  listaFirmante: UsuarioFirmante[] = [];
  expandedElement: UsuarioFirmante = new UsuarioFirmante();
  listaFirmanteSource = new MatTableDataSource<UsuarioFirmante>([]);
  banderaFiltro: boolean = false;
  valor: any;
  displayedColumnsFirmante: string[] = ['#', 'usuario', 'nombre', 'cargoUsuarioFirmante', 'activo', 'firmaAsignada', 'vigenciaCertificado'];//, 'fechaValidacion'
  operacion: string = '';

  constructor(
    public usuarioFirmanteService: UsuarioFirmanteService,
    public modalUsuarioFirmanteService: ModalUsuarioFirmanteService) { }

  ngOnInit() {
    this.obtenerFirmantes();
  }

  obtenerFirmantes(): void {
    this.listaFirmante = [];
    this.usuarioFirmanteService.obtenerFirmantes()
      .subscribe((response) => {
        if (response) {
          this.listaFirmante = response;
          // Ordenadar tabla...

          this.listaFirmanteSource = new MatTableDataSource<UsuarioFirmante>(this.listaFirmante);
          this.listaFirmanteSource.sort = this.ordenador;
          this.listaFirmanteSource.paginator = this.paginador;
        } else {
          alert('No se encontrarón datos.');
        }
      }, error => {
        alert(error);
      });
  }

  cambiarEstadoFirmante(firmante: any) {
    let mensaje = '';

    if (firmante.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: 'Desea '  + mensaje + ' el firmante?',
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
        /*
        if (firmante.activo === true) {
          estado = false;
        } else {
          estado = true;
        }
        */
        //estado = firmante.activo === true ? false : true;
        estado = !firmante.activo;
        console.log(firmante);
        this.usuarioFirmanteService.activarDesactivarFirmante(firmante, estado)
          .subscribe((response) => {
            if (response) {
              let mensajeEstado = response.activo ? 'activado' :  'desactivado';

              Swal.fire({ type: 'success', text: `El firmante se ha ${mensajeEstado}`, position: 'top' });
              this.obtenerFirmantes();
            }
          }, error => {
            Swal.fire({ type: 'error', title: 'Error', position: 'top', text: error.error.message });
          });
      }
    });
  }

  edicionFirmante(firmante: UsuarioFirmante): void {
    this.usuarioFirmanteSend = firmante;
    this.operacion = 'edicion';
    this.modalUsuarioFirmanteService.abrirModal();
  }

  recibirUsuarioFirmante(firmante: UsuarioFirmante) {
    this.obtenerFirmantes();
  }

  filtroFirmanteEstado() {
    this.banderaFiltro = (this.banderaFiltro != null && this.banderaFiltro === true) ? false : true;
  }

  filtroFirmante($event: KeyboardEvent) {
    this.listaFirmanteSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFiltroFirmante() {
    this.listaFirmanteSource.filter = '';
    this.valor = '';
  }

  abrirModalFirmante() {
    this.usuarioFirmanteSend = null;
    this.operacion = 'nuevo';
    this.modalUsuarioFirmanteService.abrirModal();
  }

}
