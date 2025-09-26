import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class ModalAdminNotificacionService {
  modal = false;

  constructor() { }

  abrirModal() {
    this.modal = true;
  }

  cerrarModal() {
    this.modal = false;
  }
}
