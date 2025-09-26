import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { CatalogoAreaAdministrativaDto } from 'src/app/model/catalogo-area-administrativa-dto';
import { DatePipe } from '@angular/common';
import { DomSanitizer } from '@angular/platform-browser';
import { CatalogoAreaAdministrativaService } from 'src/app/services/catalogo-area-administrativa.service';
import Swal from 'sweetalert2';
import { ModalCatAreaAdministrativaService } from './modal-cat-area-administrativa.service';
import { MunicipioService } from 'src/app/services/municipio.service';
import { EntidadFederativaService } from 'src/app/services/entidad-federativa.service';
import { EntidadFederativaDto } from 'src/app/model/entidad-federativa-dto';
import { Router } from '@angular/router';
import { MunicipioDto } from 'src/app/model/municipio-dto';
import { CatalogoEntidadesDto } from 'src/app/model/catalogo-entidades-dto';
import { CatalogoEntidadService } from 'src/app/services/catalogo-entidad.service';
import {PermisoService} from 'src/app/services/permiso.service';

@Component({
  selector: 'app-alta-edicion-cat-area-administrativa',
  templateUrl: './alta-edicion-cat-area-administrativa.component.html',
  styleUrls: ['./alta-edicion-cat-area-administrativa.component.css']
})
export class AltaEdicionCatAreaAdministrativaComponent implements OnInit {

  submitted : boolean;
  areaAdministrativa : CatalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();


  listaEntidadesFederativas: EntidadFederativaDto[] = [];
  listaMunicipios: MunicipioDto[] = [];
  listaEntidades: CatalogoEntidadesDto[] = [];

  idEntidadFederativa: any;
  idMunicipio: any;
  idEntidad: number;

  @Input() areaAdministrativaReceive : CatalogoAreaAdministrativaDto;
  @Input() index = 0;

  @Output() areaAdministrativaSaved = new EventEmitter<any>();

  constructor(public catalogoAreaAdministrativaService : CatalogoAreaAdministrativaService,
              public modalCatAreaAdministrativaService : ModalCatAreaAdministrativaService,
              public municipioService: MunicipioService,
              public entidadFederativaService: EntidadFederativaService,
              public catalogoEntidadesService: CatalogoEntidadService,
              public permisoService: PermisoService,
              public datePipe : DatePipe,
              public domSanitizer : DomSanitizer,
              public router: Router) { }

  ngOnInit() {
    if (this.areaAdministrativaReceive != null && this.areaAdministrativaReceive.id !== undefined && this.areaAdministrativaReceive.id !== null) {
      this.getAreaAdministrativa();
      this.getEntidades();
      this.getMunicipios();
      this.getEntidadesFederativas();
    } else {
      this.getEntidadesFederativas();
      this.getEntidades();
    }
  }

  guardar(): void {
    Swal.fire({
      html: 'Cargando...',
      allowEnterKey: false,
      allowEscapeKey: false,
      allowOutsideClick: false,
      background: 'transparent',
      onBeforeOpen: () => {
        Swal.showLoading();
      }
    });

    this.catalogoAreaAdministrativaService.guardar(this.areaAdministrativa).subscribe((data) => {
        if (data) {
            Swal.fire({
                type: 'success',
                text: 'El área administrativa se guardó con éxito.',
                position: 'top',
                showConfirmButton: true,
                allowOutsideClick: false,
                width: 500
            });

            this.areaAdministrativaSaved.emit(data);
            this.modalCatAreaAdministrativaService.cerrarModal();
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
      this.catalogoAreaAdministrativaService.actualizar(this.areaAdministrativa).subscribe((data) => {
          if (data) {
              Swal.fire({
                  type: 'success',
                  text: 'El área administrativa se actualizó con éxito.',
                  position: 'top',
              });

              this.areaAdministrativaSaved.emit(data);
              this.modalCatAreaAdministrativaService.cerrarModal();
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

  getAreaAdministrativa(): void {
    this.catalogoAreaAdministrativaService.get(this.areaAdministrativaReceive.id).subscribe((data) => {
      this.areaAdministrativa = data;

      this.idEntidad = this.areaAdministrativa.idEntidad;
      this.idMunicipio = this.areaAdministrativa.idMunicipio;
      this.idEntidadFederativa = this.areaAdministrativa.idEntidadFederativa;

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
      if (this.areaAdministrativa.id) {
          this.actualizar();
      } else {
          this.guardar();
      }
  }

  getEntidadesFederativas(): void {
    this.entidadFederativaService.list().subscribe((data) => {
      if(data.length > 0) {
        this.listaEntidadesFederativas = data;
        this.listaEntidadesFederativas.sort((a,b): number => {
          if(a.descripcion > b.descripcion){
            return 1;
          }
          if(a.descripcion < b.descripcion){
            return -1;
          }

          return 0;
        });

        const entidadFederativa = this.listaEntidadesFederativas.find(item => item.descripcion === 'Tabasco');

        if(this.areaAdministrativa.idEntidadFederativa == null) {
          this.idEntidadFederativa = entidadFederativa.id;
          this.getMunicipioByEntidadFederativa();
        }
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

  getEntidades(): void {
    this.catalogoEntidadesService.list().subscribe((data) => {
      if(data.length > 0) {
        this.listaEntidades = data;

        this.listaEntidades.sort((a,b) => {
          if(a.formatoSalida > b.formatoSalida) {
            return 1;
          }
          if(a.formatoSalida < b.formatoSalida) {
            return -1;
          }
          return 0;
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

  getMunicipios(): void {
    this.municipioService.list().subscribe((data) => {
      if(data.length > 0){
        this.listaMunicipios  = data;
      }
    });
  }

  getMunicipioByEntidadFederativa(): void {
    if(this.idEntidadFederativa != null && this.idEntidadFederativa !== 0) {
      this.idMunicipio = null;

      this.municipioService.getByEntidadFederativa(this.idEntidadFederativa).subscribe((data) => {
        if(data.length > 0) {
          this.listaMunicipios = data;

          this.listaMunicipios.sort((a, b): number => {
            if(a.descripcion > b.descripcion) {
              return 1;
            }
            if(a.descripcion < b.descripcion) {
              return -1;
            }
            return 0;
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
  }

  onMunicipioSelected(): void {
    if(this.idMunicipio !== undefined && this.idMunicipio != null) {
      let municipio = new MunicipioDto();
      municipio.id = this.idMunicipio;
      this.areaAdministrativa.idMunicipio = municipio.id;
    }
  }

  onEntidadSelected(): void {
    if(this.idEntidad !== undefined && this.idEntidad != null) {
      let entidad = new CatalogoEntidadesDto();
      entidad.id = this.idEntidad;
      this.areaAdministrativa.idEntidad = entidad.id;
    }
  }

  textRestriccion($event: any ): void {
    if (this.areaAdministrativa.codigo != null && this.areaAdministrativa.codigo !== '') {

      this.areaAdministrativa.codigo = this.areaAdministrativa.codigo.toUpperCase().replace(' ', '');
    }
  }
}
