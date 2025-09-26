import { Component, OnInit, ViewChild, Input } from '@angular/core';
import { CatalogoAreaAdministrativaDto } from '../model/catalogo-area-administrativa-dto'
import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';
import { MatTableDataSource, MatSort, MatPaginator } from '@angular/material';
import { CatalogoAreaAdministrativaService } from '../services/catalogo-area-administrativa.service';
import { ModalCatAreaAdministrativaService } from './alta-edicion-cat-area-administrativa/modal-cat-area-administrativa.service';
import {UsuarioService} from '../services/usuario.service';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';
import {PermisoService} from '../services/permiso.service';

@Component({
  selector: 'app-catalogo-area-administrativa',
  templateUrl: './catalogo-area-administrativa.component.html',
  styleUrls: ['./catalogo-area-administrativa.component.css', '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class CatalogoAreaAdministrativaComponent implements OnInit {
  listaCatalogoAreaAdministrativa: CatalogoAreaAdministrativaDto[] = [];
  listaAreaAdministrativaSource = new MatTableDataSource<CatalogoAreaAdministrativaDto>([]);
  displayedcolumnsAreaAdministrativa: string[] = [
    '#','codigo', 'formatoSalida', 'titular', 'puesto', 'formatoSalidaEntidad', 'activo', 'actualizado'
  ];

  activar = false;

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  expandedElement: CatalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();

  @Input() areaAdministrativaSend: CatalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();
  @Input() index: number = null;
  banderaFiltro = false;
  valor: any;

  constructor(public catalogoAreaAdministrativaService: CatalogoAreaAdministrativaService,
              public modalCatAreaAdministrativaService: ModalCatAreaAdministrativaService,
			  public permisoService: PermisoService,
              public usuarioService: UsuarioService,
              public router: Router) { }

  ngOnInit() {
    Swal.fire({
      html: 'Cargando...',
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();
      }
    });

    if(this.permisoService.getPermission('CATALOGOAREAADMINISTRATIVA','ACCESAR')){
      this.listarAreasAdministrativas();
    }
    else{
      /**/
      this.usuarioService.obtenerUsuarioSesion(sessionStorage.getItem('user')).subscribe(
          (data) => {
            this.listAreasAdministrativasByEntidad(data.catalogoAreaAdministrativaDto.idEntidad);
          }, error => {
            alert(error);
          }
      );
      /**/
    }
  }

  editarAreaAdministrativa(areaAdministrativa: any, index: number){
    this.index = index;
    this.areaAdministrativaSend = areaAdministrativa;
    this.modalCatAreaAdministrativaService.abrirModal();
  }

  listAreasAdministrativasByEntidad(idEntidad: any): void {
    this.catalogoAreaAdministrativaService.obtenerAreasAdminPorEntidad(idEntidad).subscribe(
        (data) => {
          if (data) {
            this.listaCatalogoAreaAdministrativa = data;

            this.listaCatalogoAreaAdministrativa.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });

            this.listaAreaAdministrativaSource = new MatTableDataSource<CatalogoAreaAdministrativaDto>(this.listaCatalogoAreaAdministrativa);
            this.listaAreaAdministrativaSource.sort = this.sort;
            this.listaAreaAdministrativaSource.paginator = this.paginator;

            Swal.close();
          }

        }, error => {
          alert(error);
        });
  }

  listarAreasAdministrativas(): void {
    this.catalogoAreaAdministrativaService.listAll().subscribe(
        (data) => {
          if (data) {
            this.listaCatalogoAreaAdministrativa = data;

            this.listaCatalogoAreaAdministrativa.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });

            this.listaAreaAdministrativaSource = new MatTableDataSource<CatalogoAreaAdministrativaDto>(this.listaCatalogoAreaAdministrativa);
            this.listaAreaAdministrativaSource.sort = this.sort;
            this.listaAreaAdministrativaSource.paginator = this.paginator;

            Swal.close();
          }

        }, error => {
          alert(error);
        });
  }

  recibirAreaAdministrativa(catalogoAreaAdministrativa: CatalogoAreaAdministrativaDto) {
    let asigned = false;

    this.listaCatalogoAreaAdministrativa.forEach(item => {
      if (item.id === catalogoAreaAdministrativa.id) {
        Object.assign(item, catalogoAreaAdministrativa);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaCatalogoAreaAdministrativa.push(catalogoAreaAdministrativa);
    }

    this.listaAreaAdministrativaSource = new MatTableDataSource<CatalogoAreaAdministrativaDto>(this.listaCatalogoAreaAdministrativa);
    this.listaAreaAdministrativaSource.sort = this.sort;
    this.listaAreaAdministrativaSource.paginator = this.paginator;
  }

  abrirModalAreaAdministrativa() {
    this.areaAdministrativaSend = null;
    this.modalCatAreaAdministrativaService.abrirModal();
  }

  cambiarEstadoAreaAdministrativa(areaAdministrativa: CatalogoAreaAdministrativaDto){
    let mensaje = '';

    if (areaAdministrativa.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: '¿Desea '  + mensaje + ' el área administrativa?',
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
      // en caso de validar la eliminacion se procede a eliminar la observacion.
      if (result.value) {
        let estado = false;

        if (areaAdministrativa.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        this.catalogoAreaAdministrativaService.cambiarEstadoAreaAdministrativa(areaAdministrativa, estado).subscribe((response) => {
          if (response) {
            let mensajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'El área administrativa ' + response.formatoSalida + ' se ha ' + mensajeEstado + '.',
              position: 'top',
              onAfterClose: () => {
                this.listarAreasAdministrativas();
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

  habilitarFiltro() {
        if (this.banderaFiltro != null && this.banderaFiltro === true) {
          this.banderaFiltro = false;
        } else  {
          this.banderaFiltro = true;
        }
    }

  filterAreAdmininistrativa(filterValue: KeyboardEvent) {
      this.listaAreaAdministrativaSource.filter = this.valor.trim().toLowerCase();
    }

  limpiarFilter() {
    this.listaAreaAdministrativaSource.filter = '';
    this.valor = '';
  }
}
