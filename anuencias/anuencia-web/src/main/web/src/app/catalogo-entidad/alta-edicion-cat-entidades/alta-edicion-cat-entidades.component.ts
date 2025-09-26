import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { CatalogoEntidadesDto } from 'src/app/model/catalogo-entidades-dto';
import { CatalogoEntidadService } from 'src/app/services/catalogo-entidad.service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { ModalCatEntidadesService } from './modal-cat-entidades.service';
import { TipoEntidad } from 'src/app/model/tipo-entidad';
import { TipoEntidadService } from 'src/app/services/tipo-entidad.service';
import { CatalogoImagenes } from '../../model/catalogo-imagenes';
import {Config} from '../../config/config';
import {PeriodoAdministracionService} from '../../services/periodo-administracion.service';
import { CatalogoImagenesService } from '../../services/catalogo-imagenes.service';
import {ModalCatalogoImagenService} from '../../alta-edicion-catalogo-imagen/modal-catalogo-imagen.service';


@Component({
  selector: 'app-alta-edicion-cat-entidades',
  templateUrl: './alta-edicion-cat-entidades.component.html',
  styleUrls: ['./alta-edicion-cat-entidades.component.css']
})
export class AltaEdicionCatEntidadesComponent implements OnInit {

  entidad: CatalogoEntidadesDto = new CatalogoEntidadesDto();
  listaTiposEntidad: TipoEntidad[] = [];

  idTipoEntidad: number;
  rutaImagen: Config = Config.API_ENDPOINT;
  catalogoImagen: CatalogoImagenes = null;
  banderaEdicion: boolean = false;


  @Input() entidadReceive: CatalogoEntidadesDto;
  @Input() index: number;
  @Input() catImagenesSend: CatalogoImagenes = new CatalogoImagenes();
  @Input() moduloSend: string;

  @Output() entidadSaved = new EventEmitter<any>();

  constructor(public catalogoEntidadService: CatalogoEntidadService,
              public tipoEntidadService: TipoEntidadService,
              public modalCatalogoEntidades: ModalCatEntidadesService,
              public router: Router,
              public periodoAdministracion: PeriodoAdministracionService,
              public modalCatalogoImagen: ModalCatalogoImagenService,
              public catalogoImagenesService: CatalogoImagenesService) { }

  ngOnInit() {
    if (this.entidadReceive != null && this.entidadReceive.id !== undefined && this.entidadReceive.id != null){
      this.getEntidad();
      this.getTiposEntidad();
    }
    else {
      this.getTiposEntidad();
    }
  }

  getEntidad() {
    this.catalogoEntidadService.get(this.entidadReceive.id).subscribe((data) => {
      if(data != null) {
        this.entidad = data;
        this.idTipoEntidad = this.entidad.idTipoEntidad;

        data.logotipo != null ? this.catalogoImagen = data.logotipo : this.catalogoImagen = null;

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

  getTiposEntidad() {
    this.tipoEntidadService.list().subscribe((data) => {
      this.listaTiposEntidad = data;

      this.listaTiposEntidad.sort((a,b) => {
        if(a.descripcionTipoEntidad > b.descripcionTipoEntidad) {
          return 1;
        }
        if(a.descripcionTipoEntidad < b.descripcionTipoEntidad) {
          return -1;
        }
        else {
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
    })
  }

  onSubmit() {
    if (this.entidad.id) {
      this.actualizar();
    } else {
      this.guardar();
    }
  }

  guardar(): void {

    this.entidad.logotipo = this.catalogoImagen;

    this.catalogoEntidadService.guardar(this.entidad).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'La entidad ' + this.entidad.formatoSalida + ' se guardó con éxito',
          position: 'top',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.entidadSaved.emit(data);
        this.modalCatalogoEntidades.cerrarModal();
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

    this.entidad.logotipo = this.catalogoImagen;

    this.catalogoEntidadService.actualizar(this.entidad).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          text: 'La entidad ' + this.entidad.formatoSalida + ' se actualizó con éxito.',
          position: 'top',
          showConfirmButton: true,
          allowOutsideClick: false,
          width: 500
        });

        this.entidadSaved.emit(data);
        this.modalCatalogoEntidades.cerrarModal();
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

  onTipoEntidadSelected(): void {
    if (this.idTipoEntidad !== undefined && this.idTipoEntidad != null) {
      let tipoEntidad = new TipoEntidad();
      tipoEntidad.id = this.idTipoEntidad;
      this.entidad.idTipoEntidad = tipoEntidad.id;
    }
  }

  textRestriccion($event: any ): void {
    if (this.entidad.codigo != null && this.entidad.codigo !== '') {

      this.entidad.codigo = this.entidad.codigo.toUpperCase().replace(' ', '');
    }
  }

  //CATALOGO DE IMAGENES

  abrirModalCatImagen() {
    this.catImagenesSend = null;
    this.moduloSend = "Entidad";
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
    this.moduloSend = "Entidad";

    this.modalCatalogoImagen.abrirModal();
  }

  eliminarImagen(entidad: CatalogoEntidadesDto): void{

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
        this.catalogoEntidadService.deleteImagen(entidad).subscribe(
          (data) => {
            Swal.fire({
              type: 'success',
              text: 'La imagen se elimino correctamente.',
              position: 'top',
            });
            this.entidadSaved.emit(data);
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
    this.catalogoEntidadService.deleteImagen(this.entidad).subscribe(
      (data) => {
        Swal.fire({
          type: 'success',
          text: 'La imagen se elimino correctamente.',
          position: 'top',
        });
        this.entidadSaved.emit(data);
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
