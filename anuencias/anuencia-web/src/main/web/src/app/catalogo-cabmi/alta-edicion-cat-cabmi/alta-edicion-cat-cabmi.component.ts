import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { CatalogoPartidaService } from '../../services/catalogo-partida.service';
import {CatalogoCabmiService} from '../../services/catalogo-cabmi.service';
import {ModalCabmiArticuloService} from './../cabmi-articulo/modal-cabmi-articulo.service';
import {CatalogoCabmi} from '../../model/catalogo-cabmis';
import { Partida } from 'src/app/model/partida';

@Component({
  selector: 'app-alta-edicion-cat-cabmi',
  templateUrl: './alta-edicion-cat-cabmi.component.html',
  styleUrls: ['./alta-edicion-cat-cabmi.component.css']
})

export class AltaEdicionCatCabmisComponent implements OnInit {

    submitted: boolean;
    @Input() cabmiReceive: CatalogoCabmi;
    listaPartida: Partida[] = [];
    idPartida: number;
    cabmi: CatalogoCabmi = new CatalogoCabmi();
    @Output() cabmiSaved = new EventEmitter<any>();

    constructor(public cabmiService: CatalogoCabmiService,
                public modalCatalogoCabmiService: ModalCabmiArticuloService,
                public partidaService: CatalogoPartidaService,
                public router: Router) { }

    ngOnInit() {

    }

    cargarPartida(event: any, codigoCabmi: any): void {
      let codigo = '';
      this.listaPartida = null;
      this.idPartida = null;
      this.cabmi.partida = null;
      if (codigoCabmi !== null){
        codigo = codigoCabmi.value;
        this.getPartidaByCodigo(codigo.toString().substring(0,5));
      }
    }

    getPartidaByCodigo(codigo:string){
      this.partidaService.partidaByCodigoList(codigo).subscribe((data) => {
        if (data){
           let partida  = new Partida();
           this.listaPartida = data;
           partida.id = data[0].id;
           this.idPartida = data[0].id;
           this.cabmi.partida = partida;
        }
      }, error =>{
        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: error.error.message
        });
      });
    }

    maxLengthCheck(event: KeyboardEvent, ctrlInput: any) {
        if (ctrlInput.selectionStart == ctrlInput.selectionEnd)
          if (!!ctrlInput.value && ctrlInput.value.length >= ctrlInput.maxLength)
            event.preventDefault();
    }

    onSubmit() {
      this.guardar();
    }

    guardar(): void {
      this.cabmiService.guardar(this.cabmi).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            text: 'El cabmi ' + this.cabmi.codigoCabmi + ' se guardó con éxito',
            position: 'top',
            showConfirmButton: true,
            allowOutsideClick: false,
            width: 500
          });

          this.cabmiSaved.emit(data);
          this.modalCatalogoCabmiService.cerrarModal();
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
