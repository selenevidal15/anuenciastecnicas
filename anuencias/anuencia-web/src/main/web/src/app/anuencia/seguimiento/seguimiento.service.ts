import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class SeguimientoService {
  modal =  false;

  constructor() { }

  abrirModal() {
    this.modal = true;
  }

  cerrarModal() {
    this.modal = false;
  }
}
