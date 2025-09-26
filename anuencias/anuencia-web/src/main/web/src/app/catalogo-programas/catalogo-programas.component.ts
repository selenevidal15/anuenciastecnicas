import { Component, OnInit, ViewChild } from '@angular/core';
import { MatPaginator, MatSort, MatTableDataSource } from '@angular/material';
import Swal from 'sweetalert2';

import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';

import { Programa } from '../model/programa';
import { ProgramaService } from '../services/programa.service';
import { ModalProgramaService } from "./modal-programa.service";

@Component({
  selector: 'app-catalogo-programas',
  templateUrl: './catalogo-programas.component.html',
  styleUrls: ['./catalogo-programas.component.css', '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})
export class CatalogoProgramasComponent implements OnInit {

  @ViewChild(MatPaginator) paginador: MatPaginator;
  @ViewChild(MatSort) ordenador: MatSort;
  programaSend: Programa = new Programa();

  listaPrograma: Programa[] = [];
  expandedElement: Programa = new Programa();
  listaProgramaSource = new MatTableDataSource<Programa>([]);
  banderaFiltroPrograma: boolean = false;
  valor: any;
  displayedColumnsPrograma: string[] = ['#', 'codigo', 'descripcion', 'activo'];
  operacion: string = '';

  constructor(
    public programaService: ProgramaService
    , public modalProgramaService: ModalProgramaService
  ) { }

  ngOnInit() {
    this.obtenerProgramas();
  }

  obtenerProgramas(): void {
    this.listaPrograma = [];
    this.programaService.obtenerProgramas()
      .subscribe((response) => {
        if (response) {
          this.listaPrograma = response;
          this.listaProgramaSource = new MatTableDataSource<Programa>(this.listaPrograma);
          this.listaProgramaSource.sort = this.ordenador;
          this.listaProgramaSource.paginator = this.paginador;
        } else {
          alert('No se encontrarón datos.');
        }
      }, error => {
        alert(error);
      });
  }

  cambiarEstadoPrograma(programa: any) {
    let mensaje = programa.activo === true
      ? 'desactivar'
      : 'activar';

    Swal.fire({
      text: `Desea ${mensaje} el programa?`,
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
        this.programaService.activarDesactivarPrograma(programa, !programa.activo)
          .subscribe((response) => {
            if (response) {
              let mensajeEstado = response.activo
                ? 'activado'
                : 'desactivado';

              Swal.fire({ type: 'success', text: `El programa se ha ${mensajeEstado}`, position: 'top' });
              this.obtenerProgramas();
            }
          }, error => {
            Swal.fire({ type: 'error', title: 'Error', position: 'top', text: error.error.message });
          });
      }
    });
  }

  edicionPrograma(programa: Programa): void {
    this.programaSend = programa;
    this.operacion = 'edicion';
    this.modalProgramaService.abrirModal();
  }

  recibirPrograma(programa: Programa) {
    this.obtenerProgramas();
  }

  filtroProgramaEstado() {
    this.banderaFiltroPrograma = !this.banderaFiltroPrograma;
  }

  filtroPrograma($event: KeyboardEvent) {
    this.listaProgramaSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFiltroPrograma() {
    this.listaProgramaSource.filter = '';
    this.valor = '';
  }

  abrirModalPrograma() {
    this.programaSend = null;
    this.operacion = 'nuevo';
    this.modalProgramaService.abrirModal();
  }
}
