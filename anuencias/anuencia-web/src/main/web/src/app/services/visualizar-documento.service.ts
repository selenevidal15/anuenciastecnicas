import { Injectable } from '@angular/core';

import Swal from 'sweetalert2';

import {ReporteService} from './reporte.service';
import {PrintReportService} from '../util/print-report.service';

@Injectable({
  providedIn: 'root'
})
export class VisualizarDocumentoService {

  constructor(
    public reporteService: ReporteService,
    public printReportService: PrintReportService
  ) { }

  ver(idAnuencia: number, tipoReporte: string, esDetallado: string): void {
    if (tipoReporte === 'OficioRespuesta') {
      this.verOficioresouesta(idAnuencia);
    } else if (tipoReporte === 'DictamenVb') {
      this.verDictamenVistoBueno(idAnuencia, esDetallado);
    } else if (tipoReporte === 'OficioFirmado') {
      this.verOficioFirmado(idAnuencia);
    } else if (tipoReporte === 'OficioFirmadoCGMAIC') {
      this.verOficioFirmadoCGMAIG(idAnuencia);
    } else if (tipoReporte === 'OficioRespuestaBase64') {
      this.verOficioRespuestaBase64(idAnuencia);
    } else if (tipoReporte === 'DictamenVistoBuenoBase64') {
      this.verDictamenVistoBuenoBase64(idAnuencia, esDetallado);
    }
  }

  verOficioRespuestaBase64(idAnuencia: number) {
    this.reporteService.getOficioByQr(idAnuencia).subscribe((data) => {
      console.log(data);
      return data ? data.pdf : null;
    }, error => {
        Swal.fire({
          type: 'error',
          position: 'top',
          text: error.error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
    });
  }

  verDictamenVistoBuenoBase64(idAnuencia: number, esDetallado: string) {
    this.reporteService.getPdfByQr(idAnuencia, esDetallado).subscribe((data) => {
      return data ? data.pdf : null;
    }, error => {
      Swal.fire({
        type: 'error',
        position: 'top',
        text: error.error.message,
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });
    });
  }





  verOficioresouesta(idAnuencia: number) {
    this.reporteService.getOficioByQr(idAnuencia).subscribe((data) => {
      if (data) this.printReportService.browser(data.pdf);
    }, error => {
        Swal.fire({
          type: 'error',
          position: 'top',
          text: error.error.message,
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });
    });
  }

  verDictamenVistoBueno(idAnuencia: number, esDetallado: string) {
    this.reporteService.getPdfByQr(idAnuencia, esDetallado).subscribe((data) => {
      if (data) this.printReportService.browser(data.pdf);
    }, error => {
      Swal.fire({
        type: 'error',
        position: 'top',
        text: error.error.message,
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });
    });
  }

  verOficioFirmado(idAnuencia: number) {
    this.reporteService.getOficioFirmado(idAnuencia).subscribe((data) => {
      if (data) this.printReportService.browser(data.pdf);
    }, error => {
      Swal.fire({
        type: 'error',
        position: 'top',
        text: error.error.message,
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });
    });
  }

  verOficioFirmadoCGMAIG(idAnuencia: number) {
    this.reporteService.getOficioFirmadoCGMAIG(idAnuencia).subscribe((data) => {
      if (data) this.printReportService.browser(data.pdf);
    }, error => {
      Swal.fire({
        type: 'error',
        position: 'top',
        text: error.error.message,
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });
    });
  }
}
