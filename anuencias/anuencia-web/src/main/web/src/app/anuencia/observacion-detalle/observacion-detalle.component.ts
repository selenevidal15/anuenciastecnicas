import {Component, EventEmitter, Input, OnInit, Output, QueryList, ViewChild, ViewChildren} from '@angular/core';
import {ModalObservacionDetalleService} from './modal-observacion-detalle.service';
import {ObservacionService} from '../../services/observacion.service';
import Swal from 'sweetalert2';
import {ParamObservacion} from '../../model/param-observacion';
import {ConstModule} from '../../util/const-module';
import {PaqueteModuloObservacionDto} from '../../model/paquete-modulo-observacion-dto';
import {MatPaginator, MatSort, MatTable, MatTableDataSource} from '@angular/material';
import {Observacion} from '../../model/observacion';
import {DatatableConfigGeneral} from '../../data-table-config/data-tabla-collapse';
import {AnuenciaObservacionPaquete} from '../../model/anuencia-observacion-paquete';
import {AnuenciaObservacion} from '../../model/anuencia-observacion';
import {PermisoService} from '../../services/permiso.service';
import {ModalObservacionService} from '../observaciones/modal-observacion.service';
import {ProcesoNodo} from '../../model/proceso-nodo';
import {ProcesoService} from '../../services/proceso.service';
import {Anuencia} from '../../model/anuencia';
import {Notificacion} from '../../model/notificacion';
import {UsuarioService} from '../../services/usuario.service';
import {AnuenciaService} from '../../services/anuencia.service';
import {Router} from '@angular/router';
import {TablaColumna} from '../../model/tabla-columna';
import {Usuario} from '../../model/usuario';
import { PeriodoAdministracionService } from '../../services/periodo-administracion.service';
import {FirmaService} from '../../services/firma-hash.service';
import {AlertWorkingService} from '../../util/alert-working.service';

@Component({
    selector: 'app-observacion-detalle',
    templateUrl: './observacion-detalle.component.html',
    styleUrls: ['./observacion-detalle.component.css',
        '../../data-table-config/css/data-table-animation.css'],
    animations: [DatatableConfigGeneral]
})
export class ObservacionDetalleComponent implements OnInit {

    constructor(public modalObservacionDetalle: ModalObservacionDetalleService,
                public observacionService: ObservacionService,
                public permisoService: PermisoService,
                public modalObservacion: ModalObservacionService,
                public procesoService: ProcesoService,
                public usuarioService: UsuarioService,
                public anuenciaService: AnuenciaService,
                public periodoAdministracionService: PeriodoAdministracionService,
                public firmaService: FirmaService,
                public alertWorkingService: AlertWorkingService,
                private router: Router) {
    }

    @ViewChildren(MatPaginator) paginatorAnuObs = new QueryList<MatPaginator>();
    @ViewChildren(MatSort) sortAnuObs = new QueryList<MatSort>();

    @ViewChildren(MatPaginator) paginatorAnuDoc = new QueryList<MatPaginator>();
    @ViewChildren(MatSort) sortAnuDoc = new QueryList<MatSort>();

    @ViewChildren(MatPaginator) paginatorLote = new QueryList<MatPaginator>();
    @ViewChildren(MatSort) sortLote = new QueryList<MatSort>();

    @ViewChildren(MatPaginator) paginatorLoteDoc = new QueryList<MatPaginator>();
    @ViewChildren(MatSort) sortAnuLoteDoc = new QueryList<MatSort>();

    @ViewChild('tableAnuenciaObs') tableAnuenciaObs: MatTable<any>;
    @ViewChild('tableLoteObs') tableLoteObs: MatTable<any>;
    @ViewChild('tableDocObs') tableDocObs: MatTable<any>;
    @ViewChild('tableInsumoDocObs') tableInsumoDocObs: MatTable<any>;

    @Input() paramObservacionSend: ParamObservacion = new ParamObservacion(); // OBJETO DINAMICO PARA EL ENVIO DE PARAMETROS AL MODAL DE ALTA DE UNA OBSERVACION.
    @Input() paramObservacionDetalle: ParamObservacion = new ParamObservacion(); // PARAMETROS RECIBIDOS DE LOS DIFERENTES MODULOS DE CONGIGURACION DE COLUMNA
    @Output() refreshDataSourceBandejaReceive = new EventEmitter<any>();
    @Input() anuenciaSeguimientoSend: Anuencia;
    @Output()  abrirModalSeguimiento = new EventEmitter<any>();

    // Opciones de tabla DataSource.
    listaAnuenciaObsDataSource = new MatTableDataSource<Observacion>([]);
    listaLotesObsDataSource = new MatTableDataSource<Observacion>([]);
    listaAnuDocObsDataSource = new MatTableDataSource<Observacion>([]);
    listaInsuDocObsDataSource = new MatTableDataSource<Observacion>([]);
    paqueteSeleccionado: PaqueteModuloObservacionDto = new PaqueteModuloObservacionDto();

    listaAnuenciaFiltro: Observacion[] = [];
    listaLoteFiltro: Observacion[] = [];
    listaAnuenciaDocumentoFiltro: Observacion[] = [];
    listaSubCatDocumentoFiltro: Observacion[] = [];


    listaColumnaFiltroAnuencia: TablaColumna[] = [];
    listaColumnaFiltroLote: TablaColumna[] = [];
    listaColumnaFiltroDocumento: TablaColumna[] = [];
    listaColumnaFiltroSubCatDocumen: TablaColumna[] = [];


    // CONFIGURACION DE COLUMNAS.
    displayedColumnsGeneric: string[] = ['opcion', 'columna', 'datoInicial', 'datoFinal', 'observador',  'usuarioDatoFinal', 'fechaRegistro', 'fechaSolventacion', 'fechaApruebaRechaza' , 'tipoObs', 'estado'];
    displayedColumnLote: string[] = ['opcion', 'numeroLote', 'columna', 'datoInicial', 'datoFinal', 'observador', 'usuarioDatoFinal', 'fechaRegistro',  'fechaSolventacion', 'fechaApruebaRechaza', 'tipoObs', 'estado'];

    expandedElement: Observacion = new Observacion();
    compuertaEvento: ProcesoNodo = new ProcesoNodo();

    ESTATUS = ConstModule; // Constantes de estatus de la observacion.
    MODULO = ConstModule; // Constantes de MODULOS.
    listaPaquetes: PaqueteModuloObservacionDto[] = [];
    paqueteSeguimientoSend: AnuenciaObservacionPaquete = new AnuenciaObservacionPaquete();
    anuenciaSeguimiento: Anuencia = new Anuencia();
    listaAnuencia: Observacion[] = [];
    listaLote: Observacion [] = [];
    listaAnuenciaDocumento: Observacion [] = [];
    listaSubCatDocumento: Observacion [] = [];
    checkAnuencia = false;
    checkLote = false;
    checkDoc = false;
    checkSubCat = false;

    activarFiltroAnuencia = false;
    activarFiltroLote = false;
    activarFiltroDoc = false;
    activarFiltroSubCat = false;

    columnaSeleccionadoAnuencia: any;
    estatusSeleccionadoAnuencia: any;

    columnaSeleccionadoLote: any;
    estatusSeleccionadoLote: any;

    columnaSeleccionadoDoc: any;
    estatusSeleccionadoDoc: any;

    columnaSeleccionadoSubCat: any;
    estatusSeleccionadoSubCat: any;
    usuarioSolicitante: Usuario = new Usuario();

    listaEstatus: object[] = [
        {codigo: 'SOLVENTADA', formatoSalida: 'Solventada'},
        {codigo: 'APROBADA', formatoSalida: 'Aprobada'},
        {codigo: 'RECHAZADA', formatoSalida: 'Rechazada'},
        {codigo: 'OBSERVADO', formatoSalida: 'Observado'},
        {codigo: 'REOBSERVADO', formatoSalida: 'Reobservado'},
        {codigo: 'MODIFICADO', formatoSalida: 'Modificado'},
    ];

    // Lista de paquetes de observaciones agrupadas.

    ngOnInit() {
        this.consultaAnuencia(this.paramObservacionDetalle.anuencia.id);
        this.obtenerColumnasObservadas(true);
    }

    // Metodo para obtener la configuracion y observacin de una columna.
    obtenerColumnasObservadas(baderaInit: boolean): void {

        this.observacionService.obtenerObservacionesColumnas(this.paramObservacionDetalle.anuencia.id).subscribe((response) => {
                if (response) {

                    this.listaPaquetes = response;

                    if (this.listaPaquetes.length > 0) {
                        this.procesaListaParaFiltro();
                        this.listaPaquetes.sort((a, b): number => {
                            if (a.paquete.id > b.paquete.id) {
                                return -1;
                            } else if (a.paquete.id > b.paquete.id) {
                                return 1;
                            } else {
                                return 0;
                            }
                        });

                        if (this.listaPaquetes !== undefined && this.listaPaquetes.length === 1) {
                            this.poblarDataSourceGeneric(this.listaPaquetes[0], baderaInit);
                        } else {
                            let validar = false;

                            this.listaPaquetes.forEach(data => {
                                if (data.paquete.estatusPaquete !== this.ESTATUS.ESTATUS_OBSERVACION_REVISADA) {
                                    validar = true;
                                    this.poblarDataSourceGeneric(data, baderaInit);
                                }
                            });

                            if (!validar) {
                                this.poblarDataSourceGeneric(this.listaPaquetes[0], baderaInit);
                            }
                        }
                    } else {
                        Swal.fire({
                            type: 'success',
                            // tslint:disable-next-line:max-line-length
                            text: 'No se encontraron observaciones para la anuencia ' + this.paramObservacionDetalle.anuencia.folioInternoSolicitud,
                            position: 'top',
                        });
                    }
                }
            }, error => {
                alert(error);
            }
        );
    }

    public procesaCambioPaquete(cargaInicial: boolean, paquete: any): void {
        if (cargaInicial) {
            this.listaPaquetes.forEach(data => {

                if (data.paquete.estatusPaquete === this.ESTATUS.ESTATUS_OBSERVACION_REGISTRADA) {

                    this.paqueteSeleccionado = data;
                    this.listaAnuencia = data.listaAnuencia;

                    this.listaAnuenciaObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaAnuencia, null));

                    this.listaLote = data.listaLote;
                    this.listaLotesObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaLote, 'LOTE'));

                    this.listaAnuenciaDocumento = data.listaAnuenciaDocumento;
                    // tslint:disable-next-line:max-line-length
                    this.listaAnuDocObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaAnuenciaDocumento, null));

                    this.listaSubCatDocumento = data.listaSubCatDocumento;
                    // tslint:disable-next-line:max-line-length
                    this.listaInsuDocObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaSubCatDocumento, null));


                }
            });
        }
    }

    public sortListaObservacion(listaObservacion: Observacion[], pivote): Observacion[] {
        if (listaObservacion !== undefined) {

            if (pivote != null && pivote === 'LOTE') {
                listaObservacion.sort((a, b): number => {
                    if (a.anuenciaObservacion.idAnuenciaLote < b.anuenciaObservacion.idAnuenciaLote) {
                        return -1;
                    } else if (a.anuenciaObservacion.idAnuenciaLote > b.anuenciaObservacion.idAnuenciaLote) {
                        return 1;
                    } else {
                        return 0;
                    }
                });
            } else {
                listaObservacion.sort((a, b): number => {
                    if (a.anuenciaObservacion.fechaRegistro < b.anuenciaObservacion.fechaRegistro) {
                        return -1;
                    } else if (a.anuenciaObservacion.fechaRegistro > b.anuenciaObservacion.fechaRegistro) {
                        return 1;
                    } else {
                        return 0;
                    }
                });
            }

        }

        return listaObservacion;
    }

    poblarDataSourceGeneric(observaciones: PaqueteModuloObservacionDto, banderaInit: boolean): void {
        this.paqueteSeleccionado = observaciones;

        this.listaAnuencia = observaciones.listaAnuencia;
        this.listaAnuenciaObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaAnuencia, null));
        this.listaAnuenciaObsDataSource.sort = this.sortAnuObs.toArray()[0];
        this.listaAnuenciaObsDataSource.paginator = this.paginatorAnuObs.toArray()[0];

        // tslint:disable-next-line:max-line-length
        this.listaAnuenciaDocumento = observaciones.listaAnuenciaDocumento;
        this.listaAnuDocObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaAnuenciaDocumento, null));
        this.listaAnuDocObsDataSource.sort = this.sortAnuDoc.toArray()[1];
        this.listaAnuDocObsDataSource.paginator = this.paginatorAnuDoc.toArray()[1];

        this.listaLote = observaciones.listaLote;
        this.listaLotesObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaLote, null));
        this.listaLotesObsDataSource.sort = this.sortLote.toArray()[2];
        this.listaLotesObsDataSource.paginator = this.paginatorLote.toArray()[2];

        // tslint:disable-next-line:max-line-length
        this.listaSubCatDocumento = observaciones.listaSubCatDocumento;
        this.listaInsuDocObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaSubCatDocumento, null));
        this.listaInsuDocObsDataSource.sort = this.sortAnuLoteDoc.toArray()[3];
        this.listaInsuDocObsDataSource.paginator = this.paginatorLoteDoc.toArray()[3];

        if (banderaInit) {
            // tslint:disable-next-line:max-line-length
            if (this.paqueteSeleccionado.paquete.estatusPaquete === this.ESTATUS.ESTATUS_OBSERVACION_SOLVENTADA && this.permisoService.getPermission('CAPTURA' , 'RECIBIR_OBSERVACIONES_SOLVENTADAS')) {
                this.actualizarPaquete(this.ESTATUS.ESTATUS_OBSERVACION_REVISADA);
            } else {
                if (this.permisoService.getPermission('CAPTURA' , 'RECIBIR_OBSERVACIONES')) {
                    this.controlarRecibirObservaciones();
                }
            }
        }
    }

    selectPaquete(paquete1: PaqueteModuloObservacionDto,
                  paquete2: PaqueteModuloObservacionDto) {

        if (paquete1 == null || paquete2 == null) {
            return false;
        }
        return paquete1.paquete.formatoSalidaEstatus === paquete2.paquete.formatoSalidaEstatus;
    }

    actualizarGenerico(estatus: string): void {
        let mensaje = '';

        if (estatus === this.ESTATUS.ESTATUS_OBSERVACION_ENVIADA) {
            mensaje = 'Confirmación para el envio de observacion(es).';
        } else if (estatus === this.ESTATUS.ESTATUS_OBSERVACION_SOLVENTADA) {
            mensaje = 'Confirmación para el envio de observacion(es) Solventada(as)';
        }

        // this.actualizarPaquete(estatus);

        if (this.validacionCambioEstatusPaquete(estatus)) {
                Swal.fire({
                    text: mensaje,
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
                        this.actualizarPaquete(estatus);
                    }
                });
        }
    }

    actualizarPaquete(estatus: string): void {

        if (this.validacionCambioEstatusPaquete(estatus)) {
            const usuario = sessionStorage.getItem('user');

            let paqueteActualizar: AnuenciaObservacionPaquete = new AnuenciaObservacionPaquete();

            // @ts-ignore
            paqueteActualizar = this.paqueteSeleccionado.paquete;

            if (estatus === this.ESTATUS.ESTATUS_OBSERVACION_ENVIADA) {
                paqueteActualizar.estatusPaquete = estatus;
                paqueteActualizar.usuarioEnvio = usuario;
                paqueteActualizar.compuerta = this.compuertaEvento;
                paqueteActualizar.codigoEvento = this.ESTATUS.ENVIO_OBSERVACIONES;

                this.observacionService.actualizarPaquete(paqueteActualizar).subscribe(response => {
                    if (response) {
                      let mensaje = "";
                      if (this.anuenciaSeguimiento.tipoAnuenciaDto.codigo == 'DICTAMEN'){
                        mensaje = "Notificación SIATICS: Dictamen Técnico " + this.anuenciaSeguimiento.numeroAnuencia  + " Con Observaciones.";
                      }else{
                         mensaje = "Notificación SIATICS: Visto Bueno " + this.anuenciaSeguimiento.numeroAnuencia  + " Con Observaciones.";
                      }
                      let asunto = "Notificación SIATICS";
                        /*enviar correo - mensaje */
                        if (this.usuarioSolicitante.telefonoVerificado){
                          this.firmaService.obtenerToken().subscribe((dataToken2) => {
                          this.periodoAdministracionService.verificaNumeroTelefonico(this.usuarioSolicitante.nombreCompleto,
                             this.usuarioSolicitante.curp, this.usuarioSolicitante.telefono, mensaje, "anuencias",
                             dataToken2.access_token).subscribe(
                             (dataVerifica) => {
                                console.log("succes envia sms");
                                this.alertWorkingService.cerrarAlertWorking();
                             }, error => {
                               this.alertWorkingService.cerrarAlertWorking();
                               console.log("error envia sms");
                               }
                           );
                           }, error => {
                             this.alertWorkingService.cerrarAlertWorking();
                             Swal.fire({ type: 'warning', text: error.error.error_description, position: 'top' });
                           });
                        }
                        if (this.usuarioSolicitante.correoVerificado || this.usuarioSolicitante.correoInstitucionalVerificado){
                          let email = this.usuarioSolicitante.correoinstitucional;
                          if (email == null || email == undefined || email == ""){
                             email = this.usuarioSolicitante.correo;
                          }
                          if (this.anuenciaSeguimiento.tipoAnuenciaDto.codigo == 'DICTAMEN'){
                             mensaje = "Dictamen Técnico " + this.anuenciaSeguimiento.numeroAnuencia  + " Con Observaciones.";
                          }else{
                              mensaje = "Visto Bueno " + this.anuenciaSeguimiento.numeroAnuencia  + " Con Observaciones.";
                          }
                          this.firmaService.obtenerToken().subscribe((dataToken2) => {
                          this.periodoAdministracionService.verificacionByEmail(email,asunto, mensaje,
                            "NOTIFICACION", dataToken2.access_token).subscribe(
                             (dataVerifica) => {
                                console.log("succes envia mail");
                                this.alertWorkingService.cerrarAlertWorking();
                             }, error => {
                               this.alertWorkingService.cerrarAlertWorking();
                               console.log("error envia mail");
                               }
                           );
                           }, error => {
                             this.alertWorkingService.cerrarAlertWorking();
                             Swal.fire({ type: 'warning', text: error.error.error_description, position: 'top' });
                           });
                        }
                        Swal.fire({
                            type: 'success',
                            text: 'Las observaciones han sido ' + response.formatoSalidaEstatus,
                            position: 'top',
                        });

                        if (response.estatusPaquete === this.ESTATUS.ESTATUS_OBSERVACION_ENVIADA) {
                            this.actualizarActividad(response);
                        }

                        this.obtenerColumnasObservadas(false);
                    }
                }, err => {//error => err =>
                    Swal.fire({
                        type: 'error',
                        title: 'Error',
                        position: 'top',
                        text: err.message
                    });
                });

            } else if (estatus === this.ESTATUS.ESTATUS_OBSERVACION_SOLVENTADA ||
                estatus === this.ESTATUS.ESTATUS_OBSERVACION_REVISADA ) {

                if (estatus === this.ESTATUS.ESTATUS_OBSERVACION_SOLVENTADA) {
                    paqueteActualizar.usuarioSolventa = usuario;
                } else {
                    paqueteActualizar.usuarioAprueba = usuario;
                }
                paqueteActualizar.cambioEstatus = estatus;

                this.paqueteSeguimientoSend = paqueteActualizar;
                this.anuenciaSeguimientoSend = this.anuenciaSeguimiento;


                if (this.anuenciaSeguimiento.proceso !== undefined) {
                   const actividades = this.anuenciaSeguimiento.proceso.procesoNodos.sort((a, b): number => {
                        if (a.id < b.id) {
                            return 1;
                        }
                        if (a.id > b.id) {
                            return -1;
                        }
                        return 0;
                    }).filter(item => {
                        return item.nodoDto.codigoNodoTipo === 'ACTIVIDAD';
                    });

                   const actividadPendiente = actividades.find(item => {
                        return item.codigoUsuarioRealiza == null
                            && item.fechaRealiza == null
                            && item.nodoDto.codigoNodoTipo === 'ACTIVIDAD';
                    });

                   if (actividadPendiente != null) {
                        this.abrirModalSeguimiento.emit(this.paqueteSeguimientoSend);
                    }
                }
            }
        }
    }

    capturarJustiticacion(observacion: AnuenciaObservacion) {
        Swal.fire({
            text: 'Capturar Justificación',
            input: 'textarea',
            inputValue: observacion.justificacion,
            inputAttributes: {
                autocapitalize: 'off'
            },
            showCancelButton: true,
            confirmButtonText: 'Registrar',
            showLoaderOnConfirm: true,
            width: 500,
            position: 'top',
            preConfirm: (data) => {
                if (data !== null && data !== undefined && data !== '' && !(data === observacion.justificacion)) {
                    observacion.justificacion = data;
                    observacion.codigoEstatusObservacion = this.ESTATUS.ESTATUS_OBSERVACION_SOLVENTADA;

                    this.actualizarObservacion(observacion);
                }
            }
        });
    }

    validacionCambioEstatusPaquete(ESTATUS: string): boolean {
        if (ESTATUS === this.ESTATUS.ESTATUS_OBSERVACION_SOLVENTADA) {

            const validarAnuencia = this.encontrarImpedirTransaccion(this.MODULO.ANUENCIA, this.paqueteSeleccionado.listaAnuencia);

            // @ts-ignore
            if (!validarAnuencia) {
                this.lanzarMensajeEjecion('Es necesario solventar algunas observaciones de la Anuencia');

                return false;
            }
            const validarLote = this.encontrarImpedirTransaccion(this.MODULO.ANUENCIA_LOT, this.paqueteSeleccionado.listaLote);

            if (!validarLote) {
                this.lanzarMensajeEjecion('Es necesario solventar algunas observaciones del  apartado de lotes de la anuencia.');
                return false;
            }
            const validarDoc = this.encontrarImpedirTransaccion(this.MODULO.ANUENCIA_DOC, this.paqueteSeleccionado.listaAnuenciaDocumento);

            if (!validarDoc) {
                this.lanzarMensajeEjecion('Es necesario solventar algunas observaciones del  apartado de documentos de la anuencia.');
                return false;
            }
            const validarInsDoc = this.encontrarImpedirTransaccion(this.MODULO.ANUENCIA_SUB_CAT_DOC, this.paqueteSeleccionado.listaSubCatDocumento);

            if (!validarInsDoc) {
                this.lanzarMensajeEjecion('Es necesario solventar algunas observaciones del Insumo Documento.');
                return false;
            }

            return true;
        } else {
            return true;
        }
    }

    encontrarImpedirTransaccion(modulo: string, listaObservacionGeneric: Observacion[]): boolean {

        let validar = true;

        if (listaObservacionGeneric !== undefined) {
           if (modulo === this.MODULO.ANUENCIA_LOT){
                listaObservacionGeneric.forEach(data => {
                    if ((data.anuenciaObservacion.datoFinal === null || data.anuenciaObservacion.datoInicial === data.anuenciaObservacion.datoFinal) &&
                        (data.anuenciaObservacion.justificacion === null || data.anuenciaObservacion.justificacion === '')) {
                        // @ts-ignore
                      validar = false;
                  }
                });
            }else{
                listaObservacionGeneric.forEach(data => {
                    if ((data.anuenciaObservacion.datoFinal === null || data.anuenciaObservacion.datoFinal === '') &&
                        (data.anuenciaObservacion.justificacion === null || data.anuenciaObservacion.justificacion === '')) {
                        // @ts-ignore
                        validar = false;
                    }
                });
            }
        }

        return validar;
    }

    lanzarMensajeEjecion(mensaje: string) {
        Swal.fire({
            type: 'info',
            position: 'top',
            text: mensaje,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
        });
    }

    /**
     * Metodo para actualizar una observacion.
     */
    actualizarObservacion(observacion: AnuenciaObservacion) {
        this.observacionService.actualizarObservacion(observacion).subscribe((response) => {
                if (response != null) {

                    Swal.fire({
                        type: 'success',
                        position: 'top',
                        text: 'La observacion se actualizó correctamente.',
                        width: 500,
                    });
                    this.obtenerColumnasObservadas(false);
                }
            },
            err => {
                Swal.fire({
                    position: 'top',
                    type: 'error',
                    title: 'Error',
                    text: err.message
                });
            });
    }

    onOptionsSelected($event, paqueteSeleccionado) {
      this.poblarDataSourceGeneric(paqueteSeleccionado, false);
    }

    cerrarModal() {
        this.anuenciaService.obtenerAnuencia(this.paramObservacionDetalle.anuencia.id).subscribe(
            (data) => {
                this.anuenciaSeguimiento = data;
                this.refreshDataSourceBandejaReceive.emit(this.anuenciaSeguimiento);
                this.modalObservacionDetalle.cerrarModal();
            }
        );
    }

    /**
     * Funcion  generica para el envio de pametros para la alta de obsevacion.
     * @param ANUENCIA
     * @param ANUENCIA_JUST
     * @param idEntidadGenerica
     * @param datoInicial
     */
    openReorservacion(modulo: string, columna: string, idEntidadGenerica: number, datoFinal: any, datoInicial, observacion: AnuenciaObservacion) {

        const paqueteEnviado = this.listaPaquetes.find(item => {
            return item.paquete.estatusPaquete === this.ESTATUS.ESTATUS_OBSERVACION_ENVIADA;
        });

        if ( paqueteEnviado != null) {
            Swal.fire({
                type: 'info',
                position: 'top',
                text: 'Actualmente tiene observaciones enviadas y no podra generar hasta que hayan sido solventadas.',
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500,
            });

            return;
        }
        // Envio de parametros para la alta o edicion de una columna a observar.
        this.paramObservacionSend = new ParamObservacion();
        this.paramObservacionSend.modulo = modulo;
        this.paramObservacionSend.columna = columna;
        this.paramObservacionSend.idEntidadGenerica = idEntidadGenerica;
        this.paramObservacionSend.datoInicial = datoFinal !== null ? datoFinal : datoInicial;
        this.paramObservacionSend.anuencia = this.paramObservacionDetalle.anuencia;
        this.paramObservacionSend.observacion = observacion;
        this.paramObservacionSend.eventoPivote = this.ESTATUS.ESTATUS_OBSERVACION_REOBSERVADO;

        this.modalObservacion.abrirModal();
    }

    refresObservaciones($event) {
        this.obtenerColumnasObservadas(false);
    }

    obtenerCompuerta(anuencia: Anuencia): void {
        const compuertaPendiente = anuencia.proceso.procesoNodos.find(item => {
            return item.codigoUsuarioValida == null
                && item.fechaValida == null
                && item.nodoDto.codigoNodoTipo === this.ESTATUS.COMPUERTA
                && item.codigoTipoCompuerta === this.ESTATUS.BASADA_EVENTOS;
        });

        if (compuertaPendiente != null) {
            this.compuertaEvento = compuertaPendiente;
        } else {
            this.compuertaEvento = new ProcesoNodo();
        }
    }

    actualizarActividad(response: AnuenciaObservacionPaquete): void {
        const Toast = Swal.mixin({
            toast: true,
            position: 'bottom-end',
            showConfirmButton: false,
            timer: 3000
        });

     /*   Toast.fire({
            type: 'success',
            title: 'La compuerta se validó correctamente'
        });*/

        const tareaEvento = response.proceso.procesoNodos.find(item => {
            return item.codigoUsuarioRealiza == null
                && item.fechaRealiza == null
                && item.nodoDto.codigoNodoTipo === this.ESTATUS.ACTIVIDAD;
        });

        if (tareaEvento) {
            this.procesoService.realizarActividad(tareaEvento, sessionStorage.getItem('user')).subscribe((response) => {
                if (response) {
                   /* Toast.fire({
                        type: 'success',
                        title: 'La actividadd se realizó correctamente'
                    });*/
                }
            }, error => {
                Toast.fire({
                    type: 'error',
                    title: 'Ocurrió un error al realizar la actividad'
                });
            });
        }
    }

    controlarRecibirObservaciones(): void {
        let actividades = [];

        if (this.anuenciaSeguimiento.proceso !== undefined) {
            actividades = this.anuenciaSeguimiento.proceso.procesoNodos.sort((a, b): number => {
                if (a.id < b.id) { return 1; }
                if (a.id > b.id) { return -1; }
                return 0;
            }).filter(item => {
                return item.nodoDto.codigoNodoTipo === 'ACTIVIDAD';
            });

            const actividadPendiente = actividades.find(item => {
                return item.codigoUsuarioRealiza == null
                    && item.fechaRealiza == null
                    && item.nodoDto.codigoNodoTipo === 'ACTIVIDAD';
            });

            if (actividadPendiente != null) {
                if (actividadPendiente.codigoAccion === this.ESTATUS.RECIBIR_OBSERVACIONES) {

                    this.procesoService.realizarActividad(actividadPendiente, sessionStorage.getItem('user')).subscribe(
                        (response) => {

                            Swal.fire({
                                position: 'top',
                                type: 'success',
                                text: 'La actividad de recepción de observaciones se realizo correctamente.',
                                showConfirmButton: true,
                                allowOutsideClick: false,
                                width: 500
                            });

                            // Generacion de notificacion
                            const notificacion: Notificacion = {
                                id: null,
                                fechaLectura: null,
                                fechaRegistro: null,
                                remitente: sessionStorage.getItem('user'),
                                destinatario: 'recepcionista_SA',
                                mensaje: actividadPendiente.nodoDto.descripcion,
                                codigoEstatusAnuencia: this.paramObservacionDetalle.anuencia.estatusAnuenciaDto.codigo,
                                formatoSalidaEstatus: null,
                                idAnuencia: this.paramObservacionDetalle.anuencia.id,
                                folioInterno: null
                            };

                            this.usuarioService.guardarNotificacion(notificacion).subscribe((response) => {

                            });
                        }, error => {
                            Swal.fire({
                                position: 'top',
                                type: 'error',
                                text: 'Ocurrió un error al realizar la actividad',
                                footer: error.message,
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

    consultaAnuencia(idAnuencia: number): void {
        this.anuenciaService.obtenerAnuencia(idAnuencia).subscribe(
            (data) => {
                this.anuenciaSeguimiento = data;
                /* usuario con telefono - correo verificado */
                this.usuarioService.obtenerUsuarioSesion(this.anuenciaSeguimiento.usuarioSolicitante).subscribe((response) => {
                  this.usuarioSolicitante = response;
                });                
                this.obtenerCompuerta( this.anuenciaSeguimiento);
            }, error => {
                Swal.fire({
                    position: 'top',
                    type: 'error',
                    text: 'Ocurrió un error al consultar la anuencia',
                    footer: error.message,
                    showConfirmButton: true,
                    allowOutsideClick: false,
                    width: 500
                });
            }
        );
    }

    actualizarObservacionesMasivo(listaObservaciones: AnuenciaObservacion[], estatus: string, modulo: string): void {
        this.observacionService.actualizarObservacionMasivo(listaObservaciones, this.paqueteSeleccionado.paquete.id, estatus).subscribe((data) => {
            if (data != null) {
                Swal.fire({
                    position: 'top',
                    type: 'success',
                    text: estatus === this.ESTATUS.ESTATUS_OBSERVACION_APROBADA ? 'Las observacion(es) fueron Aprobada(s)' : 'Las observacion(es) fueron Rechazada(s)',
                    showConfirmButton: true,
                    allowOutsideClick: false,
                    width: 500
                });
                if (data != null && data.length > 0) {
                    this.refreshTableObservaciones(data, modulo);
                }
            }
        });
    }

    aprobarRechazarObservaciones(modulo: string, estatus: string) {
        if (modulo === this.MODULO.ANUENCIA) {

            const listaAnuencia = this.listaAnuencia.filter(item => {
                return item.checked === true;
            });

            if (listaAnuencia !== undefined && listaAnuencia !== null && listaAnuencia.length === 0) {
                this.mensajeValidacionGeneric();
                return;
            } else {
               this.controlConfirmacion(listaAnuencia, modulo, estatus);
            }
        } else if (modulo === this.MODULO.ANUENCIA_LOT) {
            const listaLote = this.listaLote.filter(item => {
                return item.checked === true;
            });

            if (listaLote !== undefined && listaLote !== null && listaLote.length === 0) {
                this.mensajeValidacionGeneric();
                return;
            } else {
                this.controlConfirmacion(listaLote, modulo, estatus);
            }
        } else if (modulo === this.MODULO.ANUENCIA_DOC) {
            const listaAnuenciaDoc = this.listaAnuenciaDocumento.filter(item => {
                return item.checked === true;
            });

            if (listaAnuenciaDoc !== undefined && listaAnuenciaDoc !== null && listaAnuenciaDoc.length === 0) {
                this.mensajeValidacionGeneric();
                return;
            } else {
                this.controlConfirmacion(listaAnuenciaDoc, modulo, estatus);
            }
        } else if (modulo === this.MODULO.ANUENCIA_SUB_CAT_DOC) {
            const listaAnuenciaSub = this.listaSubCatDocumento.filter(item => {
                return item.checked === true;
            });

            if (listaAnuenciaSub !== undefined && listaAnuenciaSub !== null && listaAnuenciaSub.length === 0) {
                this.mensajeValidacionGeneric();
                return;
            } else {
                this.controlConfirmacion(listaAnuenciaSub, modulo, estatus);
            }
        }
    }

    controlConfirmacion(listaObservaciones: Observacion[], modulo: string, estatus: string): void {

        Swal.fire({
            text: estatus === this.ESTATUS.ESTATUS_OBSERVACION_APROBADA ? 'Confirmación la Aprobación  de las observación(es)?' : 'Confirmación del Rechazo de las observación(es)?',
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
                this.actualizarObservacionesMasivo(this.getObservaciones(listaObservaciones), estatus, modulo);
            }
        });

    }

    mensajeValidacionGeneric(): void {
        Swal.fire({
            type: 'info',
            position: 'top',
            text: 'No se ha seleccionado observaciones.',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
        });
    }

    getObservaciones(observaciones: Observacion[]): AnuenciaObservacion[] {
        const listaObservacionesSave: AnuenciaObservacion[] = [];
        observaciones.forEach(data => {
            listaObservacionesSave.push(data.anuenciaObservacion);
        });

        return listaObservacionesSave;
    }

    refreshTableObservaciones(observaciones: AnuenciaObservacion[], modulo: string): void {
        if (modulo === this.MODULO.ANUENCIA) {

            observaciones.forEach(observacion => {
                this.listaAnuencia.forEach(item => {
                    item.checked = false;

                    if (item.anuenciaObservacion.id === observacion.id) {
                        Object.assign(item.anuenciaObservacion, observacion);
                    }
                });
            });

            this.checkAnuencia = false;
        } else if (modulo === this.MODULO.ANUENCIA_LOT) {
            observaciones.forEach(observacion => {
                this.listaLote.forEach(item => {
                    item.checked = false;

                    if (item.anuenciaObservacion.id === observacion.id) {
                        Object.assign(item.anuenciaObservacion, observacion);
                    }
                });
            });

            this.checkLote = false;
        } else if (modulo === this.MODULO.ANUENCIA_DOC) {
            observaciones.forEach(observacion => {
                this.listaAnuenciaDocumento.forEach(item => {
                    item.checked = false;

                    if (item.anuenciaObservacion.id === observacion.id) {
                        Object.assign(item.anuenciaObservacion, observacion);
                    }
                });
            });

            this.checkDoc = false;
        } else if (modulo === this.MODULO.ANUENCIA_SUB_CAT_DOC) {

            observaciones.forEach(observacion => {
                this.listaSubCatDocumento.forEach(item => {
                    item.checked = false;

                    if (item.anuenciaObservacion.id === observacion.id) {
                        Object.assign(item.anuenciaObservacion, observacion);
                    }
                });
            });

            this.checkSubCat = false;
        }
    }

    irAnuencia() {

      this.anuenciaService.obtenerAnuencia(this.paramObservacionDetalle.anuencia.id).subscribe(
          (data) => {
              this.anuenciaSeguimiento = data;
              this.refreshDataSourceBandejaReceive.emit(this.anuenciaSeguimiento);
              this.modalObservacionDetalle.cerrarModal();
              this.router.navigate(['anuencia',  this.paramObservacionDetalle.anuencia.id]);
          });
    }

    checkAllAnuencia() {
        if (!this.checkAnuencia) {
            this.checkAnuencia = true;
        } else {
            this.checkAnuencia = false;
        }
        this.listaAnuencia.forEach(item => {
            if (item.anuenciaObservacion.codigoEstatusObservacion !== 'REOBSERVADO') {
                item.checked = this.checkAnuencia;
            }

        });
    }

    checkAllLote() {
        if (!this.checkLote) {
            this.checkLote = true;
        } else {
            this.checkLote = false;
        }
        this.listaLote.forEach(item => {
            if (item.anuenciaObservacion.codigoEstatusObservacion !== 'REOBSERVADO') {
                item.checked = this.checkLote;
            }
        });
    }

    checkAllDoc() {
        if (!this.checkDoc) {
            this.checkDoc = true;
        } else {
            this.checkDoc = false;
        }
        this.listaAnuenciaDocumento.forEach(item => {

            if (item.anuenciaObservacion.codigoEstatusObservacion !== 'REOBSERVADO') {
                item.checked = this.checkDoc;
            }
        });
    }

    checkAllSubCat() {
        if (!this.checkSubCat) {
            this.checkSubCat = true;
        } else {
            this.checkSubCat = false;
        }
        this.listaSubCatDocumento.forEach(item => {
            if (item.anuenciaObservacion.codigoEstatusObservacion !== 'REOBSERVADO') {
                item.checked = this.checkSubCat;
            }
        });
    }

    procesaListaParaFiltro(): void {
        this.listaAnuenciaFiltro = [];
        this.listaLoteFiltro = [];
        this.listaAnuenciaDocumentoFiltro = [];
        this.listaSubCatDocumentoFiltro = [];


        this.listaColumnaFiltroAnuencia = [];
        this.listaColumnaFiltroLote = [];
        this.listaColumnaFiltroDocumento = [];
        this.listaColumnaFiltroSubCatDocumen = [];

        this.listaPaquetes.forEach(paque => {

            if (paque.listaAnuencia.length > 0) {
                paque.listaAnuencia.forEach(obse => {
                    this.listaAnuenciaFiltro.push(obse);

                    const tablaFilterAnuencia = this.listaColumnaFiltroAnuencia.find(item => {
                        return item.columna === obse.tablaColumna.columna;
                    });

                    if (tablaFilterAnuencia == null) {
                        this.listaColumnaFiltroAnuencia.push(obse.tablaColumna);
                    }
                });
            }

            if (paque.listaLote.length > 0) {
                paque.listaLote.forEach(obse => {
                    this.listaLoteFiltro.push(obse);

                    const tablaFilterLote = this.listaColumnaFiltroLote.find(item => {
                        return item.columna === obse.tablaColumna.columna;
                    });

                    if (tablaFilterLote == null) {
                        this.listaColumnaFiltroLote.push(obse.tablaColumna);
                    }
                });
            }

            if (paque.listaAnuenciaDocumento.length > 0) {
                paque.listaAnuenciaDocumento.forEach(obse => {

                    this.listaAnuenciaDocumentoFiltro.push(obse);

                    const tablaFilterDocumento = this.listaColumnaFiltroDocumento.find(item => {
                        return item.columna === obse.tablaColumna.columna;
                    });

                    if (tablaFilterDocumento == null) {
                        this.listaColumnaFiltroDocumento.push(obse.tablaColumna);
                    }

                });
            }

            if (paque.listaSubCatDocumento.length > 0) {
                paque.listaSubCatDocumento.forEach(obse => {
                    this.listaSubCatDocumentoFiltro.push(obse);

                    const tablaFilterSubCat = this.listaColumnaFiltroSubCatDocumen.find(item => {
                        return item.columna === obse.tablaColumna.columna;
                    });

                    if (tablaFilterSubCat == null) {
                        this.listaColumnaFiltroSubCatDocumen.push(obse.tablaColumna);
                    }
                });
            }
        });
    }

    aplicarFiltro(estatus: string , columna: string, pivote: string): void {
        if (pivote === 'ANUENCIA') {
            let obseAnuecias = [];

            if (estatus != null && estatus !== '' && columna != null && columna !== '') {

                obseAnuecias = this.listaAnuenciaFiltro.filter(
                    obser => obser.tablaColumna.columna === columna  &&
                        obser.anuenciaObservacion.codigoEstatusObservacion === estatus);

            } else if (estatus != null && estatus !== '' && columna == null || columna === '') {

                obseAnuecias = this.listaAnuenciaFiltro.filter(
                    obser => obser.anuenciaObservacion.codigoEstatusObservacion === estatus);
            } else if (columna != null && columna !== '' && estatus == null || estatus === '') {

                obseAnuecias = this.listaAnuenciaFiltro.filter(
                    obser => obser.tablaColumna.columna === columna);
            }

            this.listaAnuenciaObsDataSource = new MatTableDataSource<Observacion>(obseAnuecias);
            this.listaAnuenciaObsDataSource.sort = this.sortAnuObs.toArray()[0];
            this.listaAnuenciaObsDataSource.paginator = this.paginatorAnuObs.toArray()[0];
        }

        if (pivote === 'LOTE') {
            let obseLote = [];

            if (estatus != null && estatus !== '' && columna != null && columna !== '') {
                obseLote = this.listaLoteFiltro.filter(
                    obser => obser.tablaColumna.columna === columna  &&
                        obser.anuenciaObservacion.codigoEstatusObservacion === estatus);

            } else if (estatus != null && estatus !== '' && columna == null || columna === '') {
                obseLote = this.listaLoteFiltro.filter(
                    obser => obser.anuenciaObservacion.codigoEstatusObservacion === estatus);
            } else if (columna != null && columna !== '' && estatus == null || estatus === '') {
                obseLote = this.listaLoteFiltro.filter(
                    obser => obser.tablaColumna.columna === columna);
            }

            this.listaLotesObsDataSource = new MatTableDataSource<Observacion>(obseLote);
            this.listaLotesObsDataSource.sort = this.sortLote.toArray()[2];
            this.listaLotesObsDataSource.paginator = this.paginatorLote.toArray()[2];

        }

        if (pivote === 'DOCUMENTO') {
            let obseDoc = [];

            if (estatus != null && estatus !== '' && columna != null && columna !== '') {
                obseDoc = this.listaAnuenciaDocumentoFiltro.filter(
                    obser => obser.tablaColumna.columna === columna  &&
                        obser.anuenciaObservacion.codigoEstatusObservacion === estatus);

            } else if (estatus != null && estatus !== '' && columna == null || columna === '') {
                obseDoc = this.listaAnuenciaDocumentoFiltro.filter(
                    obser => obser.anuenciaObservacion.codigoEstatusObservacion === estatus);
            } else if (columna != null && columna !== '' && estatus == null || estatus === '') {
                obseDoc = this.listaAnuenciaDocumentoFiltro.filter(
                    obser => obser.tablaColumna.columna === columna);
            }

            this.listaAnuDocObsDataSource = new MatTableDataSource<Observacion>(obseDoc);
            this.listaAnuDocObsDataSource.sort = this.sortAnuDoc.toArray()[1];
            this.listaAnuDocObsDataSource.paginator = this.paginatorAnuDoc.toArray()[1];
        }

        if (pivote === 'SUBCAT') {
            let obseSubCat = [];

            if (estatus != null && estatus !== '' && columna != null && columna !== '') {
                obseSubCat = this.listaSubCatDocumentoFiltro.filter(
                    obser => obser.tablaColumna.columna === columna  &&
                        obser.anuenciaObservacion.codigoEstatusObservacion === estatus);

            } else if (estatus != null && estatus !== '' && columna == null || columna === '') {
                obseSubCat = this.listaSubCatDocumentoFiltro.filter(
                    obser => obser.anuenciaObservacion.codigoEstatusObservacion === estatus);
            } else if (columna != null && columna !== '' && estatus == null || estatus === '') {
                obseSubCat = this.listaSubCatDocumentoFiltro.filter(
                    obser => obser.tablaColumna.columna === columna);
            }

            this.listaInsuDocObsDataSource = new MatTableDataSource<Observacion>(obseSubCat);
            this.listaInsuDocObsDataSource.sort = this.sortAnuLoteDoc.toArray()[3];
            this.listaInsuDocObsDataSource.paginator = this.paginatorLoteDoc.toArray()[3];
        }
    }

    limpiarFiltro(pivote: string): void {
        if (pivote === 'ANUENCIA') {

            this.listaAnuenciaObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaAnuencia, null));
            this.listaAnuenciaObsDataSource.sort = this.sortAnuObs.toArray()[0];
            this.listaAnuenciaObsDataSource.paginator = this.paginatorAnuObs.toArray()[0];

            this.columnaSeleccionadoAnuencia = null;
            this.estatusSeleccionadoAnuencia = null;
        } else if (pivote === 'LOTE') {

            this.listaLotesObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaLote, null));
            this.listaLotesObsDataSource.sort = this.sortLote.toArray()[2];
            this.listaLotesObsDataSource.paginator = this.paginatorLote.toArray()[2];

            this.columnaSeleccionadoLote = null;
            this.estatusSeleccionadoLote = null;

        } else if (pivote === 'DOCUMENTO') {

            this.listaAnuDocObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaAnuenciaDocumento, null));
            this.listaAnuDocObsDataSource.sort = this.sortAnuDoc.toArray()[1];
            this.listaAnuDocObsDataSource.paginator = this.paginatorAnuDoc.toArray()[1];

            this.columnaSeleccionadoDoc = null;
            this.estatusSeleccionadoDoc = null;
        } else if (pivote === 'SUBCAT') {

            this.listaInsuDocObsDataSource = new MatTableDataSource<Observacion>(this.sortListaObservacion(this.listaSubCatDocumento, null));
            this.listaInsuDocObsDataSource.sort = this.sortAnuLoteDoc.toArray()[3];
            this.listaInsuDocObsDataSource.paginator = this.paginatorLoteDoc.toArray()[3];

            this.columnaSeleccionadoSubCat = null;
            this.estatusSeleccionadoSubCat = null;
        }
    }

    iniciarFiltro(columnaSeleccionado: any, estatusSeleccionado: any, pivote: string) {
        this.aplicarFiltro( estatusSeleccionado != null ? estatusSeleccionado.codigo : null, columnaSeleccionado != null ? columnaSeleccionado.columna : null, pivote);
    }

    verFiltradoAnuencia(valor: boolean) {
        this.activarFiltroAnuencia = valor;
    }

    verFiltradoLote(valor: boolean) {
        this.activarFiltroLote = valor;
    }

    verFiltradoDoc(valor: boolean) {
        this.activarFiltroDoc = valor;
    }

    verFiltradoSubcat(valor: boolean) {
        this.activarFiltroSubCat = valor;
    }
}
