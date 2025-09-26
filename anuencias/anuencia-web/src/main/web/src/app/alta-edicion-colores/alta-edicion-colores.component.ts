import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import Swal from "sweetalert2";
import {ModalAltaEdicionColoresService} from './modal-alta-edicion-colores.service';
import {CatalogoColoresService} from '../services/catalogo-colores.service';
import {CatalogoColores} from '../model/catalogo-colores';


@Component({
  selector: 'app-alta-edicion-colores',
  templateUrl: './alta-edicion-colores.component.html',
  styleUrls: ['./alta-edicion-colores.component.css']
})
export class AltaEdicionColoresComponent implements OnInit {

  @Input() catalogoColoresReceive: CatalogoColores = new CatalogoColores();
  @Output() catalogoColoresSaved = new EventEmitter();
  catalogoColores: CatalogoColores = new CatalogoColores();
  submitted = false;
  colorSelect: any;


  constructor(public modalAltaEdicionColores: ModalAltaEdicionColoresService,
              public catalogoColoresService: CatalogoColoresService) { }

  ngOnInit() {
    this.getCatalogoColores();
  }

  getCatalogoColores(): void {
    if (this.catalogoColoresReceive != null && this.catalogoColoresReceive.id !== undefined && this.catalogoColoresReceive.id !== null) {
      this.catalogoColoresService.getById(this.catalogoColoresReceive.id).subscribe((data) => {
        if (data) {
          this.catalogoColores = data;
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
    this.catalogoColoresService.guardar(this.catalogoColores).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'El Color se guardo correctamente.',
          position: 'top',
        });

        this.catalogoColoresSaved.emit(data);
        this.modalAltaEdicionColores.cerrarModal();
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
    this.catalogoColoresService.actualizar(this.catalogoColores).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'El Color se actualizó correctamente.',
          position: 'top',
        });

        this.catalogoColoresSaved.emit(data);
        this.modalAltaEdicionColores.cerrarModal();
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
    if (this.catalogoColores.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }
}
