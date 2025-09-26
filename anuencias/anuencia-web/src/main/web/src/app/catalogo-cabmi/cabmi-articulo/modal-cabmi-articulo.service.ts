import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class ModalCabmiArticuloService {
  modal = false;

  constructor() { }

  abrirModal() {
    this.modal = true;
  }

  cerrarModal() {
    this.modal = false;
  }
}
