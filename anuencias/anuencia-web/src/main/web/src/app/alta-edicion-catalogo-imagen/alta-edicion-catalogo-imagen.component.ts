  import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
  import Swal from "sweetalert2";
  import {ModalCatalogoImagenService} from './modal-catalogo-imagen.service';
  import {CatalogoImagenesService} from '../services/catalogo-imagenes.service';
  import {CatalogoImagenes} from '../model/catalogo-imagenes';
  import {Config} from '../config/config';


  @Component({
    selector: 'app-alta-edicion-catalogo-imagen',
    templateUrl: './alta-edicion-catalogo-imagen.component.html',
    styleUrls: ['./alta-edicion-catalogo-imagen.component.css']
  })

  export class AltaEdicionCatalogoImagenComponent implements OnInit {

    @Input() catalogoImagenesReceive: CatalogoImagenes = new CatalogoImagenes();
    @Input() moduloReceive: string;
    @Output() catalogoImagenesSaved = new EventEmitter();
    @Output() catalogoImagenesDelete = new EventEmitter();
    catalogoImagenes: CatalogoImagenes = new CatalogoImagenes();
    submitted = false;
    archivoSeleccionado: File;
    isEntidad:boolean = false;

    public imagePath;
    imgURL: any;
    public message: string
    rutaImagen: Config = Config.API_ENDPOINT;

    constructor(public modalCatalogoImagen: ModalCatalogoImagenService,
                public catalogoImagenesService: CatalogoImagenesService) { }

    ngOnInit() {
      this.getCatalogoImagen();
    }

    getCatalogoImagen(): void {
      if (this.catalogoImagenesReceive != null && this.catalogoImagenesReceive.id !== undefined && this.catalogoImagenesReceive.id !== null) {
        this.catalogoImagenesService.get(this.catalogoImagenesReceive.id).subscribe((data) => {
          if (data) {
            this.catalogoImagenes = data;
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

      if (this.archivoSeleccionado != null) {
        const formData = new FormData();

        formData.append('imagen', this.archivoSeleccionado);
        formData.append('modulo', this.moduloReceive);
        formData.append('catalogImagenes', this.catalogoImagenes != null ? JSON.stringify(this.catalogoImagenes) : JSON.stringify(new CatalogoImagenes()));

      this.catalogoImagenesService.guardar(formData).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            text: 'La imagen se guardo correctamente.',
            position: 'top',
          });

          this.catalogoImagenesSaved.emit(data);
          this.modalCatalogoImagen.cerrarModal();
        }
      }, error => {
        Swal.fire({
          type: 'error',
          title: 'Error',
          position: 'top',
          text: error.error.message
        });
      });
    }else{
      Swal.fire({
        type: 'warning',
        text: 'La imagen es obligatoria.',
        position: 'top',
      });
      }
    }

    actualizar(): void {
      if(this.moduloReceive === 'Entidad'){
        this.isEntidad = true;
      }

      const formData = new FormData();

      formData.append('imagen', this.archivoSeleccionado);
      formData.append('catalogoImagenesDto', this.catalogoImagenes != null ? JSON.stringify(this.catalogoImagenes) : JSON.stringify(new CatalogoImagenes()));
      formData.append('isEntidad', '' +  this.isEntidad);

      this.catalogoImagenesService.actualizar(formData).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            text: 'La imagen se actualizó correctamente.',
            position: 'top',
          });

          this.catalogoImagenesSaved.emit(data);
          this.modalCatalogoImagen.cerrarModal();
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
      if (this.catalogoImagenes.id) {
        this.actualizar();
      } else {
        this.guardar();
      }
    }

    seleccionarArchivo(event) {
      console.log(event);

      if (event.target.files === 0){
        Swal.fire({
          type: 'success',
          text: 'No se selecciono una imagen.',
          position: 'top',
        });
      }else{

        this.archivoSeleccionado = event.target.files[0];

        var mimeType = event.target.files[0].type;

        if (mimeType.match(/image\/*/) == null) {
          Swal.fire({
            type: 'warning',
            text: 'Solo se permite seleccionar imagenes.',
            position: 'top',
          });
     }else{
       var reader = new FileReader();
       this.imagePath = event.target.files;
       reader.readAsDataURL(event.target.files[0]);
       reader.onload = (_event) => {
       this.imgURL = reader.result;
          }
    }
  }

      //  this.subirArchivo();
    }

    subirArchivo() {

      if (this.archivoSeleccionado != null) {

        const formData = new FormData();
        formData.append('archivo', this.archivoSeleccionado);
      }
    }

    eliminarImagenTemporal(){
      this.imgURL = null;
      this.archivoSeleccionado = null;
    }

    eliminarImagen(){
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
          this.imgURL = null;
          this.archivoSeleccionado = null;
          this.catalogoImagenesDelete.emit(this.catalogoImagenes);
          this.modalCatalogoImagen.cerrarModal();
        }
      });
    }

  }
