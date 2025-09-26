import { Component, OnInit, Input } from '@angular/core';
import {ModalVerDocumentoService} from './modal-ver-documento.service';
import {Anuencia} from '../../model/anuencia';
import {ReporteService} from '../../services/reporte.service';
import Swal from 'sweetalert2';
import {DomSanitizer, SafeResourceUrl} from '@angular/platform-browser';

@Component({
  selector: 'app-visualizar-documento',
  templateUrl: './visualizar-documento.component.html',
  styleUrls: ['./visualizar-documento.component.css']
})
export class VisualizarDocumentoComponent implements OnInit {

  @Input() paramverDocumento: any;
  public pdfViewer: SafeResourceUrl;

  constructor(public modalVerDocumentoService: ModalVerDocumentoService, public reporteService: ReporteService,
              public sanitizer: DomSanitizer,) { }

  ngOnInit() {

    if(this.paramverDocumento.idAnuencia){
      if(this.paramverDocumento.reporte === 'OficioRespuesta'){
        this.verOficioresouesta(this.paramverDocumento.idAnuencia);
      }else if(this.paramverDocumento.reporte === 'DictamenVb'){
        this.verDictamenVistoBueno(this.paramverDocumento.idAnuencia,this.paramverDocumento.esDetallado);
      }else if(this.paramverDocumento.reporte === 'OficioFirmado'){
        this.verOficioFirmado(this.paramverDocumento.idAnuencia);
      }else if(this.paramverDocumento.reporte === 'OficioFirmadoCGMAIC'){
        this.verOficioFirmadoCGMAIG(this.paramverDocumento.idAnuencia);
      }
    }
  }

  verOficioresouesta(idAnuencia: number){
    this.reporteService.getOficio(idAnuencia).subscribe(
        (data) => {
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

                                this.pdfViewer = this.sanitizer.bypassSecurityTrustResourceUrl(URL.createObjectURL(file));
                            }

          }
        }, error => {
          Swal.fire({
            type: 'error',
            position: 'top',
            text: error.error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        });
  }

  verDictamenVistoBueno(idAnuencia: number, esDetallado: string){
    this.reporteService.getPdf(idAnuencia, esDetallado).subscribe(
        (data) => {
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

                this.pdfViewer = this.sanitizer.bypassSecurityTrustResourceUrl(URL.createObjectURL(file));
            }

          }
        }, error => {
          Swal.fire({
            type: 'error',
            position: 'top',
            text: error.error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        });
  }

  verOficioFirmado(idAnuencia: number){
    this.reporteService.getOficioFirmado(idAnuencia).subscribe(
        (data) => {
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

                this.pdfViewer = this.sanitizer.bypassSecurityTrustResourceUrl(URL.createObjectURL(file));
            }

          }
        }, error => {
          Swal.fire({
            type: 'error',
            position: 'top',
            text: error.error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        });
  }

  verOficioFirmadoCGMAIG(idAnuencia: number){
    this.reporteService.getOficioFirmadoCGMAIG(idAnuencia).subscribe(
        (data) => {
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

                this.pdfViewer = this.sanitizer.bypassSecurityTrustResourceUrl(URL.createObjectURL(file));
            }

          }
        }, error => {
          Swal.fire({
            type: 'error',
            position: 'top',
            text: error.error.message,
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500,
          });
        });
  }

}
