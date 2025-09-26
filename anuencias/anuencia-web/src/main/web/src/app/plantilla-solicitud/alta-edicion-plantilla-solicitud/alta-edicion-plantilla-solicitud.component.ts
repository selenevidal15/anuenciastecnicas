import {Component, EventEmitter, Input, OnInit, Output} from '@angular/core';
import {PlantillaSolicitud} from '../../model/plantilla-solicitud';
import {DomSanitizer, SafeResourceUrl} from '@angular/platform-browser';
import {AnuenciaService} from '../../services/anuencia.service';
import {ReporteService} from '../../services/reporte.service';
import {DatePipe} from '@angular/common';
import Swal from 'sweetalert2';
import {PlantillaSolicitudService} from '../../services/plantilla-solicitud.service';
import {ModalPlantillaSolicitudService} from './modal-plantilla-solicitud.service';
import {Usuario} from '../../model/usuario';
import {UsuarioService} from '../../services/usuario.service';
import {PlantillaOficioRespuestaConCopiaService} from '../../services/plantilla-oficio-respuesta-con-copia.service';
import {PlantillaOficioRespuestaConCopia} from '../../model/plantilla-oficio-respuesta-con-copia';

@Component({
    selector: 'app-alta-edicion-plantilla-solicitud',
    templateUrl: './alta-edicion-plantilla-solicitud.component.html',
    styleUrls: ['./alta-edicion-plantilla-solicitud.component.css']
})
export class AltaEdicionPlantillaSolicitudComponent implements OnInit {
    @Input() plantillaSolicitudReceive: PlantillaSolicitud = new PlantillaSolicitud();
    @Output() plantillaSolicitudSaved = new EventEmitter();
    plantillaSolicitud: PlantillaSolicitud = new PlantillaSolicitud();

    submitted: boolean;
    public habilitarVista = false;
    public pdfViewer: SafeResourceUrl;
    listaTipo: string[] = ['SOLICITUD_VISTOBUENO', 'SOLICITUD_DICTAMEN'];
    conCopiaActual: PlantillaOficioRespuestaConCopia = new PlantillaOficioRespuestaConCopia();
    conCopiasLista: PlantillaOficioRespuestaConCopia[] = [];
    submittedConCopia: boolean;
    modalAltaEdicionConCopia: boolean;

    usuarioNombre: any;
    usuarioDestinatario: any;
    usuarioAtencion: any;
    usuarioDestinatarioId: any;
    usuarioDestinatarioAtencioId: any;
    usuarios: Usuario[] = [];

    constructor(
        public modalPlantillaSolicitudService: ModalPlantillaSolicitudService,
        public plantillaSolicitudService: PlantillaSolicitudService,
        public anuenciaService: AnuenciaService,
        public reporteService: ReporteService,
        public datePipe: DatePipe,
        public sanitizer: DomSanitizer,
        private usuarioService: UsuarioService,
        public  conCopiaService: PlantillaOficioRespuestaConCopiaService,
    ) {
    }

    ngOnInit() {
        this.getPlantilloDictamenVb();
        this.consultarUsuario();
    }

    consultarUsuario(): void {

        this.usuarioService.obtenerUsuarios().subscribe(
            (data) => {
                if (data != null && data.length > 0) {
                    this.usuarios = data;

                    this.usuarios.sort((a, b): number => {
                        if (a.usuario > b.usuario) {
                            return 1;
                        }
                        if (a.usuario < b.usuario) {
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

    guardar(): void {

        this.plantillaSolicitudService.guardar(this.plantillaSolicitud).subscribe((data) => {
            if (data) {
                Swal.fire({
                    type: 'success',
                    // tslint:disable-next-line:max-line-length
                    text: 'La plantilla se guardo correctamente.',
                    position: 'top',
                });

                this.plantillaSolicitudSaved.emit(data);
                this.modalPlantillaSolicitudService.cerrarModal();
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
        this.plantillaSolicitudService.actualizar(this.plantillaSolicitud).subscribe((data) => {
            if (data) {
                Swal.fire({
                    type: 'success',
                    // tslint:disable-next-line:max-line-length
                    text: 'La plantilla se actualizó correctamente.',
                    position: 'top',
                });

                this.plantillaSolicitudSaved.emit(data);
                this.modalPlantillaSolicitudService.cerrarModal();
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

    getPlantilloDictamenVb(): void {

        if (this.plantillaSolicitudReceive != null && this.plantillaSolicitudReceive.id !== undefined && this.plantillaSolicitudReceive.id !== null) {

            this.plantillaSolicitudService.get(this.plantillaSolicitudReceive.id).subscribe((data) => {
                if (data) {
                    this.plantillaSolicitud = data;
                    this.usuarioDestinatario = this.plantillaSolicitud.usuarioDestinatario.tituloAbreviado + this.plantillaSolicitud.usuarioDestinatario.nombreCompleto;
                    this.usuarioAtencion = this.plantillaSolicitud.usuarioDestinatarioAtencion.tituloAbreviado + this.plantillaSolicitud.usuarioDestinatarioAtencion.nombreCompleto;
                    this.usuarioDestinatarioId =  this.plantillaSolicitud.usuarioDestinatario.id;
                    this.usuarioDestinatarioAtencioId = this.plantillaSolicitud.usuarioDestinatarioAtencion.id;

                    this.plantillaSolicitud.fechaInicioVigencia !== null && this.plantillaSolicitud.fechaInicioVigencia !== undefined ?
                        this.plantillaSolicitud.fechaInicioVigencia = this.datePipe.transform(data.fechaInicioVigencia, 'yyyy-MM-dd')
                        : this.plantillaSolicitud.fechaInicioVigencia = data.fechaInicioVigencia;

                    //this.verPrevioReporte();
                    this.listaConCopia();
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
    }

    verPrevioReporte() {
        this.reporteService.getSolicitudPrevio(this.plantillaSolicitudReceive.id).subscribe((data => {
            if (data) {

                const byteCharacters = atob(data.pdf);
                const byteNumbers = new Array(byteCharacters.length);
                for (let i = 0; i < byteCharacters.length; i++) {
                    byteNumbers[i] = byteCharacters.charCodeAt(i);
                }
                const byteArray = new Uint8Array(byteNumbers);
                const file = new Blob([byteArray], {type: 'application/pdf;base64'});
                this.pdfViewer = URL.createObjectURL(file);

                if (typeof this.pdfViewer === 'string') {
                    // this.sanitizer.bypassSecurityTrustResourceUrl(this.pdfViewer);
                    this.pdfViewer = this.sanitizer.bypassSecurityTrustResourceUrl(URL.createObjectURL(file));
                }
            }
        }));
    }

    onSumit() {
        if (this.plantillaSolicitud.id) {
            this.actualizar();
        } else {
            this.guardar();
        }
    }

    habilitarVistaPrevia() {
        this.habilitarVista = true;
        this.verPrevioReporte();
    }

    addUserDetinatario($event: Usuario) {
        if ($event.catalogoAreaAdministrativaDto != null) {
            this.plantillaSolicitud.usuarioDestinatario = $event;
            this.usuarioDestinatario = this.plantillaSolicitud.usuarioDestinatario.tituloAbreviado + this.plantillaSolicitud.usuarioDestinatario.nombreCompleto;
        } else {
            Swal.fire({
                type: 'info',
                position: 'top',
                text: 'El usuario seleccionado no tiene asignado una unidad administrativa revise por favor.',
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500,
            });
        }
    }

    addUserAtencion($event: any) {
        if ($event.catalogoAreaAdministrativaDto != null) {
            this.plantillaSolicitud.usuarioDestinatarioAtencion = $event;
            this.usuarioAtencion = this.plantillaSolicitud.usuarioDestinatarioAtencion.tituloAbreviado + this.plantillaSolicitud.usuarioDestinatarioAtencion.nombreCompleto;
        } else {
            Swal.fire({
                type: 'info',
                position: 'top',
                text: 'El usuario seleccionado no tiene asignado una unidad administrativa revise por favor.',
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500,
            });
        }
    }

    onUsuarioSelectedUsuarioDestinario($event: any) {
        if (this.usuarioDestinatarioId != null && this.usuarioDestinatarioId !== undefined) {
            const usuarioSelect: Usuario = this.usuarios.find(item => {
                return item.id === this.usuarioDestinatarioId;
            });

            if (usuarioSelect != null) {

                if (usuarioSelect.usuario != null) {
                    if (usuarioSelect.catalogoAreaAdministrativaDto != null) {
                        this.plantillaSolicitud.usuarioDestinatario = usuarioSelect;
                    } else {
                        this.usuarioDestinatarioId = null;

                        Swal.fire({
                            type: 'info',
                            position: 'top',
                            text: 'El usuario seleccionado no tiene asignado una unidad administrativa revise por favor.',
                            showConfirmButton: true,
                            allowOutsideClick: false,
                            width: 500,
                        });
                    }

                }
            }
        }
    }

    onUsuarioSelectedUsuarioDestinarioAtencion($event: any) {
        if (this.usuarioDestinatarioAtencioId != null && this.usuarioDestinatarioAtencioId !== undefined) {
            const usuarioSelect: Usuario = this.usuarios.find(item => {
                return item.id === this.usuarioDestinatarioAtencioId;
            });

            if (usuarioSelect != null) {

                if (usuarioSelect.usuario != null) {
                    if (usuarioSelect.catalogoAreaAdministrativaDto != null) {
                        this.plantillaSolicitud.usuarioDestinatarioAtencion = usuarioSelect;
                    } else {
                        this.usuarioDestinatarioAtencioId = null;

                        Swal.fire({
                            type: 'info',
                            position: 'top',
                            text: 'El usuario seleccionado no tiene asignado una unidad administrativa revise por favor.',
                            showConfirmButton: true,
                            allowOutsideClick: false,
                            width: 500,
                        });
                    }

                }
            }
        }
    }

    ocultarModalConCopia(): void {
        this.modalAltaEdicionConCopia = false;
        this.conCopiaActual = new PlantillaOficioRespuestaConCopia();
    }

    verModalConCopia(conCopia: PlantillaOficioRespuestaConCopia): void {
        if (conCopia !== null) {
            Object.assign(this.conCopiaActual, conCopia);
        } else {
            this.conCopiaActual = new PlantillaOficioRespuestaConCopia();
            this.conCopiaActual.orden = this.conCopiasLista.length + 1;
        }

        this.modalAltaEdicionConCopia = true;
    }

    guardarConCopia(conCopia: PlantillaOficioRespuestaConCopia): any {

        const indexPunto = conCopia.titulo.indexOf('.');

        if (indexPunto == null || indexPunto === -1 || indexPunto === undefined) {
            conCopia.titulo = conCopia.titulo.concat('.');
        }

        this.conCopiaService.guardar(conCopia).subscribe((response) => {
            // tslint:disable-next-line:ban-types
            let asigned = false;

            this.conCopiasLista.forEach(item => {
                if (item.id === response.id) {
                    Object.assign(item, response);
                    asigned = true;
                }
            });

            if (!asigned) {
                this.conCopiasLista.push(response);
            }

            Swal.fire({
                position: 'top',
                type: 'success',
                text: 'El registro se guardo correctamente',
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500
            });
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

    actualizarConCopia(conCopia: PlantillaOficioRespuestaConCopia): void {

        const indexPunto = conCopia.titulo.indexOf('.');

        if (indexPunto == null || indexPunto === -1 || indexPunto === undefined) {
            conCopia.titulo = conCopia.titulo.concat('.');
        }

        this.conCopiaService.actualizar(conCopia).subscribe((response) => {
            let asigned = false;

            this.conCopiasLista.forEach(item => {
                if (item.id === response.id) {
                    Object.assign(item, response);
                    asigned = true;
                }
            });

            Swal.fire({
                position: 'top',
                type: 'success',
                text: 'El registro actualizó correctamente',
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500
            });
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

    eliminarConCopia(conCopia: PlantillaOficioRespuestaConCopia): void {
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
                this.conCopiaService.eliminar(conCopia.id).subscribe(
                    (response) => {
                        this.listaConCopia();

                        Swal.fire({
                            position: 'top',
                            type: 'success',
                            text: 'El registro se eliminó correctamente',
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

    listaConCopia(): void {
        this.plantillaSolicitudService.listDefaultConCopia(this.plantillaSolicitud.id).subscribe(
            (response) => {
                this.conCopiasLista = response;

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

    /**
     * Metodo que guarda los con copia que se configuran por default en la solicitud.
     */
    onSumitConCopia() {
        if (this.conCopiaActual.id) {
            this.actualizarConCopia(this.conCopiaActual);
        } else {
            this.conCopiaActual.idPlantillaSolicitud = this.plantillaSolicitud.id;
            this.guardarConCopia(this.conCopiaActual);
        }
    }

    /**
     * Configuracion de titulo abreviado del con copia configurado.
     * @param $event
     */
    textRestriccion($event: KeyboardEvent) {
        this.conCopiaActual.titulo = this.conCopiaActual.titulo.replace(' ', '');
    }
}
