import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { ModalNotificacionService } from './modal-notificacion.service';
import { Notificacion } from 'src/app/model/notificacion';
import { UsuarioService } from 'src/app/services/usuario.service';
import { SharedDataService } from 'src/app/services/shared-data.service';

@Component({
  selector: 'notificacion',
  templateUrl: './notificacion.component.html',
  styleUrls: ['./notificacion.component.css']
})
export class NotificacionComponent implements OnInit {
  @Input() notificacionesParam: Notificacion[] = [];
  @Output() notificacionUpdated = new EventEmitter();

  constructor(public modalNotificacion: ModalNotificacionService,
              public usuarioService: UsuarioService,
              public sharedData: SharedDataService) { }

  ngOnInit() {
    if(this.notificacionesParam.length > 0) {
      this.notificacionesParam.forEach(notificacion => {
        this.usuarioService.marcarNotificacionLeido(notificacion).subscribe((response)=> {
          this.notificacionUpdated.emit(response);
        });
      });
    }
  }

  showSolicitud(idAnuencia: number): void {
    this.sharedData.setidAnuencia(idAnuencia);
    this.modalNotificacion.cerrarModal();
  }
}
