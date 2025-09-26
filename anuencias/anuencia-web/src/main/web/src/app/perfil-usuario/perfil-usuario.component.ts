import {AfterViewInit, Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import {Usuario} from '../model/usuario';
import {UsuarioService} from '../services/usuario.service';
import {UsuarioRol} from '../model/usuario-rol';
import {CatalogoEntidadesDto} from '../model/catalogo-entidades-dto';
import Swal from 'sweetalert2';
import {DatePipe} from '@angular/common';
import {CatalogoAreaAdministrativaDto} from '../model/catalogo-area-administrativa-dto';
import {AnuenciaService} from '../services/anuencia.service';
import {ConCopiaService} from 'src/app/services/con-copia.service';
import {UsuarioConCopia} from 'src/app/model/usuario-concopia';
import {CatalogoAreaAdministrativaService} from '../services/catalogo-area-administrativa.service';
import {EntidadFederativaDto} from '../model/entidad-federativa-dto';
import {MunicipioDto} from '../model/municipio-dto';
import {MunicipioService} from '../services/municipio.service';
import {EntidadFederativaService} from '../services/entidad-federativa.service';
import {PermisoService} from '../services/permiso.service';
import {ModalPerfilUsuarioService} from './modal-perfil-usuario.service';
import { CatalogoImagenes } from '../model/catalogo-imagenes';
import {Config} from '../config/config';
import {PeriodoAdministracionService} from '../services/periodo-administracion.service';
import { CatalogoImagenesService } from '../services/catalogo-imagenes.service';
import {ModalCatalogoImagenService} from '../alta-edicion-catalogo-imagen/modal-catalogo-imagen.service';
//import * as $ from 'jquery';
import {ModalConfirmaVerificaService} from './confirmar-verificar/modal-confirmar-verificar.service';

@Component({
  selector: 'app-perfil-usuario',
  templateUrl: './perfil-usuario.component.html',
  styleUrls: ['./perfil-usuario.component.css',
    '../data-table-config/css/data-table-animation.css'],
})
export class PerfilUsuarioComponent implements OnInit, AfterViewInit {
  @Input() userReceived: Usuario;
  @Output() refreshDataSourceUsuario = new EventEmitter<any>();
  @Input() catImagenesSend: CatalogoImagenes = new CatalogoImagenes();
  @Input() moduloSend: string;
  @ViewChild('areaAdminLink') areaAdminLink: ElementRef;
  @ViewChild('perfilLink') perfilLink: ElementRef;
  @Input() medioContactoSend: string;
  @Input() medioContactoSeleccionadoSend: string;
  submitted: boolean;
  conCopiaEdicion = false;
  rolAgregar: null;
  rolRemovido: null;
  habilitarAdminbBtn = false;

  usuarioobj: Usuario = new Usuario();
  telefonoobj:string;
  correoinstitucionalobj: string;
  correoobj: string;

  conCopiaActual: UsuarioConCopia = new UsuarioConCopia();
  objRolesAsigReceive: UsuarioRol = new UsuarioRol();
  areaAdministrativa: CatalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();

  listaEntidades: CatalogoEntidadesDto[] = [];
  listaAreaAdministrativa: CatalogoAreaAdministrativaDto[] = [];
  conCopiasUsuario: UsuarioConCopia[] = [];
  listaEntidadesFederativas: EntidadFederativaDto[] = [];
  listaMunicipios: MunicipioDto[] = [];

  idEntidad: any;
  idEntidadNuevaAreaAdmin: any;
  idAreaAdministrativa: any;
  idEntidadFederativa: any;
  idMunicipio: any;
  passwordNuevo:any;
  passwordConfirmacion: any;

  rutaImagen: Config = Config.API_ENDPOINT;
  catalogoImagen: CatalogoImagenes = null;
  banderaEdicion: boolean = false;



  constructor(public modalUsuarioService: ModalPerfilUsuarioService,
              public usuarioService: UsuarioService,
              private datePipe: DatePipe,
              public anuenciaService: AnuenciaService,
              public conCopiaService: ConCopiaService,
              public catalogoAreaAdministrativaService: CatalogoAreaAdministrativaService,
              public municipioService: MunicipioService,
              public entidadFederativaService: EntidadFederativaService,
              public permisoService: PermisoService,
              public periodoAdministracion: PeriodoAdministracionService,
              public modalCatalogoImagen: ModalCatalogoImagenService,
              public catalogoImagenesService: CatalogoImagenesService,
              public modalConfirmaVerificaService: ModalConfirmaVerificaService) {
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
        this.consultarEntidades();
        this.getEntidadesFederativas();

        if (this.userReceived != null && this.userReceived.id) {
          this.getUsuario(this.userReceived.id);
        } else if (this.userReceived !== null && this.userReceived.usuario !== null  && this.userReceived.usuario !== '') {
             if (sessionStorage.getItem('user') != null && sessionStorage.getItem('access_token') != null && sessionStorage.getItem('access_token') !== '') {
                  this.usuarioService.obtenerUsuarioSesion(sessionStorage.getItem('user')).subscribe((response) => {
                    this.getUsuario(response.id);
                  });
              }
        } else {

          this.obtenerUsuarioRol('');
        }
      }
    });
  }

  refreshUsuario(usuario: Usuario) {
    if (this.userReceived != null && this.userReceived.id) {
      this.getUsuario(this.userReceived.id);
    } else if (this.userReceived !== null && this.userReceived.usuario !== null  && this.userReceived.usuario !== '') {
         if (sessionStorage.getItem('user') != null && sessionStorage.getItem('access_token') != null && sessionStorage.getItem('access_token') !== '') {
              this.usuarioService.obtenerUsuarioSesion(sessionStorage.getItem('user')).subscribe((response) => {
                this.getUsuario(response.id);
              });
          }
    } else {

      this.obtenerUsuarioRol('');
    }
  }

  getUsuario(idUsuario: number) {
    this.usuarioService.obtenerUsuario(idUsuario).subscribe((response) => {
      this.consultarEntidades();
      this.usuarioobj = response;
      this.telefonoobj = response.telefono;
      this.correoinstitucionalobj = response.correoinstitucional;
      this.correoobj = response.correo;
      this.usuarioobj.passwordRepetir = response.password;
      this.idEntidad = this.usuarioobj.catalogoEntidadesDto !== null ? this.usuarioobj.catalogoEntidadesDto.id : null;
      //console.log("entidad: "+this.usuarioobj.catalogoEntidadesDto);
      if (this.usuarioobj.catalogoEntidadesDto != null) {
        //console.log("if entidad !=");
        this.idEntidad = this.usuarioobj.catalogoEntidadesDto.id;
        //console.log("idEntidad 1:"+this.idEntidad);
      } else if (this.usuarioobj.catalogoAreaAdministrativaDto != null) {
        //console.log("else if areaAdmin !=");
        if (this.usuarioobj.catalogoAreaAdministrativaDto.idEntidad) {
          //console.log("if areaAdmin.idEntidad !=");
          this.idEntidad = this.usuarioobj.catalogoAreaAdministrativaDto.idEntidad;
          //console.log("idEntidad 2:"+this.idEntidad);
        }
      }

      this.idAreaAdministrativa = this.usuarioobj.catalogoAreaAdministrativaDto !== null ?
          this.usuarioobj.catalogoAreaAdministrativaDto.id : null;

      this.areaAdministrativa = this.usuarioobj.catalogoAreaAdministrativaDto != null ?
          this.usuarioobj.catalogoAreaAdministrativaDto : null;

      //console.log("idAreaAdministrativa:"+this.idAreaAdministrativa);

      this.formatearFechas(this.usuarioobj);
      this.obtenerUsuarioRol(this.usuarioobj.usuario);
      this.obtenerConCopias(this.usuarioobj.usuario);
      this.idEntidad !== null ? this.consultarAreaAdministrativa() : this.idEntidad = null;

      //console.log("idEntidad:"+this.idEntidad);
      response.imagen != null ? this.catalogoImagen = response.imagen : this.catalogoImagen = null;


    });
  }

  ngAfterViewInit() {
    if(sessionStorage.getItem('user') != null) {
      if (!this.permisoService.getPermission('USUARIO', 'EDITAR_USUARIO')) {

        // tslint:disable-next-line:only-arrow-functions
        setTimeout(function() {
          $('#perfilLink').click();
        }, 900);
      }
    }
  }

  obtenerConCopias(usuario: string): any {
    this.conCopiaService.getUsuarioConCopias(usuario).subscribe((response) => {
      this.conCopiasUsuario = response.sort((a, b): number => {
        if (a.orden > b.orden) {
          return 1;
        }
        if (a.orden < b.orden) {
          return -1;
        }
        return 0;
      });
    });
  }

  guardarConCopia(conCopia: UsuarioConCopia): any {
    if (!conCopia.id) {
      conCopia.usuario = this.usuarioobj.usuario;
    }

    conCopia.activo = true;

    this.conCopiaService.guardarUsuarioConCopia(conCopia).subscribe((response) => {
      let asigned: Boolean = false;

      this.conCopiasUsuario.forEach(item => {
        if (item.id == response.id) {
          Object.assign(item, response);
          asigned = true;
        }
      });

      if (!asigned) {
        this.conCopiasUsuario.push(response);
      }

      this.ocultarModalConCopia();
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        allowOutsideClick: false,
        text: error.error.message
      });
    });
  }

  ocultarModalConCopia(): void {
    this.conCopiaActual = new UsuarioConCopia();
    this.conCopiaEdicion = false;
  }

  verModalConCopia(conCopia: UsuarioConCopia): void {
    if (conCopia !== null) {
      Object.assign(this.conCopiaActual, conCopia);
    } else {
      this.conCopiaActual = new UsuarioConCopia();
      this.conCopiaActual.orden = this.conCopiasUsuario.length + 1;
    }

    this.conCopiaEdicion = true;
  }

  eliminarConCopia(conCopia: UsuarioConCopia): void {
    Swal.fire({
      text: 'Desea eliminar el usuario con copia?',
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
        this.conCopiaService.eliminarUsuarioConCopia(conCopia).subscribe(
            (response) => {
              this.obtenerConCopias(this.usuarioobj.usuario);

              Swal.fire({
                position: 'top',
                type: 'success',
                text: 'El usuario con copia se eliminó correctamente',
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500
              });

            }, error => {
              Swal.fire({
                position: 'top',
                type: 'error',
                text: 'Ocurrió un error al eliminar el usuario con copia',
                footer: error.error.message,
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500
              });
            }
        );
      }
    });
  }

  textRestriccion($event: KeyboardEvent): void {
    if (this.usuarioobj.usuario != null && this.usuarioobj.usuario !== '') {

      this.usuarioobj.usuario = this.usuarioobj.usuario.replace(' ', '');
    }
  }

  obtenerUsuarioRol(userName): void {

    this.usuarioService.obtenerUsuarioRol(userName).subscribe(
        (data) => {
          this.objRolesAsigReceive = data;

          if (data.rolesAsignados === null) {
            this.objRolesAsigReceive.rolesAsignados = [];
          }
          Swal.close();
        }, error => {
          alert(error);
        }
    );
  }

  elegirRolDisponible(rolSeleccionado: any) {
    this.rolAgregar = rolSeleccionado;
  }

  agregarRol() {

    if (this.objRolesAsigReceive.rolesAsignados == null) {
      this.objRolesAsigReceive.rolesAsignados = [];
    }

    if (Object(this.rolAgregar) !== null && this.rolAgregar !== undefined) {
      this.objRolesAsigReceive.rolesAsignados.push(this.rolAgregar);

      const index = this.objRolesAsigReceive.rolesDisponibles.indexOf(this.rolAgregar, 0);

      if (index > -1) {
        this.objRolesAsigReceive.rolesDisponibles.splice(index, 1);
      }
      this.rolAgregar = null;
    } else {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario elegir un rol.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    }
  }

  quitarRol() {
    if (this.objRolesAsigReceive.rolesDisponibles == null) {
      this.objRolesAsigReceive.rolesDisponibles = [];
    }

    if (this.rolRemovido !== null && this.rolRemovido !== undefined) {
      this.objRolesAsigReceive.rolesDisponibles.push(this.rolRemovido);

      const index = this.objRolesAsigReceive.rolesAsignados.indexOf(this.rolRemovido, 0);

      if (index > -1) {
        this.objRolesAsigReceive.rolesAsignados.splice(index, 1);
      }
      this.rolRemovido = null;

    } else {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario elegir un rol.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    }
  }

  quitarRolDisponible(rolAsigando: any) {
    this.rolRemovido = rolAsigando;
  }

  onSubmit() {
    if (this.objRolesAsigReceive.rolesAsignados.length === 0) {

      return Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario asignar roles al usuario.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    }

    if (this.usuarioobj.password !== this.usuarioobj.passwordRepetir) {
      return Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Las contraseñas no coinciden.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    }

    this.usuarioobj.roles = this.objRolesAsigReceive.rolesAsignados;

    if (this.usuarioobj.id !== null && this.usuarioobj.id !== undefined) {
      this.actualizarUsuario();
    } else {
      this.guardarUsuario();
    }
  }

  guardarUsuario(): void {

    this.usuarioobj.imagen = this.catalogoImagen;

    this.usuarioService.guardarUsuario(this.usuarioobj).subscribe(
        (data) => {
          this.modalUsuarioService.cerrarModal();

          if (data) {
            Swal.fire({
              type: 'success',
              position: 'top',
              text: 'El usuario se creo correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500,
            });

            this.refreshDataSourceUsuario.emit(data);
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

  actualizarUsuario(): void {
    this.usuarioobj.imagen = this.catalogoImagen;
        this.usuarioService.actualizarUsuario(this.usuarioobj).subscribe(
            (data) => {
              this.modalUsuarioService.cerrarModal();
              if (data) {
                Swal.fire({
                  type: 'success',
                  position: 'top',
                  text: 'El usuario se actualizo correctamente.',
                  showConfirmButton: true,
                  allowOutsideClick: false,
                  width: 500,
                });
              }
              this.refreshDataSourceUsuario.emit(data);
            }, error => {
              alert(error);
            }
        );
  }

  onModificarMedio(tipo){
    let telefonoActual: any;
    let telefonoNuevo: any;
    let correoInstitucionalActual: any;
    let correoInstitucionalNuevo: any;
    let correoActual: string;
    let correoNuevo: string;

    telefonoActual = this.telefonoobj;
    telefonoNuevo = this.usuarioobj.telefono;
    correoInstitucionalActual = this.correoinstitucionalobj;
    correoInstitucionalNuevo = this.usuarioobj.correoinstitucional;
    correoActual = this.correoobj;
    correoNuevo = this.usuarioobj.correo;

    if (tipo == "SMS" ){
       this.medioContactoSend = tipo; // "SMS";
       this.medioContactoSeleccionadoSend = telefonoNuevo;
    }
    if (tipo == "EMAIL1"){
      this.medioContactoSend = tipo;//"EMAIL1";
      this.medioContactoSeleccionadoSend = correoInstitucionalNuevo;
    }
    if(tipo == "EMAIL2"){
      this.medioContactoSend = tipo;//"EMAIL2";
      this.medioContactoSeleccionadoSend = correoNuevo;
    }
    this.modalConfirmaVerificaService.abrirModal();
  }

  formatearFechas(data: Usuario) {
    // Conversion de fechaExpiraCuenta
    this.usuarioobj.fechaExpiraCuenta !== null && this.usuarioobj.fechaExpiraCuenta !== undefined ?
        this.usuarioobj.fechaExpiraCuenta = this.datePipe.transform(data.fechaExpiraCuenta, 'yyyy-MM-dd')
        : this.usuarioobj.fechaExpiraCuenta = data.fechaExpiraCuenta;

    // conversion de fechaExpiraPassword
    this.usuarioobj.fechaExpiraPass !== null && this.usuarioobj.fechaExpiraPass !== undefined ?
        this.usuarioobj.fechaExpiraPass = this.datePipe.transform(data.fechaExpiraPass, 'yyyy-MM-dd')
        : this.usuarioobj.fechaExpiraPass = data.fechaExpiraPass;
  }


  /**
   // tslint:disable-next-line:jsdoc-format
   *Método para concultar los areas administrativas.
   */
  consultarAreaAdministrativa(): void {
    this.catalogoAreaAdministrativaService.obtenerAreasAdminPorEntidad(this.idEntidad).subscribe(
        (data) => {
          this.listaAreaAdministrativa = data;

          if (data.length > 0) {

            this.listaAreaAdministrativa.sort((a, b): number => {
              if (a.formatoSalida > b.formatoSalida) {
                return 1;
              }
              if (a.formatoSalida < b.formatoSalida) {
                return -1;
              }
              return 0;
            });
          }


        }, error => {
          alert(error);
        }
    );
  }

  /**
   * Metodo para consultar entidades federativas.
   */
  getEntidadesFederativas(): void {
    this.entidadFederativaService.list().subscribe((data) => {
      if (data.length > 0) {
        this.listaEntidadesFederativas = data;
        this.listaEntidadesFederativas.sort((a, b): number => {
          if (a.descripcion > b.descripcion) {
            return 1;
          }
          if (a.descripcion < b.descripcion) {
            return -1;
          }

          return 0;
        });

        const entidadFederativa = this.listaEntidadesFederativas.find(item => item.descripcion === 'Tabasco');

        if (this.areaAdministrativa.idEntidadFederativa == null) {
          this.idEntidadFederativa = entidadFederativa.id;
          this.getMunicipioByEntidadFederativa(null);
        }
      }
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.message
      });
    });
  }

  /**
   *Método para concultar los entidades.
   */
  consultarEntidades(): void {
    this.anuenciaService.obtenerEntidades().subscribe(
        (data) => {
          this.listaEntidades = data;

          if (data.length > 0) {

            this.listaEntidades.sort((a, b): number => {
              if (a.formatoSalida > b.formatoSalida) {
                return 1;
              }
              if (a.formatoSalida < b.formatoSalida) {
                return -1;
              }
              return 0;
            });
          }

        }, error => {
          alert(error);
        }
    );
  }

  onEntidadSelected(): void {
    if (this.idEntidad != null && this.idEntidad !== undefined) {
      const entidad = new CatalogoEntidadesDto();
      entidad.id = this.idEntidad;
      this.usuarioobj.catalogoEntidadesDto = entidad;
      // this.idAreaAdministrativa = null;

      this.consultarAreaAdministrativa();
    }
  }

  onEntidadNuevaAreaSelected(): void {
    if (this.idEntidadNuevaAreaAdmin != null && this.idEntidadNuevaAreaAdmin !== undefined) {
      const entidad = new CatalogoEntidadesDto();
      entidad.id = this.idEntidadNuevaAreaAdmin;

      this.areaAdministrativa.catalogoEntidadesDto = entidad;
      //  this.usuarioobj.catalogoEntidadesDto = entidad;
      // this.idAreaAdministrativa = null;

      // this.consultarAreaAdministrativa();
    }
  }

  onAreaAdminSelected(): void {
    if (this.idAreaAdministrativa != null && this.idAreaAdministrativa !== undefined) {
      const areaAdministrativa = new CatalogoAreaAdministrativaDto();
      areaAdministrativa.id = this.idAreaAdministrativa;
      this.usuarioobj.catalogoAreaAdministrativaDto = areaAdministrativa;
    }
  }

  getMunicipioByEntidadFederativa($event: {}): void {

    if (this.idEntidadFederativa != null && this.idEntidadFederativa !== 0) {
      this.idMunicipio = null;
      this.listaMunicipios = [];

      this.municipioService.getByEntidadFederativa(this.idEntidadFederativa).subscribe((data) => {
        if (data.length > 0) {

          this.listaMunicipios = data;

          this.listaMunicipios.sort((a, b): number => {
            if (a.descripcion > b.descripcion) {
              return 1;
            }
            if (a.descripcion < b.descripcion) {
              return -1;
            }
            return 0;
          });
        }
      }, error => {
        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: error.message
        });
      });
    }
  }

  onMunicipioSelected($event: any): void {
    if (this.idMunicipio !== undefined && this.idMunicipio != null) {
      const municipio = new MunicipioDto();
      municipio.id = this.idMunicipio;
      this.areaAdministrativa.idMunicipio = municipio.id;
    }
  }

  // METODOS DEL ALTA Y EDICION DE UNA AREA ADMINSITRATIVA.
  agregarEditarAreadAdministrativa() {
    if (this.idEntidad != null && this.idEntidad) {
      if (this.idAreaAdministrativa != null && this.idEntidad != null) {
        const areaAdministrativa = this.listaAreaAdministrativa.find(item => item.id === this.idAreaAdministrativa);
        this.idEntidadNuevaAreaAdmin = this.idEntidad;
        this.areaAdministrativa = areaAdministrativa;
      } else {
        this.areaAdministrativa = new CatalogoAreaAdministrativaDto();
        this.areaAdministrativa.idEntidad = this.idEntidadNuevaAreaAdmin;

        const cataloEntidad = new CatalogoEntidadesDto();
        cataloEntidad.id = this.idEntidadNuevaAreaAdmin;
        this.areaAdministrativa.catalogoEntidadesDto = cataloEntidad;

        if (this.areaAdministrativa.idMunicipio) {
          this.idMunicipio = this.areaAdministrativa.idMunicipio;
        }

        if (this.areaAdministrativa.idEntidadFederativa) {
          this.idEntidadFederativa = this.areaAdministrativa.idEntidadFederativa;
        }
      }

      this.areaAdminLink.nativeElement.click();

    } else {
      if (this.idEntidad == null || this.idEntidad == null) {
        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'Para agregar o editar una unidad administrativa es necesario elegir tener seleccionado una entidad revise por favor.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });
      }
    }
  }

  editarAreaAdminPerfil() {
    const areaAdministrativa = this.listaAreaAdministrativa.find(item => item.id === this.usuarioobj.catalogoAreaAdministrativaDto.id);

    this.idEntidadNuevaAreaAdmin = this.usuarioobj.catalogoAreaAdministrativaDto.idEntidad;

    this.areaAdministrativa = areaAdministrativa;

    if (this.areaAdministrativa.idMunicipio) {
      this.idMunicipio = this.areaAdministrativa.idMunicipio;
    }

    if (this.areaAdministrativa.idEntidadFederativa) {
      this.idEntidadFederativa = this.areaAdministrativa.idEntidadFederativa;
    }
    this.areaAdminLink.nativeElement.click();
  }

  habilitarBotonesAreaAdm() {
    this.habilitarAdminbBtn = true;
  }

  deshabilitarBotonesAreaAdm() {
    this.habilitarAdminbBtn = false;
    this.habilitarAdminbBtn = false;
  }

  guardar(): void {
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

    this.areaAdministrativa.idEntidad = this.idEntidadNuevaAreaAdmin;
    this.catalogoAreaAdministrativaService.guardar(this.areaAdministrativa).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'El área administrativa se guardó con éxito.',
          position: 'top',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.idEntidad = this.idEntidadNuevaAreaAdmin;
        this.idAreaAdministrativa = data.id;

        this.consultarAreaAdministrativa();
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

  actualizar(): void {
    this.areaAdministrativa.idEntidad = this.idEntidadNuevaAreaAdmin;
    this.catalogoAreaAdministrativaService.actualizar(this.areaAdministrativa).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'El área administrativa se actualizó con éxito.',
          position: 'top',
        });

        this.idEntidad = this.idEntidadNuevaAreaAdmin;
        this.idAreaAdministrativa = data.id;

        this.consultarAreaAdministrativa();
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

  // cambio de contrasena.
  actualizarContrasenaUsuario(): void {

    if (this.passwordNuevo == null || this.passwordNuevo === '') {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario capturar el password nuevo.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return;
    }

    if (this.passwordConfirmacion == null || this.passwordConfirmacion === '') {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario capturar la confirmacion de la contraseña nueva.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return;
    }

    if (this.passwordConfirmacion.trim() !== this.passwordNuevo.trim()) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Laas contraseñas no coinciden.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return;
    }

    this.usuarioService.actualizarContrasenaUsuario(this.usuarioobj.id, this.passwordNuevo.trim()).subscribe((response) => {

      if (response != null) {

        this.usuarioobj = response;
        this.passwordNuevo = null;
        this.passwordConfirmacion = null;

        Swal.fire({
          type: 'success',
          text: 'La contraseña se actualizo correctamente.',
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

  controlDisable(): boolean {
    if ($('#actualizarContrasena').hasClass('active')) {
      return true;
    } else {
      return false;
    }
  }

  //CATALOGO DE IMAGENES

  abrirModalCatImagen() {
    this.catImagenesSend = null;
    this.moduloSend = "Usuario";
    this.modalCatalogoImagen.abrirModal();
  }

  recibirCatImagenes(catImagenSend: CatalogoImagenes){
    this.banderaEdicion = true;
    this.catalogoImagen = new CatalogoImagenes();
    this.catalogoImagen =  catImagenSend;
  }

  editarImagen(catImagen: CatalogoImagenes): void{
    this.banderaEdicion = false;
    this.catImagenesSend = catImagen;
    this.moduloSend = "Usuario";

    this.modalCatalogoImagen.abrirModal();
  }

  eliminarImagen(usuario: Usuario): void{

    Swal.fire({
      text: '¿Desea eliminar?, ¡Esta acción borrara la imagen definitivamente y su referencia con el módulo!',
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
        this.usuarioService.deleteImagen(usuario).subscribe(
          (data) => {
            Swal.fire({
              type: 'success',
              text: 'La imagen se elimino correctamente.',
              position: 'top',
            });
            //this.categoriaSaved.emit(data);
            this.catalogoImagen = null;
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
    this.usuarioService.deleteImagen(this.usuarioobj).subscribe(
      (data) => {
        Swal.fire({
          type: 'success',
          text: 'La imagen se elimino correctamente.',
          position: 'top',
        });
        //this.categoriaSaved.emit(data);
        this.catalogoImagen = null;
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
