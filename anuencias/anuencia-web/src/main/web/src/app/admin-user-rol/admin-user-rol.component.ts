import {Component, Input, OnInit, QueryList, ViewChild, ViewChildren} from '@angular/core';
import {MatSort, MatTable, MatTableDataSource} from '@angular/material';
import {MatPaginator} from '@angular/material/paginator';
import {RolService} from '../services/rol.service';
import {Router} from '@angular/router';
import {Rol} from '../model/rol';
import {Usuario} from '../model/usuario';
import {UsuarioService} from '../services/usuario.service';
import {ModalRolService} from './alta-edicion-rol/ModalRol.service';
import {ModalUsuarioService} from './alta-edicion-usuario/modal-usuario.service';
import Swal from 'sweetalert2';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';


@Component({
  selector: 'app-admin-user-rol',
  templateUrl: './admin-user-rol.component.html',
  styleUrls: ['./admin-user-rol.component.css',
    '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})

export class AdminUserRolComponent implements OnInit {

  @ViewChildren(MatPaginator) paginatorRol = new QueryList<MatPaginator>();
  @ViewChildren(MatSort) sortRol = new QueryList<MatSort>();

  @ViewChildren(MatPaginator) paginatorUser = new QueryList<MatPaginator>();
  @ViewChildren(MatSort) sortUser = new QueryList<MatSort>();

  @Input() rolSend: Rol = new Rol();
  @Input() usuarioSend: Usuario = new Usuario();
  @Input() index: number = null;  
  modalUsuario = false;
  modalRol = false;
  activar = false;
  expandedElement: Rol = new Rol();

  @ViewChild('tableRol') tableRol: MatTable<any>;
  @ViewChild('tableUsuario') tableUsuario: MatTable<any>;

  listaRolesDataSource = new MatTableDataSource<Rol[]>([]);
  displayedColumnsRol: string[] = ['#', 'codigo', 'formatosalida', 'activo', 'fecharegistro'];

  listaUsuariosDataSource = new MatTableDataSource<Usuario[]>([]);
  displayedColumnsUsuariol: string[] = ['opcion', 'usuario', 'nombreUsuario', 'activo', 'fechaRegistro'];
  banderaFiltro = false;
  valor: any;

  constructor(private router: Router, public rolService: RolService,
              public usuarioService: UsuarioService,
              public modalRolService: ModalRolService,
              public modalUsuarioService: ModalUsuarioService) {
  }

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

    this.modalUsuario = false;
    this.modalRol = true;
    // this.listaRolesDataSource.paginator = this.paginator;
    this.obtenerRoles();
    this.obtenerUsuarios();
  }

  prueba(element: any) {
    console.log(element);
  }

  obtenerRoles(): void {
    this.rolService.obtenerRoles().subscribe(
      (data) => {
        if (data) {
          // @ts-ignore
          this.listaRolesDataSource = new MatTableDataSource<Rol[]>(data);
          this.listaRolesDataSource.sort = this.sortRol.toArray()[0];
          this.listaRolesDataSource.paginator = this.paginatorRol.toArray()[0];
        }

      }, error => {
        alert(error);
      }
    );
  }

  obtenerUsuarios(): void {
    this.usuarioService.obtenerUsuarios().subscribe((response) => {
      if (response) {

        this.listaUsuariosDataSource = new MatTableDataSource<Usuario[]>(response);
        this.listaUsuariosDataSource.sort =  this.sortUser.toArray()[1];
        this.listaUsuariosDataSource.paginator = this.paginatorUser.toArray()[1];


        Swal.close();
      }
    }, error => {
      alert(error);
    });
  }

  openDialog(): void {
    if (this.modalRol) {

      this.rolSend = null;
      this.usuarioSend = null;
      this.modalRolService.abrirModal();
    } else {

      this.rolSend = null;
      this.usuarioSend = null;
      this.modalUsuarioService.abrirModal();
    }
  }

  refreshDataSourceRol($event, index) {
    this.obtenerRoles();
  }

  edicionRol(rol: any, index: number) {
    this.index = index;
    this.rolSend = rol;
    this.modalRolService.abrirModal();
  }

  edicionUsuario(usuario: any, index: number) {
    this.index = index;
    this.usuarioSend = usuario;
    this.modalUsuarioService.abrirModal();
  }

  cambiarEstadoRol(rol: any) {
    let mensaje = '';

    if (rol.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: 'Desea '  + mensaje + ' el rol?',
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

        if (rol.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        this.rolService.ActivarDesactivarRol(rol, estado).subscribe((response) => {
          if (response) {
            let mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'El rol ' + response.formatosalida + ' se ha ' + mesajeEstado,
              position: 'top',
            });

            this.obtenerRoles();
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

  eliminarRol(element: Rol, i: any) {
    Swal.fire({
      text: 'Confirmación de eliminación?',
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

        this.rolService.eliminarRol(element.id).subscribe((response) => {
          if (response) {
            Swal.fire({
              type: 'success',
              text: 'El rol ' + response.formatosalida + ' se elimino correctamente.',
              position: 'top',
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

  hablitarModalUsuario() {
    this.modalUsuario = true;
    this.modalRol = false;

    this.obtenerUsuarios();
  }

  hablitarModalRol() {
    this.modalUsuario = false;
    this.modalRol = true;
  }

  refreshUsuario(usuario: Usuario) {
    this.obtenerUsuarios();
  }

  cambiarEstadoUsuario(usuario: any) {
    let mensaje = '';

    if (usuario.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: 'Desea '  + mensaje + ' el usuario?',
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

        if (usuario.activo === true) {
          estado = false;
        } else {
          estado = true;
        }

        this.usuarioService.ActivarDesactivarUsuario(usuario, estado).subscribe((response) => {
          if (response) {
            let mesajeEstado = response.activo ? 'activado' :  'desactivado';

            Swal.fire({
              type: 'success',
              text: 'El usuario ' + response.usuario + ' se ha ' + mesajeEstado,
              position: 'top',
            });

            this.obtenerUsuarios();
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

    filterUsuario(filterValue: KeyboardEvent) {
    this.listaUsuariosDataSource.filter = this.valor.trim().toLowerCase();
  }

  limpiarFilter() {
    this.listaUsuariosDataSource.filter = '';
    this.valor = '';
  }
}
