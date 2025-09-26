import { Injectable } from '@angular/core';
import Swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class AlertWorkingService {

  alertWorking(mensaje: string){
    Swal.fire({
      html: mensaje,
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();
      }
    });
  }

  cerrarAlertWorking(){
    Swal.close();
  }

  constructor() { }
}
