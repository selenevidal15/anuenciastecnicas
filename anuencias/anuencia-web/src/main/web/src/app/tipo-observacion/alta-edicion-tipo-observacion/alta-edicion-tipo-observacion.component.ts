import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import Swal from "sweetalert2";
import {ModalAltaEdicionTipoObservacionService} from './modal-alta-edicion-tipo-observacion.service';
import {TipoObservacionService} from '../../services/tipo-observacion.service';
import {TipoObservacion} from '../../model/tipo-observacion';

@Component({
  selector: 'app-alta-edicion-tipo-observacion',
  templateUrl: './alta-edicion-tipo-observacion.component.html',
  styleUrls: ['./alta-edicion-tipo-observacion.component.css']
})
export class AltaEdicionTipoObservacionComponent implements OnInit {
  @Input() tipoObservacionReceive: TipoObservacion = new TipoObservacion();
  @Output() tipoObservacionSaved = new EventEmitter();
  tipoObservacion: TipoObservacion = new TipoObservacion();
  submitted = false;

  constructor(public modalAltaEdicionTipoObservacion: ModalAltaEdicionTipoObservacionService,
  public tipoObservacionService: TipoObservacionService
  ) { }

  ngOnInit() {
    this.getTipoObservacion();
  }

  getTipoObservacion(): void {
    if (this.tipoObservacionReceive != null && this.tipoObservacionReceive.id !== undefined && this.tipoObservacionReceive.id !== null) {
      this.tipoObservacionService.get(this.tipoObservacionReceive.id).subscribe((data) => {
        if (data) {
          this.tipoObservacion = data;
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


    guardar(): void {
      this.tipoObservacionService.guardar(this.tipoObservacion).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            text: 'El tipo de Observación se guardo correctamente.',
            position: 'top',
          });

          this.tipoObservacionSaved.emit(data);
          this.modalAltaEdicionTipoObservacion.cerrarModal();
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
      this.tipoObservacionService.actualizar(this.tipoObservacion).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            text: 'El tipo de observación se actualizó correctamente.',
            position: 'top',
          });

          this.tipoObservacionSaved.emit(data);
          this.modalAltaEdicionTipoObservacion.cerrarModal();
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
      if (this.tipoObservacion.id) {
        this.actualizar();
      } else {
        this.guardar();
      }
    }
}
