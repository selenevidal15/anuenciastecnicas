import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { TipoDocumento } from 'src/app/model/tipo-documento';
import { TipoDocumentoService } from 'src/app/services/tipo-documento.service';
import { Router } from '@angular/router';
import { ModalTipoDocumentoService } from './modal-tipo-documento.service';
import Swal from 'sweetalert2';
import {CatalogoColoresService} from '../../services/catalogo-colores.service';
import {CatalogoColores} from '../../model/catalogo-colores';
import {ModalAltaEdicionColoresService} from '../../alta-edicion-colores/modal-alta-edicion-colores.service';
import { CatalogoImagenes } from '../../model/catalogo-imagenes';
import {Config} from '../../config/config';
import {PeriodoAdministracionService} from '../../services/periodo-administracion.service';
import { CatalogoImagenesService } from '../../services/catalogo-imagenes.service';
import {ModalCatalogoImagenService} from '../../alta-edicion-catalogo-imagen/modal-catalogo-imagen.service';

@Component({
  selector: 'app-alta-edicion-tipo-documento',
  templateUrl: './alta-edicion-tipo-documento.component.html',
  styleUrls: ['./alta-edicion-tipo-documento.component.css']
})
export class AltaEdicionTipoDocumentoComponent implements OnInit {

  submitted: boolean = false;

  tipoDocumento: TipoDocumento = new TipoDocumento();
  idColor: any;
  listaColores: CatalogoColores[] = [];
  codigoColor:any;
  rutaImagen: Config = Config.API_ENDPOINT;
  catalogoImagen: CatalogoImagenes = null;
  banderaEdicion: boolean = false;

  @Input() tipoDocumentoReceived: TipoDocumento = new TipoDocumento();
  @Input() index: number = null;

  @Output() tipoDocumentoSaved = new EventEmitter<any>();
  @Input() catColoresSend: CatalogoColores = new CatalogoColores();
  @Input() catImagenesSend: CatalogoImagenes = new CatalogoImagenes();
  @Input() moduloSend: string;

  constructor(public tipoDocumentoService: TipoDocumentoService,
    public modalTipoDocumentoService: ModalTipoDocumentoService,
    public catalogoColoresService: CatalogoColoresService,
    public modalAltaEdicionColores: ModalAltaEdicionColoresService,
    private router: Router,
    public periodoAdministracion: PeriodoAdministracionService,
    public modalCatalogoImagen: ModalCatalogoImagenService,
    public catalogoImagenesService: CatalogoImagenesService) { }

  ngOnInit() {
    if ((this.tipoDocumentoReceived != null && this.tipoDocumentoReceived !== undefined) &&
      (this.tipoDocumentoReceived.id != null && this.tipoDocumentoReceived.id !== undefined)) {
      this.getTipoDocumento();
    }
    this.getColores();
  }

  getTipoDocumento(): void {
    this.tipoDocumentoService.getById(this.tipoDocumentoReceived.id).subscribe((data) => {
      if (data != null && data !== undefined) {
        console.log(data);
        this.tipoDocumento = data;
        data.color != null ? this.idColor = data.color.id : this.idColor = null;
        data.color != null ? this.codigoColor = data.color.color : this.idColor = null;

        data.imagen != null ? this.catalogoImagen = data.imagen : this.catalogoImagen = null;
      }
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.message
      });
    });
  }

  guardar(): void {
    const color = new CatalogoColores();
    color.id = this.idColor;

    this.tipoDocumento.color = color;

    this.tipoDocumento.imagen = this.catalogoImagen;

    this.tipoDocumentoService.guardar(this.tipoDocumento).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'Registro guardado exitosamente',
          position: 'top',
        });

        this.tipoDocumentoSaved.emit(data);
        this.modalTipoDocumentoService.cerrarModal();
      }
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.message
      });
    });
  }

  actualizar(): void {

    const color = new CatalogoColores();
    color.id = this.idColor;

    this.tipoDocumento.color = color;

    this.tipoDocumento.imagen = this.catalogoImagen;

    this.tipoDocumentoService.actualizar(this.tipoDocumento).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'Registro guardado exitosamente',
          position: 'top',
        });

        this.tipoDocumentoSaved.emit(data);
        this.modalTipoDocumentoService.cerrarModal();
      }
    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.message
      });
    });
  }

  onSubmit() {
    if (this.tipoDocumento.id != null && this.tipoDocumento.id !== undefined) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }

  textRestriccion(): void {
    if (this.tipoDocumento.descripcion != null && this.tipoDocumento.descripcion !== '') {
      this.tipoDocumento.descripcion = this.tipoDocumento.descripcion.toUpperCase().replace(' ', '');
    }
  }

  getColores() {
    this.catalogoColoresService.list().subscribe((data) => {
      this.listaColores = data;

      this.listaColores.sort((a, b) => {
        if (a.orden < b.orden) {
          return -1;
        } else if (a.orden > b.orden) {
          return 1;
        } else {
          return 0;
        }
      });

    }, error => {
      Swal.fire({
        type: 'error',
        title: 'Error',
        position: 'top',
        text: error.error.message
      });
    });
  }

  onColorSelected($event: any): void {

    if(this.idColor != null && this.idColor !== undefined) {
        const colorSeleccionado = this.listaColores.find(item => {
            return item.id === this.idColor;
        });

        if (colorSeleccionado != null) {
            this.codigoColor = colorSeleccionado.color;
        }
    }
  }

  nuevoColor() {
    this.catColoresSend = null;
    this.modalAltaEdicionColores.abrirModal();
  }

  recibirCatColores(catColoresSend: CatalogoColores) {
    this.catalogoColoresService.list().subscribe((data) => {
      this.listaColores = data;

      const colorSeleccionado = this.listaColores.find(item => {
          return item.id === catColoresSend.id;
      });

      if (colorSeleccionado != null) {
        this.idColor = colorSeleccionado.id
          this.codigoColor = colorSeleccionado.color;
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

  //CATALOGO DE IMAGENES

  abrirModalCatImagen() {
    this.catImagenesSend = null;
    this.moduloSend = "TipoDocumento";
    this.modalCatalogoImagen.abrirModal();
  }

  recibirCatImagenes(catImagenSend: CatalogoImagenes){
    this.banderaEdicion = true;
    this.catalogoImagen = new CatalogoImagenes();
    this.catalogoImagen =  catImagenSend;
  }

  editarImagen(catImagen: CatalogoImagenes): void{
    this.banderaEdicion = false;
    this.catImagenesSend = catImagen;
    this.moduloSend = "TipoDocumento";

    this.modalCatalogoImagen.abrirModal();
  }

  eliminarImagen(tipoDocumento: TipoDocumento): void{

    Swal.fire({
      text: '¿Desea eliminar?, ¡Esta acción borrara la imagen definitivamente y su referencia con el módulo!',
      type: 'warning',
      position: 'top',
      showCancelButton: true,
      confirmButtonText: 'Si',
      cancelButtonText: 'No',
      confirmButtonColor: '#3085d6',
      allowOutsideClick: false,
      width: 500,
      cancelButtonColor: '#d33'
    }).then((result) => {
      if (result.value) {
        this.tipoDocumentoService.deleteImagen(tipoDocumento).subscribe(
          (data) => {
            Swal.fire({
              type: 'success',
              text: 'La imagen se elimino correctamente.',
              position: 'top',
            });
            this.tipoDocumentoSaved.emit(data);
            this.catalogoImagen = null;
          }, error => {
            Swal.fire({
              type: 'error',
              title: 'Error',
              position: 'top',
              text: error.error.message
            });
          });
      }
    });

  }

  deleteCatImagenes(catImagendelete: CatalogoImagenes){
    this.tipoDocumentoService.deleteImagen(this.tipoDocumento).subscribe(
      (data) => {
        Swal.fire({
          type: 'success',
          text: 'La imagen se elimino correctamente.',
          position: 'top',
        });
        this.tipoDocumentoSaved.emit(data);
        this.catalogoImagen = null;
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
