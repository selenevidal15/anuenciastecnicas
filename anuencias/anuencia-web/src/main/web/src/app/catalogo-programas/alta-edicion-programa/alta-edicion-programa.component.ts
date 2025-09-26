import { Component, Input, Output, OnInit, EventEmitter } from '@angular/core';

import Swal from 'sweetalert2';

import { Programa } from '../../model/programa';
import { ProgramaService } from '../../services/programa.service';
import { ModalProgramaService } from "../modal-programa.service";

@Component({
  selector: 'app-alta-edicion-programa',
  templateUrl: './alta-edicion-programa.component.html',
  styleUrls: ['./alta-edicion-programa.component.css']
})
export class AltaEdicionProgramaComponent implements OnInit {

  @Input() programaReceive: Programa = new Programa();
  @Input() operacion: string = 'nuevo';
  @Output() onProgramaSaved: EventEmitter<Programa> = new EventEmitter();

  programa: Programa = new Programa();
  submitted: boolean;
  activarBotonRegistrar: boolean = false;

  constructor(
    public programaService: ProgramaService
    , public modalProgramaService: ModalProgramaService) { }

  ngOnInit() {
    this.activarBotonRegistrar = false;
    this.getPrograma();
  }

  validarFormulario(): string {
    let mensaje: string = '';

    if (!(!!this.programa.codigo) || this.programa.codigo.trim() == '') {
      mensaje = '<li>Código</li>';
    }

    if (!(!!this.programa.descripcion) || this.programa.descripcion.trim() == '') {
      mensaje += '<li>Descripción</li>';
    }

    if (!(!!this.programa.orden) || this.programa.orden == 0) {
      mensaje += '<li>Orden</li>';
    }

    if (mensaje !== '') mensaje = `<ul>${mensaje}</ul>`;

    return mensaje;
  }

  maxLengthCheck(event: KeyboardEvent, ctrlInput: any) {
    if (event.keyCode < 48 || event.keyCode > 57) {
      event.preventDefault();
    } else {
      if (ctrlInput.selectionStart == ctrlInput.selectionEnd)
        if (!!ctrlInput.value && ctrlInput.value.length >= ctrlInput.maxLength)
          event.preventDefault();
    }
  }

  getPrograma(): void {
    if (!!this.programaReceive && !!this.programaReceive.id) {
      this.programaService.obtenerPrograma(this.programaReceive.id)
        .subscribe((data) => {
          this.programa = data;
        }, error => {
          this.cerrarModal();
          Swal.fire({ type: 'error', title: 'Error', text: error.error.message, position: 'top' });
        });
    }
  }

  guardar(): void {
    this.programaService.guardarPrograma(this.programa)
      .subscribe((data) => {
        if (data) {
          Swal.fire({ type: 'success', text: 'El programa se guardo correctamente.', position: 'top' });
          this.onProgramaSaved.emit(data);
          this.cerrarModal();
        }
      }, error => {
        Swal.fire({ type: 'error', title: 'Error', text: error.error.message, position: 'top' });
      });
  }

  actualizar(): void {
    this.programaService.actualizarPrograma(this.programa)
      .subscribe((data) => {
        if (data) {
          Swal.fire({ type: 'success', text: 'El programa se actualizo correctamente.', position: 'top' });
          this.onProgramaSaved.emit(data);
          this.cerrarModal();
        }
      }, error => {
        Swal.fire({ type: 'error', title: 'Error', text: error.error.message, position: 'top' });
      });
  }

  cerrarModal(): void {
    this.modalProgramaService.cerrarModal();
  }

  onSubmit() {
    let mensaje: string = this.validarFormulario();
    if (mensaje == '') {
      this.activarBotonRegistrar = true;
      if (!!this.programa.id) {
        this.actualizar();
      } else {
        this.guardar();
      }
    } else {
      Swal.fire({ type: 'warning', position: 'top',
        html: `Los siguientes campos son requeridos: <br><div style="display: block;text-align: justify;">${mensaje}</div>` });
    }
  }

}
