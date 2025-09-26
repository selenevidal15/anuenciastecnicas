import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { ModalCatArticulosService } from './modal-cat-articulos.service';
import { CatalogoArticuloService} from '../../services/catalogo-articulo.service';
import { Articulo } from 'src/app/model/articulo';
import { Partida } from 'src/app/model/partida';
import { UnidadMedida } from 'src/app/model/unidad_medida';
import { CatalogoPartidaService } from '../../services/catalogo-partida.service';
import { UnidadMedidaService } from '../../services/unidad-medida.service';

@Component({
  selector: 'app-alta-edicion-cat-articulos',
  templateUrl: './alta-edicion-cat-articulos.component.html',
  styleUrls: ['./alta-edicion-cat-articulos.component.css']
})

export class AltaEdicionCatArticulosComponent implements OnInit {

  articulo: Articulo = new Articulo();
  listaPartida: Partida[] = [];
  listaUnidadMedida: UnidadMedida[] = [];
  idPartida: number;
  idUnidadMedida: number;

  submitted: boolean;
  banderaEdicion: boolean = false;
  @Input() articuloReceive: Articulo;
  @Output() articuloSaved = new EventEmitter<any>();

  constructor(public catalogoArticuloService: CatalogoArticuloService,
              public modalCatalogoArticulos: ModalCatArticulosService,
              public partidaService: CatalogoPartidaService,
              public unidadService: UnidadMedidaService,
              public router: Router) { }

  ngOnInit() {
    if (this.articuloReceive != null && this.articuloReceive.id !== undefined && this.articuloReceive.id != null){
      this.getArticulo();
      this.getUnidadMedida();
    }else{
      this.getUnidadMedida();
    }
  }

  getArticulo(){
    this.catalogoArticuloService.get(this.articuloReceive.id).subscribe((data) => {
      if(data != null) {
        this.articulo = data;
        this.getPartidaByCodigo(this.articulo.codigoArticulo.toString().substring(0,5));
        this.idPartida = this.articulo.idPartida;
        this.idUnidadMedida = this.articulo.idUnidadMedida;        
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

  getPartidaByCodigo(codigo:string){
    this.partidaService.partidaByCodigoList(codigo).subscribe((data) => {
      if (data){
         let partida  = new Partida();
         this.listaPartida = data;
         partida.id = data[0].id;
         this.idPartida = data[0].id;
         this.articulo.partida = partida;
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

  cargarPartida(event: any, codigoArticulo: any): void {
    let codigo = '';
    this.listaPartida = null;
    this.idPartida = null;
    this.articulo.partida = null;
    if (codigoArticulo !== null){
      codigo = codigoArticulo.value;
      this.getPartidaByCodigo(codigo.toString().substring(0,5));
    }
  }

  onunidadmedidaSelected($event: any): void {
    if(this.idUnidadMedida != null && this.idUnidadMedida !== undefined) {
      let unidadMedida = new UnidadMedida();
      unidadMedida.id =  this.idUnidadMedida;
      this.articulo.unidadMedida = unidadMedida;
    }
  }

  maxLengthCheck(event: KeyboardEvent, ctrlInput: any) {
      if (ctrlInput.selectionStart == ctrlInput.selectionEnd)
        if (!!ctrlInput.value && ctrlInput.value.length >= ctrlInput.maxLength)
          event.preventDefault();
  }

  getUnidadMedida(){
    this.unidadService.list().subscribe((data) => {
      if (data) {
        this.listaUnidadMedida = data;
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


  onSubmit() {
    if (this.articulo.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }

  guardar(): void {
    this.catalogoArticuloService.guardar(this.articulo).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'El artículo ' + this.articulo.codigoArticulo + ' se guardó con éxito',
          position: 'top',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.articuloSaved.emit(data);
        this.modalCatalogoArticulos.cerrarModal();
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
    this.catalogoArticuloService.actualizar(this.articulo).subscribe((data) => {
    if (data) {
      Swal.fire({
        type: 'success',
        text: 'El artículo ' + this.articulo.codigoArticulo + ' se actualizó con éxito.',
        position: 'top',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });

      this.articuloSaved.emit(data);
      this.modalCatalogoArticulos.cerrarModal();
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
