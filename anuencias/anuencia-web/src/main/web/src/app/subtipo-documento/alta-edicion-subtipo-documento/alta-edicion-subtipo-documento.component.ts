import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { SubtipoDocumento } from 'src/app/model/subtipo-documento';
import { TipoDocumento } from 'src/app/model/tipo-documento';
import { SubtipoDocumentoService } from 'src/app/services/subtipo-documento.service';
import { ModalSubtipoDocumentoService } from './modal-subtipo-documento.service';
import { TipoDocumentoService } from 'src/app/services/tipo-documento.service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { CatalogoImagenesService } from 'src/app/services/catalogo-imagenes.service';
import { CatalogoImagenes } from 'src/app/model/catalogo-imagenes';
import { CatalogoColoresService } from 'src/app/services/catalogo-colores.service';
import { CatalogoColores } from 'src/app/model/catalogo-colores';
import {ModalAltaEdicionColoresService} from '../../alta-edicion-colores/modal-alta-edicion-colores.service';
import {Config} from '../../config/config';
import {PeriodoAdministracionService} from '../../services/periodo-administracion.service';
import {ModalCatalogoImagenService} from '../../alta-edicion-catalogo-imagen/modal-catalogo-imagen.service';


@Component({
  selector: 'app-alta-edicion-subtipo-documento',
  templateUrl: './alta-edicion-subtipo-documento.component.html',
  styleUrls: ['./alta-edicion-subtipo-documento.component.css']
})
export class AltaEdicionSubtipoDocumentoComponent implements OnInit {

  subtipoDocumento: SubtipoDocumento = new SubtipoDocumento;
  listaTiposDocumento: TipoDocumento[] = [];
  listaColores: CatalogoColores[] = [];
  listaImagenes: CatalogoImagenes[] = [];

  idTipoDocumento: number;
  idImagen: number;
  idColor: number;
  codigoColor:any;
  rutaImagen: Config = Config.API_ENDPOINT;
  catalogoImagen: CatalogoImagenes = null;
  banderaEdicion: boolean = false;

  @Input() catImagenesSend: CatalogoImagenes = new CatalogoImagenes();
  @Input() moduloSend: string;

  @Input() subtipoDocumentoReceive: SubtipoDocumento;
  @Input() index: number;

  @Output() subtipoDocumentoSaved = new EventEmitter<any>();

  @Input() catColoresSend: CatalogoColores = new CatalogoColores();

  constructor(public subtipoDocumentoService: SubtipoDocumentoService,
    public modalSubtipoDocumentoService: ModalSubtipoDocumentoService,
    public tipoDocumentoService: TipoDocumentoService,
    public catalogoColoresService: CatalogoColoresService,
    public catalogoImagenService: CatalogoImagenesService,
    public modalAltaEdicionColores: ModalAltaEdicionColoresService,
    private router: Router,
    public periodoAdministracion: PeriodoAdministracionService,
    public modalCatalogoImagen: ModalCatalogoImagenService,
    public catalogoImagenesService: CatalogoImagenesService) { }

  ngOnInit() {
    if (this.subtipoDocumentoReceive != null && this.subtipoDocumentoReceive.id != null && this.subtipoDocumentoReceive.id !== undefined) {
      this.getSubtipoDocumento();
      this.getTiposDocumento();
      this.getColores();
      this.getImagenes();
    }
    else {
      this.getTiposDocumento();
      this.getColores();
      this.getImagenes();
    }
  }

  getSubtipoDocumento(): void {
    this.subtipoDocumentoService.getById(this.subtipoDocumentoReceive.id).subscribe((data) => {
      if (data != null) {
        this.subtipoDocumento = data;
        console.log(this.subtipoDocumento);

        this.idTipoDocumento = this.subtipoDocumento.tipoDocumento.id;
         this.subtipoDocumento.imagen != null ? this.idImagen = this.subtipoDocumento.imagen.id: this.idImagen = null;
        this.subtipoDocumento.color !=null ? this.idColor = this.subtipoDocumento.color.id: this.idColor = null;
        this.subtipoDocumento.color !=null ?  this.codigoColor = this.subtipoDocumento.color.color :  this.codigoColor =  null;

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

  getTiposDocumento(): void {
    this.tipoDocumentoService.list().subscribe((data) => {
      if (data.length > 0) {
        this.listaTiposDocumento = data;

        this.listaTiposDocumento.sort((a, b) => {
          if (a.id > b.id) {
            return 1;
          } else if (a.id < b.id) {
            return -1;
          } else {
            return 0;
          }
        });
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

  getColores(): void {
    this.catalogoColoresService.list().subscribe((data) => {
      if (data.length > 0) {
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

  getImagenes(): void {
    this.catalogoImagenService.listCatalogoImagenes().subscribe((data) => {
      if (data.length > 0) {
        this.listaImagenes = data;

        this.listaImagenes.sort((a, b) => {
          if (a.id > b.id) {
            return 1;
          } else if (a.id < b.id) {
            return -1;
          } else {
            return 0;
          }
        });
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

    if(this.idTipoDocumento === null || this.idTipoDocumento === undefined){
      Swal.fire({
        type: 'warning',
        text: 'Tipo es obligatorio.',
        position: 'top',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });
    }else{
    const color = new CatalogoColores();
    color.id = this.idColor;

    this.subtipoDocumento.color = color;

    this.subtipoDocumento.imagen = this.catalogoImagen;

    this.subtipoDocumentoService.guardar(this.subtipoDocumento).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'Registro Guardado Exitosamente.',
          position: 'top',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.subtipoDocumentoSaved.emit(data);
        this.modalSubtipoDocumentoService.cerrarModal();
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
  }

  actualizar(): void {
    if(this.idTipoDocumento === null || this.idTipoDocumento === undefined){
      Swal.fire({
        type: 'warning',
        text: 'Tipo es obligatorio.',
        position: 'top',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500
      });
    }else{
    const color = new CatalogoColores();
    color.id = this.idColor;

    this.subtipoDocumento.color = color;

    this.subtipoDocumento.imagen = this.catalogoImagen;

    this.subtipoDocumentoService.actualizar(this.subtipoDocumento).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'El registro se actualizó Exitosamente.',
          position: 'top',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.subtipoDocumentoSaved.emit(data);
        this.modalSubtipoDocumentoService.cerrarModal();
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

  onSubmit() {
    if (this.subtipoDocumento.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }

  onTipoDocumentoSelected(): void {
    if (this.idTipoDocumento != null && this.idTipoDocumento !== 0) {
      let tipoDocumento = new TipoDocumento();
      tipoDocumento.id = this.idTipoDocumento;
      this.subtipoDocumento.tipoDocumento = tipoDocumento;
    }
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

      this.listaColores.sort((a, b) => {
        if (a.orden < b.orden) {
          return -1;
        } else if (a.orden > b.orden) {
          return 1;
        } else {
          return 0;
        }
      });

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

  onImagenSelected(): void {
    if(this.idImagen != null && this.idImagen !== 0) {
      let imagen = new CatalogoImagenes();
      imagen.id = this.idImagen;
      this.subtipoDocumento.imagen = imagen;
    }
  }

  //CATALOGO DE IMAGENES

  abrirModalCatImagen() {
    this.catImagenesSend = null;
    this.moduloSend = "SubTipoDocumento";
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
    this.moduloSend = "SubTipoDocumento";

    this.modalCatalogoImagen.abrirModal();
  }

  eliminarImagen(subtipoDocumento: SubtipoDocumento): void{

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
        this.subtipoDocumentoService.deleteImagen(subtipoDocumento).subscribe(
          (data) => {
            Swal.fire({
              type: 'success',
              text: 'La imagen se elimino correctamente.',
              position: 'top',
            });
            this.subtipoDocumentoSaved.emit(data);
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
    this.subtipoDocumentoService.deleteImagen(this.subtipoDocumento).subscribe(
      (data) => {
        Swal.fire({
          type: 'success',
          text: 'La imagen se elimino correctamente.',
          position: 'top',
        });
        this.subtipoDocumentoSaved.emit(data);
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
