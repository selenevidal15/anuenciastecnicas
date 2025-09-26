import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import Swal from "sweetalert2";
import {ModalAltaEdicionUnidadMedidaService} from './modal-alta-edicion-unidad-medida.service';
import {UnidadMedidaService} from '../../services/unidad-medida.service';
import {UnidadMedida} from '../../model/unidad_medida';

@Component({
  selector: 'app-alta-edicion-catalogo-unidad-medida',
  templateUrl: './alta-edicion-catalogo-unidad-medida.component.html',
  styleUrls: ['./alta-edicion-catalogo-unidad-medida.component.css']
})
export class AltaEdicionCatalogoUnidadMedidaComponent implements OnInit {
  @Input() unidadMedidaReceive: UnidadMedida = new UnidadMedida();
  @Output() unidadMedidaSaved = new EventEmitter();
  unidadMedida: UnidadMedida = new UnidadMedida();
  submitted = false;

  constructor(
    public modalAltaEdicionUnidadMedida: ModalAltaEdicionUnidadMedidaService,
    public unidadMedidaService: UnidadMedidaService
  ) { }

  ngOnInit() {
    this.getUnidadMedida();
  }

  getUnidadMedida(): void {

    if (this.unidadMedidaReceive != null && this.unidadMedidaReceive.id !== undefined && this.unidadMedidaReceive.id !== null) {
      this.unidadMedidaService.get(this.unidadMedidaReceive.id).subscribe((data) => {
        if (data) {
          this.unidadMedida = data;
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

    this.unidadMedidaService.guardar(this.unidadMedida).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'La unidad de medida se guardo correctamente.',
          position: 'top',
        });

        this.unidadMedidaSaved.emit(data);
        this.modalAltaEdicionUnidadMedida.cerrarModal();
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
    this.unidadMedidaService.actualizar(this.unidadMedida).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'La unidad de medida se actualizó correctamente.',
          position: 'top',
        });

        this.unidadMedidaSaved.emit(data);
        this.modalAltaEdicionUnidadMedida.cerrarModal();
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
    if (this.unidadMedida.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }
}
