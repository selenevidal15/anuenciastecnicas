import {Component, EventEmitter, Input, OnInit, Output} from '@angular/core';
import {ModalAltaEdicionOficioService} from './modal-alta-edicion-oficio.service';
import {PlantillaOficioService} from '../../services/plantilla-oficio.service';
import Swal from 'sweetalert2';
import {PlantillaOficio} from '../../model/plantilla-oficio';
import {AnuenciaService} from '../../services/anuencia.service';
import {DatePipe} from '@angular/common';
import {ReporteService} from '../../services/reporte.service';
import {DomSanitizer, SafeResourceUrl} from '@angular/platform-browser';
import {Usuario} from '../../model/usuario';
import {PlantillaOficioRespuestaConCopia} from '../../model/plantilla-oficio-respuesta-con-copia';
import {PlantillaOficioRespuestaConCopiaService} from '../../services/plantilla-oficio-respuesta-con-copia.service';
import {FormControl} from '@angular/forms';
import {UsuarioService} from '../../services/usuario.service';
import {MatOptionSelectionChange} from '@angular/material';

@Component({
    selector: 'app-alta-edicion-oficio',
    templateUrl: './alta-edicion-oficio.component.html',
    styleUrls: ['./alta-edicion-oficio.component.css']
})
export class AltaEdicionOficioComponent implements OnInit {
    plantillaOficio: PlantillaOficio = new PlantillaOficio();
    submitted: boolean;
    submittedConCopia: boolean;
    modalAltaEdicionConCopia: boolean;
    habilitarVista = false;
    usuarioNombre: any;
    usuarios: Usuario[] = [];
    public pdfViewer: SafeResourceUrl;
    listaTipo: string[] = ['VISTOBUENO', 'DICTAMEN'];

    @Input() plantillaOficionReceive: PlantillaOficio = new PlantillaOficio();
    @Output() plantillaOficioSaved = new EventEmitter();

    searchUsuario: FormControl = new FormControl();
    conCopiaActual: PlantillaOficioRespuestaConCopia = new PlantillaOficioRespuestaConCopia();
    conCopiasLista: PlantillaOficioRespuestaConCopia[] = [];
    usuarioId: any;



    constructor(public modalAltaEdicionOficioService: ModalAltaEdicionOficioService,
                public plantillaOficioService: PlantillaOficioService,
                public anuenciaService: AnuenciaService,
                public reporteService: ReporteService,
                public datePipe: DatePipe,
                public sanitizer: DomSanitizer,
                public conCopiaService: PlantillaOficioRespuestaConCopiaService,
                private usuarioService: UsuarioService) {
    }

    ngOnInit() {
        this.getPlantilloOficio();
        this.consultarUsuario();
    }

    guardar(): void {
        this.plantillaOficio.idLogo = 1;
        this.plantillaOficioService.guardar(this.plantillaOficio).subscribe((data) => {
            if (data) {
                Swal.fire({
                    type: 'success',
                    // tslint:disable-next-line:max-line-length
                    text: 'La plantilla se guardo correctamente.',
                    position: 'top',
                });

                this.plantillaOficioSaved.emit(data);
                this.modalAltaEdicionOficioService.cerrarModal();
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
        this.plantillaOficioService.actualizar(this.plantillaOficio).subscribe((data) => {
            if (data) {
                Swal.fire({
                    type: 'success',
                    // tslint:disable-next-line:max-line-length
                    text: 'La plantilla se actualizo correctamente.',
                    position: 'top',
                });

                this.plantillaOficioSaved.emit(data);
                this.modalAltaEdicionOficioService.cerrarModal();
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

    getPlantilloOficio(): void {

        if (this.plantillaOficionReceive != null && this.plantillaOficionReceive.id !== undefined && this.plantillaOficionReceive.id !== null ) {

            this.plantillaOficioService.get(this.plantillaOficionReceive.id).subscribe((data) => {
                if (data) {
                    this.plantillaOficio = data;
                    this.usuarioNombre = this.plantillaOficio.usuario.tituloAbreviado + this.plantillaOficio.usuario.nombreCompleto;
                    this.usuarioId = this.plantillaOficio.usuario.id;

                    this.plantillaOficio.fechaInicioVigencia !== null && this.plantillaOficio.fechaInicioVigencia !== undefined ?
                        this.plantillaOficio.fechaInicioVigencia = this.datePipe.transform(data.fechaInicioVigencia, 'yyyy-MM-dd')
                        : this.plantillaOficio.fechaInicioVigencia = data.fechaInicioVigencia;

                    this.listaConCopia();
                    this.verPrevioReporte();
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
        this.reporteService.getOficioPrevio(this.plantillaOficio.id).subscribe((data => {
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
        if (this.plantillaOficio.id) {
            this.actualizar();
        } else {
            this.guardar();
        }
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

    onUsuarioSelected($event: any) {
        if (this.usuarioId != null && this.usuarioId !== undefined) {
            const usuarioSelect: Usuario = this.usuarios.find(item => {
                return item.id === this.usuarioId;
            });

            if (usuarioSelect != null) {

                if (usuarioSelect.usuario != null) {
                    if (usuarioSelect.catalogoAreaAdministrativaDto != null) {
                        this.plantillaOficio.usuario = usuarioSelect;
                    } else {
                        this.usuarioId = null;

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

    habilitarVistaPrevia() {
        this.habilitarVista = true;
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
            this.conCopiaService.list(this.plantillaOficio.id).subscribe(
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

    onSumitConCopia() {
            if (this.conCopiaActual.id) {
                this.actualizarConCopia(this.conCopiaActual);
            } else {
                this.conCopiaActual.idPlantillaOficio = this.plantillaOficio.id;
                this.guardarConCopia(this.conCopiaActual);
            }
    }

    textRestriccion($event: KeyboardEvent) {
        this.conCopiaActual.titulo = this.conCopiaActual.titulo.replace(' ', '');
    }
}
