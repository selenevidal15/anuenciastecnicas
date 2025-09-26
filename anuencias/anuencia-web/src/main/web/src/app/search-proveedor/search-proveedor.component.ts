import {Component, EventEmitter, Input, OnInit, Output} from '@angular/core';
import Swal from 'sweetalert2';
import {ProveedorService} from '../services/proveedor.service';
import {Proveedor} from '../model/proveedor';
import {FormControl, NgModel} from '@angular/forms';

@Component({
  selector: 'app-search-proveedor',
  templateUrl: './search-proveedor.component.html',
  styleUrls: ['./search-proveedor.component.css']
})
export class SearchProveedorComponent implements OnInit {
  proveedores: Proveedor[] = [];
  @Output() selectProveedor = new EventEmitter();
  constructor(public  proveedorService: ProveedorService) {
  }

  searchTerm: FormControl = new FormControl();

  ngOnInit() {

    this.searchTerm.valueChanges.subscribe(
        term => {
          if (term !== '' && term.length > 0 && term.length >= 4 ) {
            this.proveedorService.search(term).subscribe((data) => {
              if (data !== undefined && data.length > 0) {
                this.proveedores = [];
                this.proveedores = data;
              }
            }, error => err => {
              this.proveedores = [];
              Swal.fire({
                type: 'error',
                title: 'Error',
                position: 'top',
                text: err.message
              });
            });
          }
        });
  }

  elegirProveedor($event: any, proveedor: Proveedor) {
    //this.proveedores = [];
    this.enviarProveedor(proveedor);
  }

  enviarProveedor(result: Proveedor) {
    if (result != null && result !== undefined) {
      // this.searchTerm.setValue("");
      //this.selectProveedor.emit(result);
    } else {
      Swal.fire({
        type: 'success',
        // tslint:disable-next-line:max-line-length
        text: 'A un no ha seleccionado un usuario.',
        position: 'top',
      });
    }
  }
}
