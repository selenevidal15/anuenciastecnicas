import {Component, EventEmitter, Input, OnInit, Output} from '@angular/core';
import {ModalDictVbService} from './modal-dict-vb.service';
import {PlantillaDictamenVbService} from '../../services/plantilla-dictamen-vb.service';
import Swal from 'sweetalert2';
import {PlantillaDictamenVb} from '../../model/plantilla-dictamen-vb';
import {DomSanitizer, SafeResourceUrl} from '@angular/platform-browser';
import {AnuenciaService} from '../../services/anuencia.service';
import {ReporteService} from '../../services/reporte.service';
import {DatePipe} from '@angular/common';
import {Usuario} from '../../model/usuario';
import {UsuarioService} from '../../services/usuario.service';

@Component({
    selector: 'app-alta-edicion-dict-vb',
    templateUrl: './alta-edicion-dict-vb.component.html',
    styleUrls: ['./alta-edicion-dict-vb.component.css']
})
export class AltaEdicionDictVbComponent implements OnInit {
    plantillaDictamenVb: PlantillaDictamenVb = new PlantillaDictamenVb();

    folioVB: string;
    folioDic: string;
    @Input() plantillaDicVbReceive: PlantillaDictamenVb = new PlantillaDictamenVb();
    @Output() plantillaDicVbSaved = new EventEmitter();

    submitted: boolean;
    public habilitarVista = false;
    public pdfViewer: SafeResourceUrl;
    listaTipo: string[] = ['VISTOBUENO', 'DICTAMEN'];
    usuarios: Usuario[] = [];
    usuarioNombre: any;
    usuarioId: any;
    constateFolioVB: string;
    constateFolioDic: string;

    constructor(
        public modalDictVbService: ModalDictVbService,
        public plantillaDictamenVbService: PlantillaDictamenVbService,
        public anuenciaService: AnuenciaService,
        public reporteService: ReporteService,
        public datePipe: DatePipe,
        public sanitizer: DomSanitizer,
        private usuarioService: UsuarioService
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

    getFolioEdit(tipo: string, folio: string): void{
      if (tipo === 'DICTAMEN') {
        var longitud: number;
        longitud = folio.length - 28;

        this.folioDic = folio.substr(0, longitud);
        this.constateFolioDic = folio.substr(-28);

      } else if (tipo === 'VISTOBUENO') {
        var longitud: number;
        longitud = folio.length - 29;

        this.folioVB = folio.substr(0, longitud);
        this.constateFolioVB = folio.substr(-29);
      }
    }

    guardar(): void {
        this.plantillaDictamenVb.idLogo = 1;

        if (this.plantillaDictamenVb.tipo === 'DICTAMEN') {
            this.plantillaDictamenVb.folioOficioRespuesta =  this.folioDic + this.constateFolioDic ;

        } else if (this.plantillaDictamenVb.tipo === 'VISTOBUENO') {

            this.plantillaDictamenVb.folioOficioRespuesta =  this.folioVB + this.constateFolioVB;
        }

        this.plantillaDictamenVbService.guardar(this.plantillaDictamenVb).subscribe((data) => {
            if (data) {
                Swal.fire({
                    type: 'success',
                    // tslint:disable-next-line:max-line-length
                    text: 'La plantilla se guardo correctamente.',
                    position: 'top',
                });

                this.plantillaDicVbSaved.emit(data);
                this.modalDictVbService.cerrarModal();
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

      if (this.plantillaDictamenVb.tipo === 'DICTAMEN') {
          this.plantillaDictamenVb.folioOficioRespuesta =  this.folioDic + this.constateFolioDic;

      } else if (this.plantillaDictamenVb.tipo === 'VISTOBUENO') {

          this.plantillaDictamenVb.folioOficioRespuesta =  this.folioVB + this.constateFolioVB;
      }

        this.plantillaDictamenVbService.actualizar(this.plantillaDictamenVb).subscribe((data) => {
            if (data) {
                Swal.fire({
                    type: 'success',
                    // tslint:disable-next-line:max-line-length
                    text: 'La plantilla se actualizó correctamente.',
                    position: 'top',
                });

                this.plantillaDicVbSaved.emit(data);
                this.modalDictVbService.cerrarModal();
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

        if (this.plantillaDicVbReceive != null && this.plantillaDicVbReceive.id !== undefined && this.plantillaDicVbReceive.id !== null ) {

            this.plantillaDictamenVbService.get(this.plantillaDicVbReceive.id).subscribe((data) => {
                if (data) {
                    this.plantillaDictamenVb = data;
                    this.usuarioNombre = this.plantillaDictamenVb.usuario.tituloAbreviado + this.plantillaDictamenVb.usuario.nombreCompleto;
                    this.usuarioId = this.plantillaDictamenVb.usuario.id;

                    this.plantillaDictamenVb.fechaInicioVigencia !== null && this.plantillaDictamenVb.fechaInicioVigencia !== undefined ?
                        this.plantillaDictamenVb.fechaInicioVigencia = this.datePipe.transform(data.fechaInicioVigencia, 'yyyy-MM-dd')
                        : this.plantillaDictamenVb.fechaInicioVigencia = data.fechaInicioVigencia;

                    this.getFolioEdit(this.plantillaDictamenVb.tipo, this.plantillaDictamenVb.folioOficioRespuesta);
                    //this.verPrevioReporte();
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

    verPrevioReporte() {
        this.reporteService.getPrevioDictamenVistoBueno(this.plantillaDicVbReceive.id).subscribe((data => {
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
        if (this.plantillaDictamenVb.id) {
            this.actualizar();
        } else {
            this.guardar();
        }
    }

    habilitarVistaPrevia() {
        this.habilitarVista = true;
        this.verPrevioReporte();
    }

    onUsuarioSelected($event: any) {
        if (this.usuarioId != null && this.usuarioId !== undefined) {
            const usuarioSelect: Usuario = this.usuarios.find(item => {
                return item.id === this.usuarioId;
            });

            if (usuarioSelect != null) {

                if (usuarioSelect.usuario != null) {
                    if (usuarioSelect.catalogoAreaAdministrativaDto != null) {
                        this.plantillaDictamenVb.usuario = usuarioSelect;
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
}
