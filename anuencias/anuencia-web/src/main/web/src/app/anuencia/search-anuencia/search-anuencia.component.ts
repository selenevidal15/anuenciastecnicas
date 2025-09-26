import {Component, EventEmitter, OnInit, Output} from '@angular/core';
import {AnuenciaService} from 'src/app/services/anuencia.service';
import {UsuarioService} from 'src/app/services/usuario.service';
import {EstatusAnuenciaDto} from 'src/app/model/estatus-anuencia-dto';
import {TipoAnuenciaDto} from 'src/app/model/tipo-anuencia-dto';
import {CatalogoEntidadesDto} from 'src/app/model/catalogo-entidades-dto';
import {Usuario} from 'src/app/model/usuario';
import {CatalogoAreaAdministrativaDto} from 'src/app/model/catalogo-area-administrativa-dto';
import {SearchAnuenciaService} from './search-anuencia.service';
import Swal from 'sweetalert2';
import {DatePipe} from '@angular/common';
import {PermisoService} from 'src/app/services/permiso.service';

@Component({
  selector: 'search-anuencia',
  templateUrl: './search-anuencia.component.html',
  styleUrls: ['./search-anuencia.component.css']
})
export class SearchAnuenciaComponent implements OnInit {
  @Output() listaAnuenciasFound = new EventEmitter();

  listaTiposAnuencia: TipoAnuenciaDto[];
  listaEstatusAnuencia: EstatusAnuenciaDto[];
  listaEntidades: CatalogoEntidadesDto[];
  listaUsuario: Usuario[] = [];
  listaAreaAdministrativa: CatalogoAreaAdministrativaDto[] = [];

  catalogoAreaAdministrativaConsulta: CatalogoAreaAdministrativaDto;
  entidadUsuarioSesion: CatalogoEntidadesDto;

  numero: number;
  folio: string;
  fechaInicio: any;
  fechaFin: any;
  fechaAutorizacionInicio: any;
  fechaAutorizacionFin: any;
  idTipo: any;
  idEntidad: any;
  mesAnterior: any;
  usuarioSesion: Usuario;
  idAreaAdministrativa: any;
  usuarioConsulta: string;
  justificacion: string;
  titulo: string;
  montoInicial = 0;
  montoFinal = 0;
  usuarioId: any;
  idEstatus: any;
  isSolicitante = false;
  habilitarBusquedaAvanzada: boolean;

  constructor(
      public anuenciaService: AnuenciaService,
      public modalBusquedaAnuencia: SearchAnuenciaService,
      private datePipe: DatePipe,
      private usuarioService: UsuarioService,
      public permisoService: PermisoService) {
  }

  ngOnInit() {
    //bandera para identificar a el usuario solicitante
    if (!this.permisoService.getPermission('BANDEJA', 'VER_OTRAS_ENTIDADES')) {
      this.isSolicitante = true;
    }

    // obtener la entidad del usuarios
    this.usuarioConsulta = sessionStorage.getItem('user');
    this.getUsuarioSesio(this.usuarioConsulta);

    // Calculo del mes anterior en la busqueda
    this.mesAnterior = new Date();
    this.fechaInicio = this.mesAnterior.setMonth(this.mesAnterior.getMonth() - 1);

    this.fechaInicio = this.formatearFecha(this.fechaInicio);
    this.fechaFin = this.formatearFecha(new Date());
  }

  cerrarModal() {
    this.modalBusquedaAnuencia.cerrarModal();
  }

  getUsuarioSesio(username: string): any {
    this.usuarioService.obtenerUsuarioSesion(username).subscribe(
        response => {
          this.usuarioSesion = response;
          if (this.usuarioSesion.catalogoAreaAdministrativaDto != null) {

            this.entidadUsuarioSesion = new CatalogoEntidadesDto();
            this.entidadUsuarioSesion.id = response.catalogoAreaAdministrativaDto.idEntidad;
            this.entidadUsuarioSesion.codigo = response.catalogoAreaAdministrativaDto.codigoEntidad;
            this.entidadUsuarioSesion.formatoSalida = response.catalogoAreaAdministrativaDto.formatoSalidaEntidad;
            this.catalogoAreaAdministrativaConsulta = response.catalogoAreaAdministrativaDto;
            if (!this.permisoService.getPermission('BANDEJA', 'VER_OTRAS_ENTIDADES')){
                this.usuarioId = this.usuarioSesion.id;
             }

            this.consultarUsuario();
            this.getTipos();
            this.getEstatus();
            this.getEntidades();

          }
        }, error => {
          Swal.fire({
            position: 'top',
            type: 'error',
            text: 'Ocurrió un error al consultar el usuari',
            footer: error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });
        }
    );
  }

  getEstatus(): any {
    this.anuenciaService.obtenerEstatusAnuencia().subscribe((response => {
      this.listaEstatusAnuencia = response;

      if (response.length > 0) {
        this.listaEstatusAnuencia.sort((a, b): number => {
          if (a.formatoSalida > b.formatoSalida) {
            return 1;
          }
          if (a.formatoSalida < b.formatoSalida) {
            return -1;
          }
          return 0;
        });

        const estatus = new EstatusAnuenciaDto();

        estatus.id = 0;
        estatus.formatoSalida = 'Todos';
        this.listaEstatusAnuencia.unshift(estatus);

      }
    }));
  }

  getTipos(): any {
    this.anuenciaService.obtenerTipoAnuencia().subscribe((response => {
      this.listaTiposAnuencia = response;

      if (response.length > 0) {
        this.listaTiposAnuencia.sort((a, b): number => {
          if (a.id > b.id) {
            return 1;
          }
          if (a.id < b.id) {
            return -1;
          }
          return 0;
        });

        const tipo = new TipoAnuenciaDto();

        tipo.id = 0;
        tipo.formatoSalida = 'Todos';
        this.listaTiposAnuencia.unshift(tipo);

        const tipoAnuencia = this.listaTiposAnuencia.find(item => item.codigo === 'DICTAMEN');

        if (tipoAnuencia != null) {
          this.idTipo = tipoAnuencia.id;
        }
      }
    }));
  }

  getEntidades(): any {
    this.anuenciaService.obtenerEntidades().subscribe((response => {
      this.listaEntidades = response;

      if (response.length > 0) {

        this.listaEntidades.sort((a, b): number => {
          if (a.formatoSalida > b.formatoSalida) {
            return 1;
          }
          if (a.formatoSalida < b.formatoSalida) {
            return -1;
          }
          return 0;
        });

        const entidadTodos = new CatalogoEntidadesDto();

        entidadTodos.id = 0;
        entidadTodos.formatoSalida = 'Todos';

        this.listaEntidades.unshift(entidadTodos);
      }

      if ((this.idEntidad === undefined
          || this.idEntidad == null)
          && (this.entidadUsuarioSesion !== undefined
              && this.entidadUsuarioSesion != null)) {

      //si es solicitante
      if (!this.permisoService.getPermission('BANDEJA', 'VER_OTRAS_ENTIDADES')) {
            this.listaEntidades.filter(item => {
              if (item.id === this.entidadUsuarioSesion.id) {
                this.idEntidad = item.id;
                this.listaAreaAdministrativa = [];
                this.idAreaAdministrativa = null;
                this.consultarAreaAdministrativa(null, true);
              }
            });
        }
      }
    }));
  }

  buscar() {
    if (this.validaMontoInicial()) {
      if (this.validaMontoFinal()) {
        if (this.validaFechaInicial()) {
          if (this.validaFechaFinal()) {
            this.anuenciaService.search(
                this.numero,
                this.folio,
                this.fechaInicio,
                this.fechaFin,
                this.idEstatus,
                this.idTipo,
                this.idEntidad,
                this.usuarioId,
                this.idAreaAdministrativa,
                this.titulo,
                this.justificacion,
                this.montoInicial,
                this.montoFinal,
                this.isSolicitante,
				this.fechaAutorizacionInicio,
                this.fechaAutorizacionFin)
                .subscribe((response) => {
                  if (response && response.length > 0) {
                    this.listaAnuenciasFound.emit(response);
                    this.cerrarModal();
                  } else {
                    Swal.fire({
                      type: 'info',
                      position: 'top',
                      text: 'No se encontraron resultados',
                      showConfirmButton: true,
                      allowOutsideClick: false,
                      width: 500,
                    });
                  }
                });
          }
        }
      }
    }
  }

  formatearFecha(fecha: any): any {
    return this.datePipe.transform(fecha, 'yyyy-MM-dd');
  }

  consultarUsuario(): void {

    this.usuarioService.obtenerUsuarios().subscribe(
        (data) => {
          if (data != null && data.length > 0) {
            this.listaUsuario = data;

            this.listaUsuario.sort((a, b): number => {
              if (a.usuario > b.usuario) {
                return 1;
              }
              if (a.usuario < b.usuario) {
                return -1;
              }
              return 0;
            });

            const userTodos = new Usuario();
            userTodos.id = 0;
            userTodos.usuario = 'Todos';
            userTodos.nombreCompleto = 'Todos';

            this.listaUsuario.unshift(userTodos);
          }

        }, error => {
          alert(error);
        }
    );
  }

  /**
   // tslint:disable-next-line:jsdoc-format
   *Método para concultar los areas administrativas.
   */
  consultarAreaAdministrativa($event: any, bandera: boolean): void {
    if (this.idEntidad != null && this.idEntidad !== 0) {
      this.idAreaAdministrativa = null;

      this.anuenciaService.obtenerAreasAdminPorEntidad(this.idEntidad).subscribe(
          (data) => {
            if (data != null && data.length > 0) {
              const areaAdmTodos = new CatalogoAreaAdministrativaDto();
              areaAdmTodos.id = 0;
              areaAdmTodos.formatoSalida = 'Todos';

              this.listaAreaAdministrativa = data;

              this.listaAreaAdministrativa.sort((a, b): number => {
                if (a.formatoSalida > b.formatoSalida) {
                  return 1;
                }
                if (a.formatoSalida < b.formatoSalida) {
                  return -1;
                }
                return 0;
              });

              this.listaAreaAdministrativa.unshift(areaAdmTodos);

              if (bandera) {
                if ((this.idAreaAdministrativa === undefined || this.idAreaAdministrativa == null) &&
                    (this.catalogoAreaAdministrativaConsulta !== undefined
                        && this.catalogoAreaAdministrativaConsulta != null)) {
                  this.listaAreaAdministrativa.filter(item => {
                    if (item.id === this.catalogoAreaAdministrativaConsulta.id) {
                      this.idAreaAdministrativa = item.id;
                    }
                  });
                }
              }

            }
          }, error => {
            alert(error);
          }
      );
    } else if (this.idEntidad === 0) {
      this.listaAreaAdministrativa = [];
      this.idAreaAdministrativa = null;
    }

  }

  limpiar() {
    this.idTipo = null;


    this.idEstatus = null;
    this.fechaFin = null;
    this.fechaInicio = null;
    this.montoFinal = 0;
    this.montoInicial = 0;
    this.titulo = null;
    this.justificacion = null;
    // this.idEntidad = this.isSolicitante ? this.idEntidad : null;
    this.numero = null;
    this.folio = null;

    if (this.permisoService.getPermission('BANDEJA', 'VER_OTRAS_ENTIDADES')) {
      this.usuarioId = null;
      this.idEntidad = null;
      this.idAreaAdministrativa =  null;
    }
  }


  validaMontoInicial(): boolean {
    if ((this.montoInicial != null && this.montoInicial !== 0) && (this.montoFinal != null && this.montoFinal !== 0)) {

      if (this.montoInicial > this.montoFinal) {

        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'El Monto Desde no puede ser mayor al Monto Hasta.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });

        return false;
      } else {
        return true;
      }
    } else if ((this.montoInicial != null && this.montoInicial !== 0) && (this.montoFinal === null || this.montoFinal === 0)) {

      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario capturar el Monto Hasta.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
      return false;
    } else {
      return true;
    }
  }

  validaMontoFinal(): boolean {
    if ((this.montoInicial != null && this.montoInicial !== 0) && (this.montoFinal != null && this.montoFinal !== 0)) {

      if (this.montoFinal < this.montoInicial) {

        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'El Monto Hasta no puede ser menor al Monto Desde.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });

        return false;
      } else {
        return true;
      }
    } else if ((this.montoFinal !== null && this.montoFinal !== 0) && (this.montoInicial === null || this.montoInicial === 0)) {

      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario capturar el Monto Desde.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
      return false;
    } else {
      return true;
    }
  }

  verBusquedaAvanzada(b: boolean) {
      this.habilitarBusquedaAvanzada = b;
  }

    validaFechaInicial() {

      if ((this.fechaInicio != null && this.fechaInicio !== '') && (this.fechaFin != null && this.fechaFin !== '')) {

        if (this.fechaInicio > this.fechaFin) {

          Swal.fire({
            type: 'info',
            position: 'top',
            text: 'La fecha inicial no puede ser mayor al fecha final.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });

          return false;
        } else {
          return true;
        }
      } else if ((this.fechaInicio != null && this.fechaInicio !== '') && (this.fechaFin === null || this.fechaFin === '')) {

        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'Es necesario seleccionar la fecha final.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });
        return false;
      } else {
        return true;
      }
    }

  validaFechaFinal() {
    if ((this.fechaInicio != null && this.fechaInicio !== '') && (this.fechaFin != null && this.fechaFin !== '')) {

      if (this.fechaFin < this.fechaInicio) {

        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'La fecha final no puede ser menor a la fecha inicial.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });

        return false;
      } else {
        return true;
      }
    } else if ((this.fechaFin !== null && this.fechaFin !== '') && (this.fechaInicio === null || this.fechaInicio === '')) {

      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario seleccionar la fecha inicial.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
      return false;
    } else {
      return true;
    }
  }
}
