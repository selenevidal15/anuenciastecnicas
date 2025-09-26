import {Component, Input, OnInit, QueryList, ViewChild, ViewChildren} from '@angular/core';
import {NgForm} from '@angular/forms';
import {ModalObservacionService} from './observaciones/modal-observacion.service';
import {Anuencia} from '../model/anuencia';
import {AnuenciaService} from '../services/anuencia.service';
import Swal from 'sweetalert2';
import {DatePipe, Location} from '@angular/common';
import {ParamObservacion} from '../model/param-observacion';
import {ConstModule} from '../util/const-module';
import {ActivatedRoute, Router} from '@angular/router';
import {ProcesoService} from '../services/proceso.service';
import {Proceso} from '../model/proceso';
import {ModalObservacionDetalleService} from './observacion-detalle/modal-observacion-detalle.service';
import {AnuenciaDocumento} from '../model/anuencia-documento';
import {AnuenciaDocumentoService} from '../services/anuencia-documento.service';
import {ModalLotesService} from './anuencia-lotes/modal-lotes.service';
import {AnuenciaLote} from '../model/anuencia-lote';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';
import {MatPaginator, MatPaginatorIntl, MatSort, MatTable, MatTableDataSource} from '@angular/material';
import {AnuenciaLotesService} from '../services/anuencia-lotes.service';
import {TipoAnuenciaDto} from '../model/tipo-anuencia-dto';
import {CatalogoEntidadesDto} from '../model/catalogo-entidades-dto';
import {CatalogoAreaAdministrativaDto} from '../model/catalogo-area-administrativa-dto';
import {Usuario} from '../model/usuario';
import {UsuarioService} from '../services/usuario.service';
import {EstatusAnuenciaDto} from '../model/estatus-anuencia-dto';
import {ModalUsuarioService} from '../admin-user-rol/alta-edicion-usuario/modal-usuario.service';
import {ProcesoNodo} from '../model/proceso-nodo';
import {AnuenciaDocumentoRequeridoDto} from '../model/anuencia-documento-requeridoDto';
import {ObservacionService} from '../services/observacion.service';
import {AnuenciaObservacion} from '../model/anuencia-observacion';
import {AnuenciaObservacionSolventa} from '../model/anuencia-observacion-solventa';
import {ValidaGenericUtilService} from '../util/valida-generic-util.service';
import {SeguimientoService} from './seguimiento/seguimiento.service';
import {PermisoService} from '../services/permiso.service';
import {Notificacion} from '../model/notificacion';
import {ModalSoloLecturaService} from './observacion-solo-lectura/modal-solo-lectura.service';
import {PlantillaCopiaOficio} from '../model/plantilla-copia-oficio';
import {PlantillaCcpService} from '../services/plantilla-ccp.service';
import {Big} from 'big.js';
import {Nodo} from '../model/nodo';
import * as $ from 'jquery';
import {ModalUploadService} from './upload-file/modal-upload.service';
import {Proveedor} from '../model/proveedor';
import {CdkDragDrop, moveItemInArray} from '@angular/cdk/drag-drop';
import {AnuenciaObservacionPaquete} from '../model/anuencia-observacion-paquete';
import {AlertWorkingService} from '../util/alert-working.service';
import {ConCopiaService} from '../services/con-copia.service';

// @ts-ignore
@Component({
  selector: 'anuencia',
  templateUrl: './anuencia.component.html',
  styleUrls: ['./anuencia.component.css',
    '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})

export class AnuenciaComponent implements OnInit {
  MODULOCONF = ConstModule;
  @Input() paramObservacionSend: ParamObservacion = new ParamObservacion();
  @Input() observacionDetalle: AnuenciaObservacion = new AnuenciaObservacion();
  @Input() paramObservacion: ParamObservacion;
  @Input() paramLoteSend: AnuenciaLote;
  @Input() paramAnuenciaSend: Anuencia;
  @Input() anuenciaSeguimientoSend: Anuencia;

  listaDocumentos: AnuenciaDocumento[] = [];
  cartaCompromiso: AnuenciaDocumento = new AnuenciaDocumento();
  listaTipoAnuencia: TipoAnuenciaDto[] = [];
  listaEntidades: CatalogoEntidadesDto[] = [];
  listaAreaAdministrativa: CatalogoAreaAdministrativaDto[] = [];
  listaUsuario: Usuario[] = [];
  listaValidaRequeridos: AnuenciaDocumentoRequeridoDto[] = [];
  listaValidaDocFirmados: AnuenciaDocumentoRequeridoDto[] = [];

  anuencia: Anuencia = new Anuencia();
  entidadUsuarioSesion: CatalogoEntidadesDto;
  proceso: Proceso = new Proceso();
  idAnuencia: number = null;
  estatusAnuenciaDto: EstatusAnuenciaDto = new EstatusAnuenciaDto();
  fechaActual: any;
  private archivoSeleccionado: File;
  observacion: AnuenciaObservacion = new AnuenciaObservacion();
  extension: string;
  public isError = false;
  actividadTareaPendiente: ProcesoNodo = new ProcesoNodo;
  public baderaEnvioAnuencia = false;

  @ViewChildren(MatPaginator) paginatorDocumentos = new QueryList<MatPaginator>();
  @ViewChildren(MatSort) sortDocumentos = new QueryList<MatSort>();
  @ViewChildren(MatPaginator) paginatorDocFirmados = new QueryList<MatPaginator>();

  @ViewChildren(MatPaginator) paginatorLotes = new QueryList<MatPaginator>();
  @ViewChildren(MatSort) sortLotes = new QueryList<MatSort>();
  @ViewChildren(MatSort) sortDocFirmados = new QueryList<MatSort>();

  @ViewChild('tableDocRequeridos') tableDocRequeridos: MatTable<any>;
  @ViewChild('tableAnuenciaLotes') tableAnuenciaLotes: MatTable<any>;
  @ViewChild('tableDocumentosFirmados') tableDocumentosFirmados: MatTable<any>;

  listaDocFirmadosDataSource = new MatTableDataSource<AnuenciaDocumentoRequeridoDto>([]);

  listaAnuenciasLotesDataSource = new MatTableDataSource<AnuenciaLote>([]);
  displayedColumnsAnuenciaLotes: string[] = ['numeroLote',
  // 'descripcionLote',
  'cantidad', 'unidadMedida', 'descripcionLoteAbrev', 'descripcion', 'precioEstimado', 'monto', 'estatus', 'orden', '#'];
  pagina: MatPaginatorIntl = new MatPaginatorIntl();
  expandedElement: AnuenciaLote = new AnuenciaLote();
  listaLotes: AnuenciaLote[] = [];
  actividades: ProcesoNodo[];
  observacionList: AnuenciaObservacion[] = [];
  listaAnuenciasDocRequeridos = new MatTableDataSource<AnuenciaDocumentoRequeridoDto>([]);
  displayedColumnsDocrequeridos: string[] = [ 'descripcion', 'opcional', 'nombreArchivo', 'rutaArchivo'];
  listaPlantillaCopia: PlantillaCopiaOficio [] = [];
  usuarioSeleccionado: Usuario = new Usuario();
  // usuarioSesion: Usuario = new Usuario();
  cantidadLotes: number;
  totalLotes: Big = new Big(0.00);
  compuertaEnvio: ProcesoNodo;
  eventosEnvio: Nodo[];
  eventoEnvioSelected: Nodo;
  loteForChange: AnuenciaLote = new AnuenciaLote();
  hasta: number;
  documentoReqSeleccionado: AnuenciaDocumentoRequeridoDto;
  idDocumentoEdited: number;
  nombreDocumento: string;
  fechaDocumento: any;
  proveedor: Proveedor;
  entidadUsuario: string;
  unidadAdministrativa: string;
  submitted: boolean;
  @Input() paqueteDocumentoParam: AnuenciaDocumento;
  @Input() paqueteSeguimientoSend: AnuenciaObservacionPaquete = new AnuenciaObservacionPaquete();
  banderaProveedor = false;
  listaConCopia: any[];
  maxDate: string;
  fechaOfiRespuestaOrigtinal: Date = null;
  compuertaFinalizar: ProcesoNodo;

  constructor(public modalObservacionService: ModalObservacionService,
              public anuenciaService: AnuenciaService,
              private datePipe: DatePipe,
              public procesoService: ProcesoService,
              private activatedRoute: ActivatedRoute,
              private location: Location,
              public modalObservacionDetalleService: ModalObservacionDetalleService,
              public anuenciaDocumentoService: AnuenciaDocumentoService,
              public modalLotesService: ModalLotesService,
              public anuenciaLotesService: AnuenciaLotesService,
              private router: Router,
              public usuarioService: UsuarioService,
              public modalUsuarioService: ModalUsuarioService,
              public observacionService: ObservacionService,
              public validaService: ValidaGenericUtilService,
              public seguimientoService: SeguimientoService,
              public permisoService: PermisoService,
              public modalObservacionLectura: ModalSoloLecturaService,
              public plantillaCcpService: PlantillaCcpService,
              public modalUpload: ModalUploadService,
              public seguimientoServiceModal: SeguimientoService,
              public alertWorkingService: AlertWorkingService,
              public conCopiaService: ConCopiaService
  ) { }



  ngOnInit() {
    this.maxDate = this.MODULOCONF.getMaxDate();
    console.log("maxDate: "+this.maxDate);
    console.log("new Date: "+ new Date() );
    this.consultarTipoAnuencia();
    this.consultarEntidades();
    this.consultarAreaAdministrativa();
    this.consultarUsuario();

    this.anuencia.estatusAnuenciaDto = new EstatusAnuenciaDto();

    this.activatedRoute.paramMap.subscribe(
      params => {
        this.idAnuencia = + params.get('id');

        if (this.idAnuencia) {
          this.consultaAnuencia(this.idAnuencia);
          this.documentoRequeridos(this.idAnuencia);
        } else {
          this.fechaActual = this.datePipe.transform(new Date(), 'yy-MM-dd-h-mm-ss');

          this.anuencia.folioInternoSolicitud = 'CMAIG-' + this.fechaActual;
          this.anuencia.estatusAnuenciaDto.formatoSalida = 'En captura';
          this.anuencia.usuarioSolicitante =  sessionStorage.getItem('user');
        }
      }
    );
  }

  loteRecalculo(): void {
    this.cantidadLotes = 0;
    this.totalLotes = new Big(0.00);
    if (this.listaLotes.length > 0) {
      this.listaLotes.map(lote => {
        if (lote.activo == true) {
          this.cantidadLotes += 1;
          this.totalLotes = this.totalLotes.plus(lote.monto);
        }
      });
    }
  }

  openObservacion(ANUENCIA: string, ANUENCIA_JUST: string, idEntidadGenerica: number, datoInicial: any) {
    // Envio de parametros para la alta o edicion de una columna a observar.

    if (datoInicial === undefined || datoInicial === null || datoInicial === '') {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'No hay informacion que observar',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    } else {
      this.paramObservacionSend = new ParamObservacion();
      this.paramObservacionSend.modulo = ANUENCIA;
      this.paramObservacionSend.columna = ANUENCIA_JUST;
      this.paramObservacionSend.idEntidadGenerica = idEntidadGenerica;
      this.paramObservacionSend.datoInicial = datoInicial;
      this.paramObservacionSend.anuencia = this.anuencia;

      this.modalObservacionService.abrirModal();
    }
  }

  openLote(lote: AnuenciaLote) {
    if (lote && lote.id) {
      this.paramLoteSend = lote;
      this.paramAnuenciaSend = this.anuencia;

      this.modalLotesService.abrirModal();
    } else {
      if (this.anuencia && this.anuencia.id) {
        this.paramLoteSend = new AnuenciaLote();
        this.paramLoteSend.idAnuencia = this.anuencia.id;
        this.paramLoteSend.numeroLote = this.listaLotes.length + 1;

        this.paramAnuenciaSend = this.anuencia;
        this.paramAnuenciaSend.catalogoEntidadesDto = this.anuencia.catalogoEntidadesDto;

        this.modalLotesService.abrirModal();
      } else {
        Swal.fire({
          position: 'top',
          type: 'info',
          text: 'No se pueden agregar lotes antes de guardar la anuencia',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    }
  }

  openAltaUsuario() {

        this.modalUsuarioService.abrirModal();

  }

  switchVigenciaLote(lote: AnuenciaLote) {
    let mensaje = '';

    if (lote.activo === true) {
      mensaje = 'desactivar';
    } else {
      mensaje = 'activar';
    }

    Swal.fire({
      text: '¿Desea ' + mensaje + ' el lote?',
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
        lote.activo = !lote.activo;

        this.anuenciaLotesService.actualizarAnuenciaLote(lote).subscribe(
          (response) => {
            this.listaLotes.forEach(item => {
              if (item.id == response.id) {
                Object.assign(item, response);
              }
            });

            Swal.fire({
              position: 'top',
              type: 'success',
              text: 'El lote se actualizó correctamente',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            });

            this.loteRecalculo();
          }, error => {
            Swal.fire({
              position: 'top',
              type: 'error',
              text: 'Ocurrió un error al actualizar el lote',
              footer: error.message,
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500
            });
          }
        );
      }
    });
  }
  /**
  *Método para concultar una anuencia.
  */
  consultaAnuencia(idAnuencia: number): void {
    this.anuenciaService.obtenerAnuencia(idAnuencia).subscribe(
      (data) => {
        this.anuencia = data;
        this.formatearFechas(data);
        this.getDocumentos(this.anuencia.id);
        this.getLotes(this.anuencia.id);
        this.obtenerObservacionesASolventar();
        this.consultarPlantillaConCopia();

        if (this.anuencia.estatusAnuenciaDto.codigo === this.MODULOCONF.ESTATUS_AUTORIZADA
            || this.anuencia.estatusAnuenciaDto.codigo === this.MODULOCONF.ESTATUS_RECHAZADA
            || this.anuencia.estatusAnuenciaDto.codigo === this.MODULOCONF.ESTATUS_FINALIZADA
            || this.anuencia.estatusAnuenciaDto.codigo === this.MODULOCONF.ESTATUS_FINALIZADA_RECHAZADA ) {
          this.documentoFirmadosRequeridos(this.anuencia.id);
        }

        this.entidadUsuario = this.anuencia.catalogoEntidadesDto.formatoSalida;
        this.unidadAdministrativa = this.anuencia.catalogoAreaAdministrativaDto.formatoSalida;

        this.actividades = this.anuencia.proceso.procesoNodos.sort((a, b): number => {
          if (a.id < b.id) { return 1; }
          if (a.id > b.id) { return -1; }
          return 0;
        }).filter(item => {
          return item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
        });

        const actividadPendiente = this.actividades.find(item => {
          return item.codigoUsuarioRealiza == null
          && item.fechaRealiza == null
          && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
        });
        if (actividadPendiente != null) {
          if (actividadPendiente.codigoTipoActividad == 'TAREA_ENVIAR') {
            this.baderaEnvioAnuencia = true;
          }
        }

        const compuertaBuscar = this.anuencia.proceso.procesoNodos.find(item => {
          return item.nodoDto.codigoNodoTipo == 'COMPUERTA' && item.nodoDto.codigo == 'ENVIO_SOLICITUD' && item.fechaValida == null;
        });

        if (compuertaBuscar != null) {
          this.compuertaEnvio = compuertaBuscar;

          this.procesoService.getEventosCompuerta(this.compuertaEnvio).subscribe((response) => {
            this.eventosEnvio = response;

            const evento = response.find(item => {
              return item.codigo === 'ENVIO_VALIDACION';
            });

            if (evento != null) {
              this.eventoEnvioSelected = evento;
            }
          });
        }

        // Validacion de compuerta para finalizacion
        this.compuertaFinalizar = this.anuencia.proceso.procesoNodos.find(item => {
          return item.nodoDto.codigoNodoTipo == 'COMPUERTA' && item.nodoDto.codigo == 'FINALIZACION' && item.fechaValida == null;
        });

      }, error => {
        alert(error);
      }
    );
  }


selectATipoAnuencia(tipoAnuencia1: TipoAnuenciaDto,
                    tipoAnuencia2: TipoAnuenciaDto) {

                  if (tipoAnuencia1 == null || tipoAnuencia2 == null) {
                      return false;
                    }
                  return tipoAnuencia1.formatoSalida === tipoAnuencia2.formatoSalida;
                  }

selectCatEntidad(catalogoEntidadesDto1: CatalogoEntidadesDto,
                 catalogoEntidadesDto2: CatalogoEntidadesDto) {

                  if (catalogoEntidadesDto1 == null || catalogoEntidadesDto2 == null) {
                      return false;
                    }
                  return catalogoEntidadesDto1.formatoSalida === catalogoEntidadesDto2.formatoSalida;
                  }

  selectAreaAdmin(catalogoAreaAdministrativaDto1: CatalogoAreaAdministrativaDto,
                  catalogoAreaAdministrativaDto2: CatalogoAreaAdministrativaDto) {

                    if (catalogoAreaAdministrativaDto1 == null || catalogoAreaAdministrativaDto2 == null) {
                        return false;
                      }
                    return catalogoAreaAdministrativaDto1.formatoSalida === catalogoAreaAdministrativaDto2.formatoSalida;
                    }



  /**
  *Método para concultar los tipo de anuencia.
  */
  consultarTipoAnuencia(): void {
    this.anuenciaService.obtenerTipoAnuencia().subscribe(
      (data) => {
        this.listaTipoAnuencia = data;
        if (this.anuencia.tipoAnuenciaDto == undefined || this.anuencia.tipoAnuenciaDto == null ) {
          this.listaTipoAnuencia.filter(item => {
            if (item.codigo === 'DICTAMEN') {
              this.anuencia.tipoAnuenciaDto = item;
            }
          });
        }
      }, error => {
        alert(error);
      }
    );
  }

  public documentoRequeridos(idAnuencia: number): void {
    this.anuenciaDocumentoService.getDocumentosRequeridos(idAnuencia, null).subscribe(
      (data) => {
        this.listaValidaRequeridos = data;
        this.listaAnuenciasDocRequeridos = new MatTableDataSource<AnuenciaDocumentoRequeridoDto>(this.listaValidaRequeridos);
        this.listaAnuenciasDocRequeridos.sort = this.sortDocumentos.toArray()[0];
        this.listaAnuenciasDocRequeridos.paginator = this.paginatorDocumentos.toArray()[0];
      }, error => {
        alert(error.error);
      }
    );
  }

  /**
  *Método para concultar los entidades.
  */
  consultarEntidades(): void {
    this.anuenciaService.obtenerEntidades().subscribe(
      (data) => {
        this.listaEntidades = data;

      }, error => {
        alert(error);
      }
    );
  }

  /**
  *Método para concultar los areas administrativas.
  */
  consultarAreaAdministrativa(): void {
    this.anuenciaService.obtenerAreasAdmin().subscribe(
      (data) => {
        this.listaAreaAdministrativa = data;

      }, error => {
        alert(error);
      }
    );
  }

  /**
  *Método para concultar los usuarios.
  */
  consultarUsuario(): void {
    this.usuarioService.obtenerUsuarios().subscribe(
      (data) => {
        this.listaUsuario = data;
        const usuarioSession = this.listaUsuario.find(item => {
          return item.usuario === this.anuencia.usuarioSolicitante;
        });

        if (usuarioSession != null) {

          this.anuencia.nombreCompletoUsuarioSolicitante = usuarioSession.nombreUsuario + ' ' + usuarioSession.apellidoPaterno + ' ' + usuarioSession.apellidoMaterno;

          if ((this.anuencia.id == undefined || this.anuencia.id == null) && usuarioSession.catalogoAreaAdministrativaDto !== null) {
            this.entidadUsuarioSesion = new CatalogoEntidadesDto();
            this.entidadUsuarioSesion.id = usuarioSession.catalogoAreaAdministrativaDto.idEntidad;
            this.entidadUsuarioSesion.codigo = usuarioSession.catalogoAreaAdministrativaDto.codigoEntidad;
            this.entidadUsuarioSesion.formatoSalida = usuarioSession.catalogoAreaAdministrativaDto.formatoSalidaEntidad;

            // Asignación de la entidad y unidadAdministrativa al registro de alta
            this.anuencia.catalogoEntidadesDto = this.entidadUsuarioSesion;
            this.anuencia.catalogoAreaAdministrativaDto = usuarioSession.catalogoAreaAdministrativaDto;

            // Asignación al input a visualizar
            this.entidadUsuario = this.entidadUsuarioSesion.formatoSalida;
            this.unidadAdministrativa = this.anuencia.catalogoAreaAdministrativaDto.formatoSalida;

        }
        }
      }, error => {
        alert(error);
      }
    );
  }

  getLotes(idAnuencia: number): any {
    this.anuenciaLotesService.getLotes(idAnuencia).subscribe(
      (response) => {
        this.listaLotes = response;

        this.listaLotes = this.listaLotes.sort((a, b): number => {
          if (a.numeroLote < b.numeroLote) { return -1; }
          if (a.numeroLote > b.numeroLote) { return 1; }
          return 0;
        });

        this.listaAnuenciasLotesDataSource = new MatTableDataSource<AnuenciaLote>(this.listaLotes);
        this.listaAnuenciasLotesDataSource.sort =  this.sortLotes.toArray()[1];
        this.listaAnuenciasLotesDataSource.paginator = this.paginatorLotes.toArray()[1];

        this.loteRecalculo();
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

  getDocumentos(idAnuencia: number): void {
    this.anuenciaDocumentoService.getDocumentos(idAnuencia).subscribe(
      (data) => {
        this.listaDocumentos = data;
        this.cartaCompromiso = data[0];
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

  formatearFechas(anuencia: Anuencia) {
    // conversion de fechaSolicitud
    /*this.anuencia.fechaSolicitud !== null && this.anuencia.fechaSolicitud != undefined ?
      this.anuencia.fechaSolicitud = this.datePipe.transform(anuencia.fechaSolicitud, 'yyyy-MM-dd') :
      this.anuencia.fechaSolicitud = anuencia.fechaSolicitud;*/

    // conversion de fechaRecepcionOfiSolicitud
    /*this.anuencia.fechaRecepcionOfiSolicitud !== null && this.anuencia.fechaRecepcionOfiSolicitud !== undefined ?
        this.anuencia.fechaRecepcionOfiSolicitud = this.datePipe.transform(anuencia.fechaRecepcionOfiSolicitud, 'yyyy-MM-dd')
        : this.anuencia.fechaRecepcionOfiSolicitud = anuencia.fechaRecepcionOfiSolicitud;*/

    // ajuste para mostrar fecha y hora
    this.anuencia.fechaRecepcionOfiSolicitud = this.anuencia.fechaRecepcionOfiSolicitud != null ? anuencia.fechaRecepcionOfiSolicitud.slice(0, 16) : null;

    // conversion de fechaOficioSolicitud
    /*this.anuencia.fechaOficioSolicitud !== null && this.anuencia.fechaOficioSolicitud != undefined ?
        this.anuencia.fechaOficioSolicitud = this.datePipe.transform(anuencia.fechaOficioSolicitud, 'yyyy-MM-dd')
        : this.anuencia.fechaOficioSolicitud = anuencia.fechaOficioSolicitud;*/
    this.anuencia.fechaOficioSolicitud !== null && this.anuencia.fechaOficioSolicitud != undefined ?
        this.anuencia.fechaOficioSolicitud = anuencia.fechaOficioSolicitud.slice(0,10)
        : this.anuencia.fechaOficioSolicitud = anuencia.fechaOficioSolicitud;
    
    // ajuste para mostrar fecha y hora
    // this.anuencia.fechaOficioSolicitud = this.anuencia.fechaOficioSolicitud.slice(0,16);

    // conversion de fechaDictamenAnuencia
    /*this.anuencia.fechaAutorizacionAnuencia !== null && this.anuencia.fechaAutorizacionAnuencia != undefined ?
        this.anuencia.fechaAutorizacionAnuencia = this.datePipe.transform(anuencia.fechaAutorizacionAnuencia, 'yyyy-MM-dd')
        : this.anuencia.fechaAutorizacionAnuencia =  this.anuencia.fechaAutorizacionAnuencia;*/

    // ajuste para mostrar fecha y hora
    this.anuencia.fechaAutorizacionAnuencia = this.anuencia.fechaAutorizacionAnuencia != null ? anuencia.fechaAutorizacionAnuencia.slice(0, 16) : null;


    // conversion de fechaRegistro
    /*this.anuencia.fechaSolicitud !== null && this.anuencia.fechaSolicitud != undefined ?
        this.anuencia.fechaSolicitud = this.datePipe.transform(anuencia.fechaSolicitud, 'yyyy-MM-dd')
        : this.anuencia.fechaSolicitud =  this.anuencia.fechaSolicitud;*/

    // ajuste para mostrar fecha y hora
    this.anuencia.fechaSolicitud = this.anuencia.fechaSolicitud != null ? anuencia.fechaSolicitud.slice(0, 16) : null;


    // conversion de fechaOficioDictamenAnuencia
    /*this.anuencia.fechaOficioRespuestaAnuencia !== null && this.anuencia.fechaOficioRespuestaAnuencia != undefined ?
        this.anuencia.fechaOficioRespuestaAnuencia = this.datePipe.transform(anuencia.fechaOficioRespuestaAnuencia, 'yyyy-MM-dd')
        : this.anuencia.fechaOficioRespuestaAnuencia = anuencia.fechaOficioRespuestaAnuencia;*/
    this.anuencia.fechaOficioRespuestaAnuencia = this.anuencia.fechaOficioRespuestaAnuencia != null ? anuencia.fechaOficioRespuestaAnuencia.slice(0, 10) : null;
    this.fechaOfiRespuestaOrigtinal = this.anuencia.fechaOficioRespuestaAnuencia;

    // conversion de fechaEntregaOfiDictamenAnuencia
    /*this.anuencia.fechaEntregaOficioRespuestaAnuencia !== null && this.anuencia.fechaEntregaOficioRespuestaAnuencia != undefined ?
        this.anuencia.fechaEntregaOficioRespuestaAnuencia = this.datePipe.transform(anuencia.fechaEntregaOficioRespuestaAnuencia, 'yyyy-MM-dd')
        : this.anuencia.fechaEntregaOficioRespuestaAnuencia = anuencia.fechaEntregaOficioRespuestaAnuencia;*/

    // ajuste para mostrar fecha y hora
    this.anuencia.fechaEntregaOficioRespuestaAnuencia = this.anuencia.fechaEntregaOficioRespuestaAnuencia != null ? anuencia.fechaEntregaOficioRespuestaAnuencia.slice(0, 16) : null;

  }

  guardarActualizarAnuencia(): void {

      if (this.validarFechas()) {
        if (this.validaOficioVsFechaSolicitud()) {
          if ((this.anuencia !== null && this.anuencia !== undefined) && this.anuencia.id) {

            /**
             *Método para actualizar la Anuencia
             */

            this.alertWorkingService.alertWorking('Actualizando...');

            this.anuenciaService.actualizarAnuencia(this.anuencia).subscribe(
                (data) => {
                  this.alertWorkingService.cerrarAlertWorking();
                  if (data) {
                    Swal.fire({
                      position: 'top',
                      type: 'success',
                      text: 'El Registro se Actualizo Correctamente.',
                      showConfirmButton: true,
                      allowOutsideClick: false,
                      width: 500
                    });

                    this.anuencia = data;

                    this.formatearFechas(this.anuencia);
                  }

                  // this.location.back();

                }, error => {
                  this.alertWorkingService.cerrarAlertWorking();

                  Swal.fire({
                    position: 'top',
                    type: 'error',
                    text: 'Ocurrió un error al actualizar la anuencia',
                    footer: error.message,
                    showConfirmButton: true,
                    allowOutsideClick: false,
                    width: 500
                  });
                }
            );
          } else {
            // TODO: Definir de donde se va a tomar el codigo de el flujo
            this.proceso.codigoFlujo = 'FLUJO_ANUENCIA_2019';
            this.proceso.codigoUsuario = sessionStorage.getItem('user');

            this.alertWorkingService.alertWorking('Guardando...');
            /*Antes de guardar una solicitud de anuencia se crea un proceso para el seguimiento de la misma*/
            this.procesoService.crear(this.proceso).subscribe(
                (response) => {
                  if (response) { // Si se crea el proceso se procede a guardar la solicitu de  anuencia
                    this.anuencia.proceso = response;
                    this.anuencia.preValidacion = false;
                    /**
                     *Método para guardar la anuencia0
                     */
                    this.anuencia.finalizada = false;
                    this.anuenciaService.guardarAnuencia(this.anuencia).subscribe(
                        (data) => {
                          if (data) {
                            this.anuencia = data;
                            //  this.limpiarVariables();
                            this.alertWorkingService.cerrarAlertWorking();

                            Swal.fire({
                              position: 'top',
                              type: 'success',
                              text: 'Registro Guardado Exitosamente',
                              showConfirmButton: true,
                              allowOutsideClick: false,
                              width: 500
                            }).then((result) => {
                              if (result.value) {

                                const actividadPendiente = response.procesoNodos.find(item => {
                                  return item.codigoUsuarioRealiza == null
                                      && item.fechaRealiza == null
                                      && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
                                });

                                if (actividadPendiente != null) {
                                  const Toast = Swal.mixin({
                                    toast: true,
                                    position: 'bottom-end',
                                    showConfirmButton: false,
                                    timer: 3000
                                  });

                                  this.procesoService.realizarActividad(actividadPendiente, sessionStorage.getItem('user')).subscribe(
                                      (response) => {
                                        // Toast.fire({
                                        //   type: 'success',
                                        //   title: 'La actividad se realizó correctamente'
                                        // });

                                        // Generacion de notificacion
                                        const notificacion: Notificacion = {
                                          id: null,
                                          fechaLectura: null,
                                          fechaRegistro: null,
                                          remitente: sessionStorage.getItem('user'),
                                          destinatario: 'recepcionista_SA',
                                          mensaje: actividadPendiente.nodoDto.descripcion,
                                          codigoEstatusAnuencia: this.anuencia.estatusAnuenciaDto.codigo,
                                          idAnuencia: this.anuencia.id,
                                          folioInterno: null,
                                          formatoSalidaEstatus: null
                                        };

                                        this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

                                        });

                                        this.consultaAnuencia(data.id);
                                        this.documentoRequeridos(data.id);

                                      }, error => {
                                        Swal.fire({
                                          position: 'top',
                                          type: 'error',
                                          text: 'Ocurrió un error al reallizar la actividad',
                                          footer: error.error.message,
                                          showConfirmButton: true,
                                          allowOutsideClick: false,
                                          width: 500
                                        });
                                      }
                                  );
                                }
                              }
                            });
                          }
                        }, error => {
                          Swal.fire({
                            position: 'top',
                            type: 'error',
                            text: 'Ocurrió un error al guardar la anuencia',
                            footer: error.error.message,
                            showConfirmButton: true,
                            allowOutsideClick: false,
                            width: 500
                          });
                        }
                    );
                  }
                }, error => {
                  this.alertWorkingService.cerrarAlertWorking();

                  Swal.fire({
                    position: 'top',
                    type: 'error',
                    text: 'Ocurrió un error al crear el proceso de la anuencia',
                    footer: error.error.message,
                    showConfirmButton: true,
                    allowOutsideClick: false,
                    width: 500
                  });
                }
            );
          }
        }
    }
  }

    onSubmit(form: NgForm) {
      // FALTA AFINAR LA PARTE DE DATOS REQUERIDFOS DE LA ANUENCIA Y SU CONFIGURACION
    //  if(form.valid){
      if (this.anuencia.descripcion === undefined || this.anuencia.descripcion === null || this.anuencia.descripcion === '' ||
         this.anuencia.justificacion === undefined || this.anuencia.justificacion === null || this.anuencia.justificacion === '') {
        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'Es necesario capturar el Titulo y la Justificación de la anuencia.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });
      } else {
        this.guardarActualizarAnuencia();
      }
      // }else{
      //  this.onIsError();
      // }
    }

  limpiarVariables(): void {
    this.anuencia = new Anuencia();
    this.idAnuencia = null;
    this.listaValidaRequeridos = [];
  }

  cancelUpdateSaveAnuencia(): void {
    this.location.back();
  }

  recibirLote(lote: AnuenciaLote) {
    let asigned: Boolean = false;

    this.listaLotes.forEach(item => {
      if (item.id == lote.id) {
        Object.assign(item, lote);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaLotes.push(lote);
    }

    this.listaAnuenciasLotesDataSource = new MatTableDataSource<AnuenciaLote>(this.listaLotes);
    this.listaAnuenciasLotesDataSource.sort =  this.sortLotes.toArray()[1];
    this.listaAnuenciasLotesDataSource.paginator = this.paginatorLotes.toArray()[1];

    this.consultaAnuencia(this.anuencia.id);
    // this.loteRecalculo();
  }

  eliminarLote(lote: AnuenciaLote) {
    Swal.fire({
      text: '¡Esta acción eliminara el lote, sus observaciones y documentos asociados.! ¿Desea eliminar?',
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
        this.loteForChange = lote;
        this.hasta = this.listaLotes.length;
        this.moverLoteHasta(true);
      }
    });
  }

  seleccionarArchivo(event) {
    this.archivoSeleccionado = event.target.files[0];
  //  this.subirArchivo(this.archivoSeleccionado, this.anuencia.id)
  }

  subirArchivo(archivo: File, idAnuencia: number, docReq: AnuenciaDocumentoRequeridoDto) {

    if ( (this.archivoSeleccionado == null && this.idDocumentoEdited == null) || this.nombreDocumento == null || this.fechaDocumento == null) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Sin archivo que guardar.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });
    }

    this.alertWorkingService.alertWorking('Cargando...');
    const formData = new FormData();
    const observacion: AnuenciaObservacion = new AnuenciaObservacion();

    if (this.anuencia.estatusAnuenciaDto.codigo === this.MODULOCONF.ESTATUS_ANUENCIA_CONOBSERVACION) {
      this.observacion = new AnuenciaObservacion();
      observacion.datoFinal = this.archivoSeleccionado.name;
      observacion.modulo = this.MODULOCONF.ANUENCIA_DOC;
      observacion.nombreColumna = this.MODULOCONF.ANU_DOC_DOC;

    }
      // tslint:disable-next-line:max-line-length
      // revisar la parte de observaciones como quyedara
//    observacion =  this.obtieneSolventaObservacion(this.MODULOCONF.ANUENCIA_DOC, this.MODULOCONF.ANU_DOC_DOC, docReq.anuenciaDocumentoDto.id, this.archivoSeleccionado.name);

    formData.append('archivo', this.archivoSeleccionado);
    formData.append('id_anuencia', '' + this.anuencia.id);
    formData.append('id_docRequerido', '' + docReq.id);
    formData.append('id_documento', '' + (this.idDocumentoEdited !== undefined ?  this.idDocumentoEdited : 0));
    formData.append('proveedor', '' + (this.proveedor !== undefined && this.proveedor !== null ?  this.proveedor.id : 0));
    formData.append('nombreDocumento', this.nombreDocumento);
    formData.append('fechaDocumento', new Date(this.datePipe.transform(this.fechaDocumento, 'yyyy-MM-dd z')).toString());
    formData.append('usuario', sessionStorage.getItem('user'));
    formData.append('observacion', observacion != null ? JSON.stringify(observacion) : JSON.stringify(new AnuenciaObservacion()));

    this.anuenciaDocumentoService.subirArchivo(formData, this.anuencia.id, docReq.id).subscribe(
      (data) => {

        this.alertWorkingService.cerrarAlertWorking();

        Swal.fire({
          position: 'top',
          type: 'success',
          text: 'El Archivo se guardo correctamente',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.archivoSeleccionado = null;

        this.documentoRequeridos(this.anuencia.id);
        this.documentoFirmadosRequeridos(this.anuencia.id);
        this.obtenerObservacionesASolventar();
      }, error => {
        this.alertWorkingService.cerrarAlertWorking();
        Swal.fire({
          position: 'top',
          type: 'error',
          text: 'Ocurrió un error al guardar el archivo',
          footer: error.error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    );
  }

  eliminarDocumento(idAnuenciaDocumento: number, nombreDocc: string) {
    let id_observacion = null;
    this.observacion = this.validaService.getDetalleObservacion(this.observacionList, this.MODULOCONF.ANUENCIA_DOC, this.MODULOCONF.ANU_DOC_DOC, idAnuenciaDocumento);

    if (this.observacion != null) {
      id_observacion = this.observacion.id;
    }

    Swal.fire({
      text: '¿Desea eliminar el documento?',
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
    this.anuenciaDocumentoService.elimnarDocumento(idAnuenciaDocumento, id_observacion, this.MODULOCONF.ANU_DOC_DOC).subscribe(
      (data) => {
        Swal.fire({
          position: 'top',
          type: 'success',
          text: 'El Archivo se eliminó correctamente',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.documentoRequeridos(this.anuencia.id);
        this.documentoFirmadosRequeridos(this.anuencia.id);
      }, error => {
        Swal.fire({
          position: 'top',
          type: 'error',
          text: 'Ocurrió un error al eliminar el archivo',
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

   // FUNCIONES GENERALES PARA EL MECANISMO DE SOLVENTACION DE OBSERVACIONES.
  obtenerObservacionesASolventar(): void {
    this.observacionService.obtenerObservacionesSolventar(this.anuencia.id).subscribe((response) => {
      if (response) {
          this.observacionList = response;
      }
    });
  }

  // @ts-ignore
    public obtieneSolventaObservacion(modulo: string, columna, idEntidadGenerica: number, datoFinal: any): AnuenciaObservacion {

    if (this.validaOficioVsFechaSolicitud())  {

      if (this.validaService.validarEditarColumnaObservacion(this.anuencia)) {
        // tslint:disable-next-line:max-line-length
        this.observacion = this.validaService.getGenericObservacion(this.observacionList, modulo, columna, idEntidadGenerica, datoFinal, this.anuencia);

        if (this.observacion != null && this.observacion.datoFinal != null) {

          if (modulo === this.MODULOCONF.ANUENCIA) {

            this.soventarObservacionAnuencia();
          } else if ( modulo === this.MODULOCONF.ANUENCIA_DOC ) {
            return this.observacion;
          } else if ( modulo === this.MODULOCONF.ANUENCIA_SUB_CAT_DOC) {

          }
        } else if (this.observacion == null) {
          if (modulo === this.MODULOCONF.ANUENCIA) {

            this.observacion = new AnuenciaObservacion();
            this.observacion.datoFinal = datoFinal;
            this.observacion.modulo = modulo;
            this.observacion.nombreColumna = columna;

            if (this.observacion.datoFinal != null && this.observacion.modulo != null && this.observacion.nombreColumna) {
              this.soventarObservacionAnuencia();
            }
          }
        }
        return this.observacion;
      }
    }
  }

  soventarObservacionAnuencia(): void {
    const solventa: AnuenciaObservacionSolventa = new AnuenciaObservacionSolventa();
    solventa.anuencia = this.anuencia;
    solventa.observacion = this.observacion;

    this.observacionService.soventarObservacionAnuencia(solventa).subscribe((response) => {
      if (response != null && response.observacion != null) {
        this.anuencia = response.anuencia;
        this.formatearFechas(this.anuencia);

        this.obtenerObservacionesASolventar();

        Swal.fire({
          position: 'top',
          type: 'success',
          text: 'Ajuste de observacion registrado.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    });
  }

  openModalSeguimiento(): void {
    this.anuenciaSeguimientoSend = this.anuencia;

    this.seguimientoService.abrirModal();
  }

  recibirAnuencia($event: number): void {
    this.consultaAnuencia($event);
    this.documentoRequeridos($event);
  }

  descargarDocumento(id: number) {
    this.anuenciaDocumentoService.descargarDocumento1(id).subscribe(
        (data) => {

          if (data) {

            const byteCharacters = atob(data.file);
            const byteNumbers = new Array(byteCharacters.length);
            for (let i = 0; i < byteCharacters.length; i++) {
              byteNumbers[i] = byteCharacters.charCodeAt(i);
            }
            const byteArray = new Uint8Array(byteNumbers);
            const file = new Blob([byteArray]);
            const fileURL = URL.createObjectURL(file);

            const anchor = document.createElement('a');
            anchor.download = data.fileName;
            this.extension = data.fileName;
            // this.obtenerExtension(  this.extension);
            anchor.href = fileURL;
            anchor.click();
          }
        }, error => {
          alert(error);
        });
  }

        obtenerExtension(nombreDocumento: string): any {
         const lastIndexOf = nombreDocumento.lastIndexOf('.');
         const extension =  nombreDocumento.substring(lastIndexOf).toLowerCase();

         return extension;
        }


  detalleObservacion(modulo: string, columna, idEntidadGenerica: number, datoFinal: any) {
  // @ts-ignore
    this.observacionDetalle = this.validaService.getDetalleObservacion(this.observacionList, modulo, columna, idEntidadGenerica, datoFinal);

    if (this.observacionDetalle.id) {
      this.modalObservacionLectura.abrirModal();
    }
  }

  addUser($event: Usuario) {
    this.usuarioSeleccionado = $event;

    if (this.usuarioSeleccionado.id) {
      if (this.listaPlantillaCopia.length > 0) {
        const valida = this.listaPlantillaCopia.find(item => {
          return item.usuario.id === this.usuarioSeleccionado.id;
        });

        if (valida != null) {
          Swal.fire({
            type: 'warning',
            // tslint:disable-next-line:max-line-length
            text: 'El usuario que intenta agregar ya se encuentra registrado.',
            position: 'top',
          });
        } else {
          this.guardarPlantillaOficioCopia();
        }
      } else {
        this.guardarPlantillaOficioCopia();
      }
    }
  }

  // CRUD DE PLANTILLA OFICIO CON COPIA.

  guardarPlantillaOficioCopia(): void {

    const plantillaOficioConCopia: PlantillaCopiaOficio = new PlantillaCopiaOficio();
    plantillaOficioConCopia.orden = this.listaPlantillaCopia.length += 1;
    plantillaOficioConCopia.usuario = this.usuarioSeleccionado;
    plantillaOficioConCopia.idAnuencia = this.anuencia.id;


    if (this.anuencia.tipoAnuenciaDto.codigo === 'DICTAMEN') {
          plantillaOficioConCopia.tipo = 'DICTAMEN';

        } else if (this.anuencia.tipoAnuenciaDto.codigo === 'VISTOBUENO') {
          plantillaOficioConCopia.tipo = 'VISTOBUENO';
        }
    this.plantillaCcpService.guardar(plantillaOficioConCopia).subscribe((data) => {

      if (data) {
        Swal.fire({
          type: 'success',
          text: 'El usuario se ha agregado.',
          position: 'top',
        });

        this.usuarioSeleccionado = new Usuario();
        this.consultarPlantillaConCopia();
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

  consultarPlantillaConCopia(): void {
    if (this.anuencia.id !== undefined) {
      /*Cambió la logica de plantilla a configuracion por usuario*/
      if (this.anuencia.estatusAnuenciaDto.codigo === this.MODULOCONF.ESTATUS_REGISTRO_INTERNO) {
        this.conCopiaService.getUsuarioConCopias(this.anuencia.usuarioSolicitante).subscribe((data) => {

          if (data) {
            this.listaConCopia = data;

            this.listaConCopia.sort((a, b) => {
              if (a.orden < b.orden) {
                return -1;
              } else if (a.id > b.id) {
                return 1;
              } else {
                return 0;
              }
            });
          } else {
            this.listaConCopia = [];
          }
        }, error => {
          Swal.fire({
            type: 'error',
            title: 'Error',
            position: 'top',
            text: error.message
          });
        });
      } else {
        this.conCopiaService.getAnuenciaConCopias(this.anuencia.id).subscribe((data) => {

          if (data) {
            this.listaConCopia = data;

            this.listaConCopia.sort((a, b) => {
              if (a.orden < b.orden) {
                return -1;
              } else if (a.id > b.id) {
                return 1;
              } else {
                return 0;
              }
            });
          } else {
            this.listaConCopia = [];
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
  }

  eliminarPlantillaCopia(item: PlantillaCopiaOficio) {
    // Alerta para la confirmacion de la eliminacion.

    Swal.fire({
      text: '¿Confirmación de eliminacion?',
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
        this.plantillaCcpService.eliminar(item.id).subscribe((response) => {
                Swal.fire({
                  type: 'success',
                  text: 'El registro se ha eliminado.',
                  position: 'top',
                });
                this.consultarPlantillaConCopia();
            },
            err => {
              Swal.fire({
                type: 'error',
                title: 'Error',
                position: 'top',
                text: err.message
              });
            });
      }
    });
  }

    validarEnvio(): void {
      this.validarLote();
    // this.confirmarEnvio();
    // this.validarConCopia();
  }

  validarConCopia(): void {
    this.anuenciaLotesService.validarConCopia(this.anuencia.id, this.anuencia.usuarioSolicitante).subscribe(
     (response) => {
       if (response) {
         this.confirmarEnvio();
       } else {
         Swal.fire({
           type: 'info',
           position: 'top',
           text: 'Debe agregar a su perfil un con copia al titular de su entidad.',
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

  confirmarEnvio(): void {
    if (this.validarAnuencia()) {
      if (this.eventoEnvioSelected != null && this.compuertaEnvio != null) {
        /*Confimación del envio*/
        Swal.fire({
            text: '¿Desea enviar la solicitud?',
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
              if (this.eventoEnvioSelected.codigo === this.MODULOCONF.EVENTO_PREVALIDACION) {
                this.anuencia.preValidacion = true;
              }

              this.anuenciaService.actualizarAnuencia(this.anuencia).subscribe((anuenciaResponse) => {
                  this.anuencia = anuenciaResponse;
                  this.procesoService.validarCompuertaEvento(this.compuertaEnvio, this.eventoEnvioSelected.codigo, sessionStorage.getItem('user')).subscribe((response) => {
                      this.openModalSeguimiento();
                  });
              });

              this.baderaEnvioAnuencia = true;
            }
        });
      } else {
        Swal.fire({
          type: 'info',
          position: 'top',
          text: 'Seleccione el tipo de envio',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });
      }
    }
  }

  // else if(!this.validarLote()){
  //   Swal.fire({
  //     type: 'info',
  //     position: 'top',
  //     text: 'Es necesario cargar los documentos requeridos del.',
  //     showConfirmButton: true,
  //     allowOutsideClick: false,
  //     width: 500,
  //   });
  // }

  moverLote(lote: AnuenciaLote, direccion: string) {
    this.anuenciaLotesService.moveLote(this.anuencia, lote, direccion).subscribe((response) => {
      if (response) {
        this.getLotes(this.anuencia.id);
      }
    });
  }

  setLoteChange(lote: AnuenciaLote) {
    if (lote.activo == true) {
      this.loteForChange = lote;
      this.hasta = this.loteForChange.numeroLote;
    }
  }

  moverLoteHasta(afterDelete: boolean) {
    let direccion = '';

    if (this.validarHasta()) {
      if (this.loteForChange.numeroLote > this.hasta) {
        direccion = 'ARRIBA';
      } else {
        direccion = 'ABAJO';
      }

      this.anuenciaLotesService.moveLoteHasta(this.anuencia, this.loteForChange, this.hasta, direccion).subscribe((response) => {
        if (response) {
          if (afterDelete) {
            this.deleteLote(this.loteForChange);
          } else {
            this.getLotes(this.anuencia.id);

            setTimeout(() => {
              $('#closeMoveLote').click();
            }, 500);
          }
        }
      });
    } else {
      const index = this.listaLotes.indexOf(this.loteForChange);

      if (afterDelete) {
        if (index == this.listaLotes.length - 1) {
          this.deleteLote(this.loteForChange);
        } else {
          Swal.fire({
            type: 'warning',
            position: 'top',
            text: 'El numero de lote es inválido',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        }
      } else {
        Swal.fire({
          type: 'warning',
          position: 'top',
          text: 'El numero de lote es inválido',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });
      }
    }
  }

  deleteLote(lote: AnuenciaLote): any {
    this.anuenciaLotesService.eliminarAnuenciaLote(lote).subscribe(
      (response) => {
        this.getLotes(this.anuencia.id);

        Swal.fire({
          position: 'top',
          type: 'success',
          text: 'El lote se eliminó correctamente',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.consultaAnuencia(this.anuencia.id);
        // this.loteRecalculo();
      }, error => {
        Swal.fire({
          position: 'top',
          type: 'error',
          text: 'Ocurrió un error al eliminar el lote',
          footer: error.error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
      }
    );
  }

  validarHasta(): boolean {
    let valida = false;

    this.listaLotes.forEach(lote => {
      if (lote.numeroLote == this.hasta && lote.activo) {
        valida = true;
      }
    });

    if (this.loteForChange.numeroLote == this.hasta) {
      valida = false;
    }

    return valida;
  }

  openModalUpload(element: AnuenciaDocumentoRequeridoDto) {
    this.documentoReqSeleccionado = element;
    this.paqueteDocumentoParam = null;
    this.banderaProveedor = element.requiereProveedor;
    this.modalUpload.abrirModal();
  }

  recibirFile($event: any): void {
    this.idDocumentoEdited = $event.idDocumento;
    this.archivoSeleccionado = $event.archivo;
    this.nombreDocumento = $event.nombreDocumento;
    this.fechaDocumento = $event.fechaDocumento;
    this.proveedor = $event.proveedor;
    this.subirArchivo(null, null, this.documentoReqSeleccionado);
  }

  drop(event: CdkDragDrop<string[]>) {
    const previousIndex = this.listaLotes.findIndex(row => row === event.item.data);
    const nextElement = this.listaLotes[event.currentIndex];
    moveItemInArray(this.listaLotes, previousIndex, event.currentIndex);

    setTimeout(() => {
      this.loteForChange = event.item.data;
      this.hasta = nextElement.numeroLote;
      this.moverLoteHasta(false);
    }, 500);

  }

  sendDocumento(element: AnuenciaDocumento) {
    this.paramAnuenciaSend = this.anuencia;
    this.paqueteDocumentoParam = element;
    this.documentoReqSeleccionado = new AnuenciaDocumentoRequeridoDto();
    this.documentoReqSeleccionado.id = element.idDocRequerido;
    this.banderaProveedor = element.requiereProveedor;
    this.modalUpload.abrirModal();
  }

  refresAnuencia($event: Anuencia) {
    this.consultaAnuencia($event.id);
  }

  abrirModalSegumientoFuncion($event) {
    this.anuenciaSeguimientoSend = new Anuencia();
    this.paqueteSeguimientoSend = $event;
    this.anuenciaSeguimientoSend.id = this.paqueteSeguimientoSend.idAnuencia;

    this.modalObservacionDetalleService.cerrarModal();
    this.seguimientoServiceModal.abrirModal();
  }


  openDetalleObservacion(idAnuencia) {

    this.paramObservacionSend.anuencia.id = idAnuencia;
    this.seguimientoServiceModal.cerrarModal();
    this.modalObservacionDetalleService.abrirModal();
  }

  onIsError(): void {
    this.isError = true;
    setTimeout(() => {
      this.isError = false;
    }, 4000);
  }

    validarLote(): void {
        // VALIDACION DE LOS DOCUMENTOS DE LOS LOTES
         this.anuenciaLotesService.validarDocSubcategoria(this.anuencia.id).subscribe(
          (response) => {
              if (response) {
                this.validarConCopia();
              } else {
                Swal.fire({
                    type: 'info',
                    position: 'top',
                    text: 'Es necesario cargar los documentos requeridos del lote.',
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

  validarAnuencia(): boolean {
    let validado = true;

    // VALIDACION DE LOTES
    if (this.listaLotes.length === 0) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario dar de alta un lote.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      validado = false;
      return validado;
    }

    // VALIDACION DE DOCUMENTOS;
    this.listaValidaRequeridos.some( data =>  {
      if (!data.opcional) {

        if (data.anuenciaDocumentoDtos.length === 0) {
          Swal.fire({
            type: 'info',
            position: 'top',
            text: 'Es necesario cargar los documentos requeridos de la Anuencia.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
          validado = false;
          return validado;
        }
      }
    });

    // FOLIOS REQUERIDOS PARA ENVIO A VALIDACION
    if (this.eventoEnvioSelected.codigo === this.MODULOCONF.EVENTO_VALIDACION) {
      if (this.anuencia.tipoAnuenciaDto.codigo === this.MODULOCONF.TIPO_DICTAMEN) {

        if ((this.anuencia.numeroRequisicion === undefined || this.anuencia.numeroRequisicion === null || this.anuencia.numeroRequisicion === '')
            ) {

          Swal.fire({
            type: 'info',
            position: 'top',
            text: 'Es necesario capturar la requisición.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });

          validado = false;
          return validado;
        }

        if (this.anuencia.numeroSolicitudRequisicion === undefined || this.anuencia.numeroSolicitudRequisicion === null || this.anuencia.numeroSolicitudRequisicion === '') {
          Swal.fire({
            type: 'info',
            position: 'top',
            text: 'Es necesario capturar el Número de Solicitud de la Requisición.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });

          validado = false;
          return validado;
        }

        if (this.anuencia.numeroOficioSolicitud === undefined || this.anuencia.numeroOficioSolicitud === null || this.anuencia.numeroOficioSolicitud === '') {
          Swal.fire({
            type: 'info',
            position: 'top',
            text: 'Es necesario capturar el Número de Oficio de la Solicitud.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });

          validado = false;
          return validado;
        }
      }

      if (this.anuencia.tipoAnuenciaDto.codigo === this.MODULOCONF.TIPO_VISTO_BUENO)  {

        if (this.anuencia.numeroOficioSolicitud === undefined || this.anuencia.numeroOficioSolicitud === null || this.anuencia.numeroOficioSolicitud === '') {
          Swal.fire({
            type: 'info',
            position: 'top',
            text: 'Es necesario capturar el Número de Oficio de la Solicitud.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });

          validado = false;
          return validado;
        }
      }
    }

    return validado;
  }

  public documentoFirmadosRequeridos(idAnuencia: number): void {
    this.anuenciaDocumentoService.getDocumentosRequeridos(idAnuencia, 'DOCUMENTOS_FIRMADOS').subscribe(
        (data) => {

          this.listaValidaDocFirmados = data;
          this.listaDocFirmadosDataSource = new MatTableDataSource<AnuenciaDocumentoRequeridoDto>(this.listaValidaDocFirmados);
          this.listaDocFirmadosDataSource.sort = this.sortDocFirmados.toArray()[2];
          this.listaDocFirmadosDataSource.paginator = this.paginatorDocFirmados.toArray()[2];
        }, error => {
          alert(error.error);
        }
    );
  }

  finalizarAnuencia() {
    // @ts-ignore
      let validar = true;

      this.listaValidaDocFirmados.some( data =>  {
      if (!data.opcional) {

        if (data.anuenciaDocumentoDtos.length === 0) {
            validar = false;
            return validar;
        }
      }
    });

      if (!this.anuencia.fechaEntregaOficioRespuestaAnuencia) {
      Swal.fire({
          type: 'info',
          position: 'top',
          text: 'Es necesario capturar la Fecha Entrega Oficio Respuesta.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
      });

      return;
    }

      if (validar) {

        Swal.fire({
            text: '¿Confirmación para la finalización de la Anuencia?',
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
                this.anuenciaService.finalizarAnuencia(this.anuencia).subscribe((anuenciaResponse) => {
                    if (anuenciaResponse) {
                        this.anuencia = anuenciaResponse;

                        Swal.fire({
                            position: 'top',
                            type: 'success',
                            text: 'El Registro Finalizó Exitosamente.',
                            showConfirmButton: true,
                            allowOutsideClick: false,
                            width: 500
                        });

                        // Seguimiento de la Solicitud
                        if (this.compuertaFinalizar) {
                          this.procesoService.validarCompuertaEvento(this.compuertaFinalizar, this.MODULOCONF.EVENTO_FINALIZACION, sessionStorage.getItem('user')).subscribe((response) => {
                            // realizar la actividad correspondiente al evento
                            const tareaEvento = response.procesoNodos.find(item => {
                              return item.codigoUsuarioRealiza == null
                                && item.fechaRealiza == null
                                && item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
                            });

                            if (tareaEvento) {
                              this.procesoService.realizarActividad(tareaEvento, sessionStorage.getItem('user')).subscribe((response) => {
                                if (response) {
                                  this.actividades = response.procesoNodos.sort((a, b): number => {
                                    if (a.id < b.id) { return 1; }
                                    if (a.id > b.id) { return -1; }
                                    return 0;
                                  }).filter(item => {
                                    return item.nodoDto.codigoNodoTipo == 'ACTIVIDAD';
                                  });
                                }
                              }, error => {
                              });
                            }
                          });
                        }
                    }
                });
            }
        });
    } else {
        Swal.fire({
            type: 'info',
            position: 'top',
            text: 'Es necesario cargar los documentos requeridos para poder finalizar la Anuencia.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
        });
    }
  }

  validarFechas(): boolean {
    if (!this.MODULOCONF.validarFechaLesserToday(this.anuencia.fechaOficioSolicitud)) {
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'La fecha de Oficio Solicitud es invalida.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return false;
    }

    if (!this.MODULOCONF.validarFechaLesserToday(this.anuencia.fechaRecepcionOfiSolicitud) || ($('#fechaRecepcOfiSol')['0'] != null && !$('#fechaRecepcOfiSol')['0'].validity.valid)) {
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'La Fecha Recepción Oficio es invalida.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return false;
    }

    if (!this.MODULOCONF.validarFechaLesserToday(this.anuencia.fechaAutorizacionAnuencia) || ($('#fechaAutorizacionAnuencia')['0'] != null && !$('#fechaAutorizacionAnuencia')['0'].validity.valid)) {
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'La Fecha Autorización es invalida.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return false;
    }

    if (!this.MODULOCONF.validarFechaLesserToday(this.anuencia.fechaEntregaOficioRespuestaAnuencia) || ($('#fechaEntregaOficioDictamen')['0'] != null && !$('#fechaEntregaOficioDictamen')['0'].validity.valid)) {
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'La Fecha Entrega Oficio Respuesta es invalida.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return false;
    }

    if (!this.MODULOCONF.validarFechaLesserToday(this.anuencia.fechaSolicitud) || ($('#fechaRegistroAnuencia')['0'] != null && !$('#fechaRegistroAnuencia')['0'].validity.valid)) {
      Swal.fire({
        type: 'warning',
        position: 'top',
        text: 'La Fecha de Solicitud es invalida.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return false;
    }

    // validacion de fechas retroactivas
    const fechaOriginalRespuesta = new Date(this.fechaOfiRespuestaOrigtinal);
    const compare = new Date(this.anuencia.fechaOficioRespuestaAnuencia);

    if (compare > fechaOriginalRespuesta || compare < fechaOriginalRespuesta ) {

      const fechaAutorizaciónTemp = this.anuencia.fechaAutorizacionAnuencia;
      const fechaAutorización = new Date(fechaAutorizaciónTemp.slice(0, 10));

      const fechaSolicitudTemp = this.anuencia.fechaSolicitud;
      const fechaSolicitud = new Date(fechaSolicitudTemp.slice(0, 10));

      const fechaRespuesta = new Date(this.anuencia.fechaOficioRespuestaAnuencia);

      if (fechaAutorización > fechaRespuesta) {
        Swal.fire({
          type: 'warning',
          position: 'top',
          text: 'La fecha de Autorización no puede ser mayor a la fecha de respuesta.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });

        return false;

      } else if (fechaSolicitud > fechaRespuesta) {
        Swal.fire({
          type: 'warning',
          position: 'top',
          text: 'La fecha de Solicitud no puede ser mayor a la fecha de respuesta.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });

        return false;
      }

    }

    return true;

  }

  refreshObservaciones(event: any) {
    this.obtenerObservacionesASolventar();

    if (this.idAnuencia != null && this.idAnuencia !== undefined &&  this.idAnuencia != 0) {
      this.documentoRequeridos(this.idAnuencia);
    }
  }

  mostrarDetalleObservacion(): boolean {
    let valor = false;

    if ((this.permisoService.getPermission('CAPTURA', 'SOLVENTAR_OBSERVACION') && this.anuencia.estatusAnuenciaDto.codigo === 'CONOBSERVACIONES') ||
        (this.permisoService.getPermission('CAPTURA', 'GENERAR_OBSERVACIONES' ) && (this.anuencia.estatusAnuenciaDto.codigo === 'OBSERVACIONESSOLVENTADAS' || this.anuencia.estatusAnuenciaDto.codigo === 'ENVALIDACION'))) {
      valor = true;
    } else {
      valor = false;
    }
    return valor;
  }

  validaFechaAutorizacion(): boolean {

    if (this.anuencia != null) {
        if (!this.MODULOCONF.validarFechaLesserToday(this.anuencia.fechaOficioRespuestaAnuencia)) {
          Swal.fire({
            type: 'warning',
            position: 'top',
            text: 'La Fecha de Oficio de respuesta es invalida.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        } else {
                const hoy = new Date();
                this.anuencia.fechaAutorizacionAnuencia = this.anuencia.fechaOficioRespuestaAnuencia.slice(0, 10) + 'T' + ('00' + hoy.getHours()).slice(-2) + ':' + ('00' + hoy.getMinutes()).slice(-2);
                this.anuencia.fechaSolicitud = this.anuencia.fechaOficioRespuestaAnuencia.slice(0, 10) + 'T' + ('00' + hoy.getHours()).slice(-2) + ':' + ('00' + hoy.getMinutes()).slice(-2);
          }

      } else {
        return true;
    }
    }

  validaOficioVsFechaSolicitud(): boolean {

    if (this.anuencia != null && this.anuencia.fechaOficioSolicitud !== undefined && this.anuencia.fechaOficioSolicitud != null) {

      if (this.anuencia.fechaSolicitud !== null) {
        const fechaSolicitud = this.anuencia.fechaSolicitud;
        const fechaSolicitudTemp = new Date(fechaSolicitud.slice(0, 10));

        const fechaOficioSolicitudTemp = new Date(this.anuencia.fechaOficioSolicitud);

        if (fechaOficioSolicitudTemp > fechaSolicitudTemp) {

          Swal.fire({
            type: 'warning',
            position: 'top',
            text: 'La fecha de oficio Solicitud no puede ser mayor a la fecha solicitud.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });

          return false;

        } else {
          return true;
        }
      } else {
        return true;
      }
    } else {
      return true;
    }
  }

  validaRecepcionVsFechaSolicitud(): boolean {

    if (this.anuencia != null && this.anuencia.fechaRecepcionOfiSolicitud != null) {

      if (this.anuencia.fechaSolicitud !== null) {

        const fechaSolicitud = this.anuencia.fechaSolicitud;
        const fechaRecepcion = this.anuencia.fechaRecepcionOfiSolicitud;

        const fechaSolicitudTemp = new Date(fechaSolicitud.slice(0, 10));
        const fechaRecepcionTemp = new Date(fechaRecepcion.slice(0, 10));

        if (fechaRecepcionTemp > fechaSolicitudTemp) {

          Swal.fire({
            type: 'warning',
            position: 'top',
            text: 'La fecha de recepción de oficio no puede ser mayor a la fecha de solicitud.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });

          return false;

        } else {
          return true;
        }
      } else {
        return true;
      }
    } else {
      return true;
    }
  }
}
