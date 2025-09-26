import {Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import Swal from "sweetalert2";
import {Proyecto} from '../../model/proyecto';
import {ModalProyectoService} from '../modal-proyecto.service';
import {CatProyectoService} from '../../services/cat-proyecto.service';
import {CatalogoAreaAdministrativaService} from '../../services/catalogo-area-administrativa.service';
import {CatalogoEntidadService} from '../../services/catalogo-entidad.service';
import {CatProgramaService} from '../../services/cat-programa.service';
import {CatalogoEntidadesDto} from '../../model/catalogo-entidades-dto';
import {CatalogoAreaAdministrativaDto} from '../../model/catalogo-area-administrativa-dto';
import {CatalogoPrograma} from '../../model/catalogo-programa';
import {Ejercicio} from '../../model/ejercicio';

@Component({
  selector: 'app-alta-edicion-proyecto',
  templateUrl: './alta-edicion-proyecto.component.html',
  styleUrls: ['./alta-edicion-proyecto.component.css']
})
export class AltaEdicionProyectoComponent implements OnInit {
  @Input() proyectoReceive: Proyecto = new Proyecto();
  @Output() proyectoSaved = new EventEmitter();
  proyecto: Proyecto = new Proyecto();
  listaEntidades: CatalogoEntidadesDto[] = [];
  listaUnidadesAdm: CatalogoAreaAdministrativaDto[] = [];
  listaProgramas: CatalogoPrograma [] = [];
  ejercicioVigente: Ejercicio = new Ejercicio();


  @ViewChild("corrienteCheck") radioYes: ElementRef;
  @ViewChild("inversionCheck") radioNo: ElementRef;


  areaAdministrativaSelect: CatalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();
  entidaSelect: CatalogoEntidadesDto = new CatalogoEntidadesDto();
  programaSelect: CatalogoPrograma = new CatalogoPrograma();

  submitted: boolean;
  idEntidad: any;
  idUnidadAdmin: any;
  idPrograma: any;

  constructor(
      public modalProyectoService: ModalProyectoService,
      public proyectoService: CatProyectoService,
      public unidadAdminsitrativaService: CatalogoAreaAdministrativaService,
      public entidadService: CatalogoEntidadService,
      public  programaService: CatProgramaService,
  ) {
  }

  ngOnInit() {
    this.getProyecto();
    this.getProgramas();
    this.getEntidades();
    this.getUnidadesAdm();
    this.getEjercicioVigente();
  }

  guardar(): void {

    this.proyectoService.guardar(this.proyecto).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: ' El proyecto se guardo correctamente.',
          position: 'top',
        });

        this.proyectoSaved.emit(data);
        this.modalProyectoService.cerrarModal();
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
    this.proyectoService.actualizar(this.proyecto).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'El proyecto se actualizó correctamente.',
          position: 'top',
        });

        this.proyectoSaved.emit(data);
        this.modalProyectoService.cerrarModal();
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

    if (this.proyectoReceive != null && this.proyectoReceive.id !== undefined && this.proyectoReceive.id !== null) {

      this.proyectoService.get(this.proyectoReceive.id).subscribe((data) => {
        if (data) {
          this.proyecto = data;
          this.idPrograma = this.proyecto.idPrograma;
          this.idUnidadAdmin = this.proyecto.idAreaAdministrativa;
          this.idEntidad = this.proyecto.idEntidad;
          this.proyecto.gastoCorriente != null &&  this.proyecto.gastoCorriente  === false ? $('#defaultInline1').attr('checked', 'true') : $('#defaultInline2').attr('checked', 'true');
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
    if( !$('#defaultInline1').is(':checked') && !$('#defaultInline2').is(':checked')) {
      Swal.fire({
        type: 'info',
        position: 'top',
        text: 'Es necesario seleccionar gasto corriente o inversion.',
        showConfirmButton: true,
        allowOutsideClick: false,
        width: 500,
      });

      return;
    }

    if (this.proyecto.id) {
      this.actualizar();
    } else {
      this.proyecto.ejercicio = this.ejercicioVigente.id;

      this.guardar();
    }
  }

  getEntidades(): void {

      this.entidadService.list().subscribe((data) => {
        if (data) {
           this.listaEntidades = data;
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

  getUnidadesAdm(): void {

    this.unidadAdminsitrativaService.list().subscribe((data) => {
      if (data) {
        this.listaUnidadesAdm = data;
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

  getProgramas(): void {

    this.programaService.list().subscribe((data) => {
      if (data) {
        this.listaProgramas = data;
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

  getEjercicioVigente(): void {

    this.proyectoService.getEjercicioVigente().subscribe((data) => {
      if (data) {
        this.ejercicioVigente = data;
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

  onProgramaSelected($event: {}) {
    if (this.idPrograma !== undefined && this.idPrograma != null) {

      const programa = new CatalogoPrograma();
      programa.id = this.idPrograma;

      const programaSelect = this.listaProgramas.find(item => {
        return item.id === this.idPrograma;
      });

      if (programaSelect != null) {
        this.programaSelect = programaSelect;
        this.proyecto.idPrograma = this.idPrograma;
      }
    }
  }

  onEntidadSelect($event: {}) {
    if (this.idEntidad !== undefined && this.idEntidad != null) {
      let entidad = new CatalogoEntidadesDto();
      entidad.id = this.idEntidad;



      const entidadSelect = this.listaEntidades.find(item => {
        return item.id === this.idEntidad;
      });

      if (entidadSelect != null) {
        this.entidaSelect = entidadSelect;
        this.proyecto.idEntidad = this.idEntidad;
      }
    }
  }

  onUnidadAdministrativaSelect($event: {}) {
    if(this.idUnidadAdmin !== undefined && this.idUnidadAdmin != null) {

      const adm = new CatalogoAreaAdministrativaDto();
      adm.id = this.idUnidadAdmin;

      const areaAdm = this.listaUnidadesAdm.find(item => {
        return item.id === this.idUnidadAdmin;
      });

      if (areaAdm != null) {
        this.areaAdministrativaSelect = areaAdm;
        this.proyecto.idAreaAdministrativa = this.idUnidadAdmin;
      }
    }
  }

  textRestriccion($event: any ): void {
    if (this.proyecto.codigo != null && this.proyecto.codigo !== '') {

      this.proyecto.codigo = this.proyecto.codigo.toUpperCase().replace(' ', '');
    }
  }

  setGastoCorriente(b: boolean) {
    this.proyecto.gastoCorriente = b;
  }
}
