  import {Component,  EventEmitter, Input, OnInit, Output} from '@angular/core';
  import Swal from "sweetalert2";
  import {ModalCatalogoCategoriaService} from './modal-catalogo-categoria.service';
  import {CatalogoCategoriaService} from '../../services/catalogo-categoria.service';
  import {CatalogoColoresService} from '../../services/catalogo-colores.service';
  import {Categoria} from '../../model/categoria';
  import {CatalogoColores} from '../../model/catalogo-colores';
  import {ModalAltaEdicionColoresService} from '../../alta-edicion-colores/modal-alta-edicion-colores.service';
  import { CatalogoImagenes } from '../../model/catalogo-imagenes';
  import {Config} from '../../config/config';
  import {PeriodoAdministracionService} from '../../services/periodo-administracion.service';
  import { CatalogoImagenesService } from '../../services/catalogo-imagenes.service';
  import {ModalCatalogoImagenService} from '../../alta-edicion-catalogo-imagen/modal-catalogo-imagen.service';

  @Component({
    selector: 'app-alta-edicion-categoria',
    templateUrl: './alta-edicion-categoria.component.html',
    styleUrls: ['./alta-edicion-categoria.component.css']
  })
  export class AltaEdicionCategoriaComponent implements OnInit {
    @Input() categoriaReceive: Categoria = new Categoria();
    @Output() categoriaSaved = new EventEmitter();
    @Input() catColoresSend: CatalogoColores = new CatalogoColores();
    @Input() catImagenesSend: CatalogoImagenes = new CatalogoImagenes();
    @Input() moduloSend: string;
    categoria: Categoria = new Categoria();
    submitted = false;
    idColor: any;
    listaColores: CatalogoColores[] = [];
    codigoColor:any;
    rutaImagen: Config = Config.API_ENDPOINT;
    catalogoImagen: CatalogoImagenes = null;
    banderaEdicion: boolean = false;

    constructor(
        public modalCategoriaService: ModalCatalogoCategoriaService,
        public categoriaService: CatalogoCategoriaService,
        public catalogoColoresService: CatalogoColoresService,
        public modalAltaEdicionColores: ModalAltaEdicionColoresService,
        public periodoAdministracion: PeriodoAdministracionService,
        public modalCatalogoImagen: ModalCatalogoImagenService,
        public catalogoImagenesService: CatalogoImagenesService
    ) {
    }

    ngOnInit() {
      this.getProyecto();
      this.getColores();
    }

    guardar(): void {

      const color = new CatalogoColores();
      color.id = this.idColor;

      this.categoria.colorDto = color;

      this.categoria.imagenDto = this.catalogoImagen;

      this.categoriaService.guardar(this.categoria).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            // tslint:disable-next-line:max-line-length
            text: ' El categoria se guardo correctamente.',
            position: 'top',
          });

          this.categoriaSaved.emit(data);
          this.modalCategoriaService.cerrarModal();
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

      const color = new CatalogoColores();
      color.id = this.idColor;

      this.categoria.colorDto = color;

      this.categoria.imagenDto = this.catalogoImagen;

      this.categoriaService.actualizar(this.categoria).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            // tslint:disable-next-line:max-line-length
            text: 'El categoria se actualizó correctamente.',
            position: 'top',
          });

          this.categoriaSaved.emit(data);
          this.modalCategoriaService.cerrarModal();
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

    getProyecto(): void {

      if (this.categoriaReceive != null && this.categoriaReceive.id !== undefined && this.categoriaReceive.id !== null) {

        this.categoriaService.get(this.categoriaReceive.id).subscribe((data) => {
          if (data) {
            this.categoria = data;
            data.colorDto != null ? this.idColor = data.colorDto.id : this.idColor = null;
            data.colorDto != null ? this.codigoColor = data.colorDto.color : this.idColor = null;

            data.imagenDto != null ? this.catalogoImagen = data.imagenDto : this.catalogoImagen = null;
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
      if (this.categoria.id) {
        this.actualizar();
      } else {
        this.guardar();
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
      this.moduloSend = "Categoria";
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
      this.moduloSend = "Categoria";

      this.modalCatalogoImagen.abrirModal();
    }

    eliminarImagen(categoria: Categoria): void{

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
          this.categoriaService.deleteImagen(categoria).subscribe(
            (data) => {
              Swal.fire({
                type: 'success',
                text: 'La imagen se elimino correctamente.',
                position: 'top',
              });
              this.categoriaSaved.emit(data);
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
      this.categoriaService.deleteImagen(this.categoria).subscribe(
        (data) => {
          Swal.fire({
            type: 'success',
            text: 'La imagen se elimino correctamente.',
            position: 'top',
          });
          this.categoriaSaved.emit(data);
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
