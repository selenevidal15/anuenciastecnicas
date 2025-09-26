import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import Swal from 'sweetalert2';
import { CatalogoEntidadesDto } from 'src/app/model/catalogo-entidades-dto';
import { CatalogoEntidadService } from 'src/app/services/catalogo-entidad.service';
import { ModalSeguimientoEntidadesService } from './modal-seguimiento.service';
import { CatalogoAreaAdministrativaDto } from 'src/app/model/catalogo-area-administrativa-dto';
import { CatalogoAreaAdministrativaService } from 'src/app/services/catalogo-area-administrativa.service';

@Component({
    selector: 'app-seguimiento-cat-entidades',
    templateUrl: './seguimiento-cat-entidades.component.html',
    styleUrls: ['./seguimiento-cat-entidades.component.css']
  })
  export class SeguimientoCatEntidadesComponent implements OnInit {
    @Input() entidadReceive: CatalogoEntidadesDto;
    @Input() index: number;

    listaAreasTitular: CatalogoAreaAdministrativaDto[] = [];
    listaAreasUAF: CatalogoAreaAdministrativaDto[] = [];
    listaAreasTIC: CatalogoAreaAdministrativaDto[] = [];
    idAreaTitular: number;
    idAreaUAF: number;
    idAreaTIC: number;
    
    constructor(public catalogoEntidadService: CatalogoEntidadService,
      public catalogoAreaAdministrativaService: CatalogoAreaAdministrativaService,      
      public modalSeguimientoEntidades: ModalSeguimientoEntidadesService           
      ) { }

      ngOnInit() {        

        this.catalogoAreaAdministrativaService.obtenerAreasAdminPorEntidad(this.entidadReceive.id).subscribe((data) => {
          if(data != null) {
            this.listaAreasTitular = data;
            this.listaAreasUAF = data;
            this.listaAreasTIC = data;

            this.listaAreasTitular.sort((a, b) => {                
              if (a.rolAreaAdministrativa.id == 1)
                  this.idAreaTitular = a.id;
              if (a.descripcion > b.descripcion) {
                return 1;
              } else if (a.descripcion < b.descripcion) {
                return -1;
              } else {
                return 0;
              }
            });

            this.listaAreasUAF.sort((a, b) => {
              if (a.rolAreaAdministrativa.id == 2)
                 this.idAreaUAF = a.id;
              if (a.descripcion > b.descripcion) {
                return 1;
              } else if (a.descripcion < b.descripcion) {
                return -1;
              } else {
                return 0;
              }
            });

            this.listaAreasTIC.sort((a, b) => {
              if (a.rolAreaAdministrativa.id == 3)
                 this.idAreaTIC = a.id;
              if (a.descripcion > b.descripcion) {
                return 1;
              } else if (a.descripcion < b.descripcion) {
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
            text: error.error.message
          });
        });

      }

      
      guardar(): void {
        let mensaje: string = this.validarFormulario();
        if (mensaje == '') {            
            this.catalogoAreaAdministrativaService.actualizarRoles(this.idAreaTitular,this.idAreaUAF,this.idAreaTIC).subscribe((data) => {
              if (data) {
                Swal.fire({
                  type: 'success',
                  text: 'Las áreas administrativas se actualizaron con éxito.',
                  position: 'top',
              });
              }
          }, error => {
              Swal.fire({
                  type: 'error',
                  title: 'Error',
                  position: 'top',
                  text: error.error.message
              });
          });           
        }else {
          Swal.fire({ type: 'warning', position: 'top',
          html: `<br><div style="display: block;text-align: justify;">${mensaje}</div>` });
        }
      }

      validarFormulario(): string {
        let mensaje: string = '';
        if (this.idAreaTitular == this.idAreaUAF || this.idAreaTitular == this.idAreaTIC)
          mensaje = '<li>El área del Titular no se puede repetir</li>';
        if (this.idAreaUAF == this.idAreaTIC)
          mensaje = '<li>El área del UAF no se puede repetir</li>';
        return mensaje;
      }
      
      onSubmit() {    
        this.guardar();    
      }

  }