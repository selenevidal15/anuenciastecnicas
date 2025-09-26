import {Component, EventEmitter, Input, OnInit, Output} from '@angular/core';
import {ModalRolService} from './ModalRol.service';
import {Rol} from '../../model/rol';
import {RolService} from '../../services/rol.service';
import {ModuloaccionService} from '../../services/moduloaccion.service';
import {ModuloAccion} from '../../model/modulo-accion';
import {RolDetalle} from '../../model/rol-detalle';
import {Permiso} from '../../model/permiso';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-alta-edicion-rol',
  templateUrl: './alta-edicion-rol.component.html',
  styleUrls: ['./alta-edicion-rol.component.css']
})
export class AltaEdicionRolComponent implements OnInit {
  /**
   * Declaracion de variables
   */
  @Output() refreshDataSourceRolReceive = new EventEmitter<any>();
  // objeto que se recibe al actualizar.
  @Input() rolReceive: Rol;
  @Input() index = 0;

  submitted: boolean;
  rol: Rol = new Rol();
  rolDetalle: RolDetalle = new RolDetalle();
  listaModuloAccion: ModuloAccion[];
  listaPermisosSend: Permiso[] = [];
  checkAllModel: boolean;

  constructor(public modalRolService: ModalRolService,
              public moduloAccionService: ModuloaccionService,
              public rolService: RolService) {}

  ngOnInit() {
    Swal.fire({
      html: 'Cargando...',
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();

        if (this.rolReceive !== null && this.rolReceive.id) {
          this.obtenerRol();
        } else {
          this.obtenerModuloAcciones('');
        }
      }
    });
  }

  onSubmit() {
    this.obtenerPermisosSeleccionados();
  }

  /**
   * Metodo generico que obtiene los modulos asignados
   * y disponibles asignar a los roles
   * @param codigoRol
   */
  obtenerModuloAcciones(codigoRol): void {
    this.moduloAccionService.obtenerModuloAcciones(codigoRol).subscribe(
      (data) => {
        if (data) {
          this.listaModuloAccion = data;
          Swal.close();
        }
      }, error => {
        alert(error);
      }
    );
  }

  /**
   * Metodo que toma las acciones que estan
   * chequeadas para asignarlas al rol en cuestion.
   */
  obtenerPermisosSeleccionados(): void {
    this.listaModuloAccion.forEach(modulo => {
      modulo.listaAccionDto.forEach(accion => {
        if (accion.asignado != null && accion.asignado !== false) {
          let permiso: Permiso = new Permiso();

          permiso.idModulo = modulo.id;
          permiso.idAccion = accion.id;
          this.listaPermisosSend.push(permiso);
        }
      });
    });


    if (this.listaPermisosSend.length > 0) {

      this.guardarActualizarRol();
    } else {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario elegir algun permiso para la alta de un rol.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    }
  }

  /**
   * Metodo para guardar y actualizar un rol
   */
  guardarActualizarRol(): void {
    this.rolDetalle.rolDto = this.rol;
    this.rolDetalle.listaPermisos = this.listaPermisosSend;

    if (this.rolReceive !== null && this.rolReceive.id) {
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
      /**
       * Metodo para la actualizacion de un rol
       */
      this.rolService.actualizarRol(this.rolDetalle).subscribe(
        (data) => {
          if (data) {
            Swal.fire({
              type: 'success',
              position: 'top',
              text: 'El rol se actualizo correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500,
            });
          }

          this.modalRolService.cerrarModal();
          // @ts-ignore
          this.refreshDataSourceRolReceive.emit(data, this.index);

        }, error => {
          Swal.fire({
            type: 'error',
            title: 'Error',
            position: 'top',
            text: error.error.message
          });
        }
      );
    } else {
      /**
       * Metodo para el guardado de un nuevo rol
       */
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
      this.rolService.guardarRol(this.rolDetalle).subscribe(
        (data) => {

          this.modalRolService.cerrarModal();
          // @ts-ignore
          this.refreshDataSourceRolReceive.emit(this.rolDetalle, null);

          if (data) {
            Swal.fire({
              type: 'success',
              position: 'top',
              text: 'El rol se creó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500,
            });
          }
        }, error => {
          Swal.fire({
            type: 'error',
            title: 'Error',
            position: 'top',
            text: error.error.message
          });
        }
      );
    }
  }

  /**
   * Consultar un rol al abrir el moda asi como sus permisos asignados.
   */
  obtenerRol(): void {

    this.rolService.obtenerRol(this.rolReceive.id).subscribe(
      (data) => {
          this.rol = data;

          if (data) {
            /**
             * Consulta que traera los permisos asignados al modulo.
             */
          this.obtenerModuloAcciones(this.rolReceive.codigo.trim());
        }
      }, error => {
        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: error.error.message
        });
      }
    );
  }

  textRestriccion($event: any ): void {
    if (this.rol.codigo != null && this.rol.codigo !== '') {

      this.rol.codigo = this.rol.codigo.toUpperCase().replace(' ', '');
    }
  }

  selecccionarTodos() {

    if (this.checkAllModel) {
      this.checkAllModel = false;
    } else {
      this.checkAllModel = true;
    }

    this.listaModuloAccion.forEach(modulo => {
      modulo.listaAccionDto.forEach(accion => {
        accion.asignado = this.checkAllModel;
      });
    });
  }
}
