import {Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import Swal from "sweetalert2";
import { DatePipe } from '@angular/common';
import { ModalAdminNotificacionService } from "../modal-admin-notificacion.service";
import { AdminNotificacionesService } from "../../services/notificaciones.service";
import { Notificaciones } from '../../model/notificaciones';

@Component({
  selector: 'app-alta-edicion-notificacion',
  templateUrl: './alta-edicion-notificacion.component.html',
  styleUrls: ['./alta-edicion-notificacion.component.css']
})
export class AltaEdicionNotificacionComponent implements OnInit {
  @Input() notificacionReceive: Notificaciones = new Notificaciones();
  @Output() notificacionSaved = new EventEmitter();
  notificacion: Notificaciones = new Notificaciones();
  submitted: boolean;

  constructor(public modalAdminNotificacionService: ModalAdminNotificacionService,
              public notificacionesService: AdminNotificacionesService,
              public datePipe: DatePipe
  ) {
  }

  ngOnInit() {
    this.getNotificacion();
  }

  guardar(): void {
    this.notificacionesService.guardar(this.notificacion).subscribe((data) => {
          if (data) {
            Swal.fire({
              type: 'success',
              // tslint:disable-next-line:max-line-length
              text: ' La notificación se guardo correctamente.',
              position: 'top',
            });

            this.notificacionSaved.emit(data);
            this.modalAdminNotificacionService.cerrarModal();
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
    this.notificacionesService.actualizar(this.notificacion).subscribe((data) => {
     if (data) {
       Swal.fire({
         type: 'success',
         text: 'La notificacion se actualizó correctamente.',
         position: 'top',
       });

       this.notificacionSaved.emit(data);
       this.modalAdminNotificacionService.cerrarModal();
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

  onSumit() {
    if (this.notificacion.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }

  getNotificacion(): void {
   if (this.notificacionReceive != null && this.notificacionReceive.id !== undefined && this.notificacionReceive.id !== null) {
       this.notificacionesService.get(this.notificacionReceive.id).subscribe((data) => {
       if (data) {
         this.notificacion = data;
         this.notificacion.fechaInicio !== null && this.notificacion.fechaInicio !== undefined ?
             this.notificacion.fechaInicio = this.datePipe.transform(data.fechaInicio, 'yyyy-MM-dd')
             : this.notificacion.fechaInicio = data.fechaInicio;
         this.notificacion.fechaFin !== null && this.notificacion.fechaFin !== undefined ?
             this.notificacion.fechaFin = this.datePipe.transform(data.fechaFin, 'yyyy-MM-dd')
             : this.notificacion.fechaFin = data.fechaFin;     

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

}
