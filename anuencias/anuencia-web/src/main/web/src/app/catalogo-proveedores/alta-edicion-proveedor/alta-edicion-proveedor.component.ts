import {Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import Swal from "sweetalert2";
import {Proveedor} from '../../model/proveedor';
import {ModalProveedorService} from './../modal-proveedor.service';
import {ProveedorService} from '../../services/proveedor.service';

@Component({
  selector: 'app-alta-edicion-proveedor',
  templateUrl: './alta-edicion-proveedor.component.html',
  styleUrls: ['./alta-edicion-proveedor.component.css']
})

export class AltaEdicionProveedorComponent implements OnInit {
  @Input() proveedorReceive: Proveedor = new Proveedor();
  @Output() proveedorSaved = new EventEmitter();
  proveedor: Proveedor = new Proveedor();

  submitted: boolean;

  constructor(
      public modalProveedorService: ModalProveedorService,
      public proveedorService: ProveedorService
  ) {
  }

  ngOnInit() {
    this.getProveedor();
  }

  guardar(): void {

    this.proveedorService.guardar(this.proveedor).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: ' El proveedor se guardo correctamente.',
          position: 'top',
        });

        this.proveedorSaved.emit(data);
        this.modalProveedorService.cerrarModal();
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
    this.proveedorService.actualizar(this.proveedor).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'El proveedor se actualizó correctamente.',
          position: 'top',
        });

        this.proveedorSaved.emit(data);
        this.modalProveedorService.cerrarModal();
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


  getProveedor(): void {

    if (this.proveedorReceive != null && this.proveedorReceive.id !== undefined && this.proveedorReceive.id !== null) {

      this.proveedorService.get(this.proveedorReceive.id).subscribe((data) => {
        if (data) {
          this.proveedor = data;          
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

  onSumit() {
    if (this.proveedor.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }


  textRestriccion($event: any ): void {
    if (this.proveedor.rfc != null && this.proveedor.rfc !== '') {
      this.proveedor.rfc = this.proveedor.rfc.toUpperCase().replace(' ', '');
    }
  }

}
