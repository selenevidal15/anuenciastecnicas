import {  Component, Input, OnInit, ViewChild } from '@angular/core';
import {Anuencia} from '../model/anuencia';
import {AnuenciaService} from '../services/anuencia.service';
import {AlertWorkingService} from '../util/alert-working.service';
import {ModalVerDocumentoService} from './visualizar-documento/modal-ver-documento.service';
import Swal from 'sweetalert2';
import {DatePipe, Location} from '@angular/common';

@Component({
  selector: 'app-anuencia-consulta',
  templateUrl: './anuencia-consulta.component.html',
  styleUrls: ['./anuencia-consulta.component.css']
})
export class AnuenciaConsultaComponent implements OnInit {

  @Input() paramVerDocSend: any;

numeroAnuencia: string;
numeroRequisicion: string;
anuencia: Anuencia;
fechaAutorizacionAnuencia: any;
  constructor(public anuenciaService: AnuenciaService, public alertWorkingService: AlertWorkingService,
              public modalVerDocumentoService: ModalVerDocumentoService, private datePipe: DatePipe) { }

  ngOnInit() {
  }

  consultarAnuencia(){
    if(this.validar()){
    this.alertWorkingService.alertWorking('Buscando...');
    this.anuenciaService.consultarAnuencia(this.numeroAnuencia, this.numeroRequisicion).subscribe(
        (data) => {
          if (data.id) {
            console.log(data);
            this.anuencia = data;
            this.fechaAutorizacionAnuencia = this.datePipe.transform(this.anuencia.fechaAutorizacionAnuencia, 'dd/MM/yyyy')

            this.alertWorkingService.cerrarAlertWorking();

            this.numeroAnuencia = null;
            this.numeroRequisicion = null;
          }else{
            this.alertWorkingService.cerrarAlertWorking();

            Swal.fire({
              type: 'info',
              position: 'top',
              text: 'No se encontró resultado de la consulta.',
              showConfirmButton: true,
              allowOutsideClick: false,
              width: 500,
            });
          }

        }, error => {
          this.alertWorkingService.cerrarAlertWorking();

          alert(error);
        });
      }else{
        Swal.fire({
          type: 'warning',
          position: 'top',
          text: 'Debe proporcionar un valor para realizar la consulta.',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500,
        });
      }
  }

  validar(){
    let validado = true;

    if ((this.numeroAnuencia === undefined || this.numeroAnuencia === null || this.numeroAnuencia === '')) {
      if ((this.numeroRequisicion === undefined || this.numeroRequisicion === null || this.numeroRequisicion === '')) {

      validado = false;

      return validado;
    }
  }

  return true;
  }

  visualizarDocumento(tipoReporte:any, esDetallado:string){

    var parametros = {
      reporte: tipoReporte,
      idAnuencia: this.anuencia.id,
      esDetallado:esDetallado,//'NO'
    };

    this.paramVerDocSend = parametros;

    this.modalVerDocumentoService.abrirModal();
  }

}
