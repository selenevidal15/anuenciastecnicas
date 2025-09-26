  import {Component, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
  import {ModalAltaEdicionSubcategoriaService} from './modal-alta-edicion-subcategoria.service';
  import Swal from 'sweetalert2';
  import {CatalogoSubCategoriaService} from '../../services/catalogo-sub-categoria.service';
  import {UnidadMedida} from '../../model/unidad_medida';
  import {AnuenciaLotesService} from '../../services/anuencia-lotes.service';
  import {SubCategoria} from '../../model/sub-categoria';
  import {Categoria} from '../../model/categoria';
  import {CatalogoCategoriaService} from '../../services/catalogo-categoria.service';
  import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
  import {ProyectoPartida} from '../../model/proyecto-partida';
  import {DatatableConfigGeneral} from '../../data-table-config/data-tabla-collapse';
  import {ModalPartidaCategoriaService} from '../partida-categoria/modal-partida-categoria.service';
  import {CatalogoColoresService} from '../../services/catalogo-colores.service';
  import {CatalogoColores} from '../../model/catalogo-colores';
  import {ModalAltaEdicionColoresService} from '../../alta-edicion-colores/modal-alta-edicion-colores.service';
  import { CatalogoImagenes } from '../../model/catalogo-imagenes';
  import {Config} from '../../config/config';
  import {PeriodoAdministracionService} from '../../services/periodo-administracion.service';
  import { CatalogoImagenesService } from '../../services/catalogo-imagenes.service';
  import {ModalCatalogoImagenService} from '../../alta-edicion-catalogo-imagen/modal-catalogo-imagen.service';
  import {ModalSubCategoriaUnidadService} from '../subcategoria-unidad-medida/modal-subcategoria-unidad-medida.service';

  @Component({
    selector: 'app-alta-edicion-subcategoria',
    templateUrl: './alta-edicion-subcategoria.component.html',
    styleUrls: ['./alta-edicion-subcategoria.component.css',
      '../../data-table-config/css/data-table-animation.css'],
    animations: [DatatableConfigGeneral],
  })
  export class AltaEdicionSubcategoriaComponent implements OnInit {
    @Input() categoriaReceive: Categoria = new Categoria();
    @Output() subCategoriaSaved = new EventEmitter();
    @Input() subCategoriaSend: SubCategoria = new SubCategoria();
    @Input() catColoresSend: CatalogoColores = new CatalogoColores();
    @Input() catImagenesSend: CatalogoImagenes = new CatalogoImagenes();
    @Input() moduloSend: string;

    @ViewChild(MatPaginator) paginator: MatPaginator;
    @ViewChild(MatSort) sort: MatSort;

    listaSubCatSource = new MatTableDataSource<SubCategoria>([]);

    displayedColumnsSubCat: string[] = ['#', 'descripcion', 'unidadMedida', 'orden', 'color', 'imagen'];
    expandedElement: ProyectoPartida = new ProyectoPartida();

    subcategoria: SubCategoria = new SubCategoria();
    submitted = false;
    listaUnidadesMedida: UnidadMedida[];
    listaSubCat: SubCategoria[] = [];
    unidadMedidaId: any;
    modalAltaEdicionSubCategoria = false;
    idColor: any;
    listaColores: CatalogoColores[] = [];
    codigoColor:any;
    rutaImagen: Config = Config.API_ENDPOINT;
    catalogoImagen: CatalogoImagenes = null;
    banderaEdicion: boolean = false;

    constructor(public modalSubcategoria: ModalAltaEdicionSubcategoriaService,
                public subCategoriaService: CatalogoSubCategoriaService,
                public anuenciaLotesService: AnuenciaLotesService,
                public categoriaService: CatalogoCategoriaService,
                public modalPartidaCategoria: ModalPartidaCategoriaService,
                public modalUnidadSubCategoria: ModalSubCategoriaUnidadService,
                public catalogoColoresService: CatalogoColoresService,
                public modalAltaEdicionColores: ModalAltaEdicionColoresService,
                public periodoAdministracion: PeriodoAdministracionService,
                public modalCatalogoImagen: ModalCatalogoImagenService,
                public catalogoImagenesService: CatalogoImagenesService) {
    }

    ngOnInit() {
      this.getUnidadesMedida();
      this.obtenerSubCatByCateria();
      this.getColores();
    }

    obtenerSubCatByCateria(): void {

      this.subCategoriaService.getbyCategoria(this.categoriaReceive.id).subscribe((response) => {
        if (response) {
          if (response.length > 0) {
            response = response.sort((a, b): number => {
              if (a.orden > b.orden) { return 1; }
              if (a.orden < b.orden) { return -1; }
              return 0;
            });

            this.listaSubCat = response;
            // @ts-ignore
            this.listaSubCatSource = new MatTableDataSource<SubCategoria>(this.listaSubCat);
            this.listaSubCatSource.sort = this.sort;
            this.listaSubCatSource.paginator = this.paginator;
          }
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

    getUnidadesMedida(): void {
      this.anuenciaLotesService.getUnidadesMedida().subscribe((response) => {

        if (response.length > 0) {
          response = response.sort((a, b): number => {
            if (a.descripcion > b.descripcion) { return 1; }
            if (a.descripcion < b.descripcion) { return -1; }
            return 0;
          });

          this.listaUnidadesMedida = response;
        }
      });
    }

    guardar(): void {
      const color = new CatalogoColores();
      color.id = this.idColor;

      this.subcategoria.color = color;

      this.subcategoria.imagen = this.catalogoImagen;

      const unidaMedida = new UnidadMedida();
      unidaMedida.id = this.unidadMedidaId;

      this.subcategoria.unidadMedida = unidaMedida;
      this.subcategoria.idCategoria = this.categoriaReceive.id;

      this.subCategoriaService.guardar(this.subcategoria).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            // tslint:disable-next-line:max-line-length
            text: ' El subcategoria se guardo correctamente.',
            position: 'top',
          });

          this.refresTableSubCAat(data);
          this.cerrarModalSubCat();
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

      this.subcategoria.color = color;

      this.subcategoria.imagen = this.catalogoImagen;

      if(this.subcategoria.unidadMedida != null){
        this.subcategoria.unidadMedida.id = this.unidadMedidaId;
      }else{
        const unidaMedida = new UnidadMedida();
        unidaMedida.id = this.unidadMedidaId;

        this.subcategoria.unidadMedida = unidaMedida;
      }


      this.subCategoriaService.actualizar(this.subcategoria).subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            // tslint:disable-next-line:max-line-length
            text: 'El subcategoria se actualizó correctamente.',
            position: 'top',
          });

          this.refresTableSubCAat(data);
          this.cerrarModalSubCat();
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

    getCategoria(): void {}

    onSumit() {
      if (this.subcategoria.id) {
        this.actualizar();
      } else {
        this.guardar();
      }
    }

    editatSubCat(element: SubCategoria) {
      this.subcategoria = element;

      if (element.unidadMedida != null) {
        this.unidadMedidaId = element.unidadMedida.id;
      }

      element.color != null ? this.idColor = element.color.id : this.idColor = null;
      element.color != null ? this.codigoColor = element.color.color : this.idColor = null;

      element.imagen != null ? this.catalogoImagen = element.imagen : this.catalogoImagen = null;

      this.modalAltaEdicionSubCategoria = true;
    }

    nuevoSubCat() {
      this.subcategoria = new SubCategoria();
      this.modalAltaEdicionSubCategoria = true;
    }

    cerrarModalSubCat() {
      this.modalAltaEdicionSubCategoria = false;
      this.subcategoria = new SubCategoria();
      this.unidadMedidaId = null;
      this.idColor = null;
      this.codigoColor = null;
      this.catalogoImagen = null;
    }

    refresTableSubCAat(subCat: SubCategoria) {
      let asigned = false;

      this.listaSubCat.forEach(item => {
        if (item.id === subCat.id) {
          Object.assign(item, subCat);
          asigned = true;
        }
      });

      if (!asigned) {
        this.listaSubCat.push(subCat);
      }

      this.listaSubCat = this.listaSubCat.sort((a, b): number => {
        if (a.orden > b.orden) { return 1; }
        if (a.orden < b.orden) { return -1; }
        return 0;
      });


      this.listaSubCatSource = new MatTableDataSource<SubCategoria>(this.listaSubCat);
      this.listaSubCatSource.sort = this.sort;
      this.listaSubCatSource.paginator = this.paginator;
    }

    cambiarEstadoPartida(changeSubCategoria: SubCategoria) {
      let mensaje = '';

      if (changeSubCategoria.activo === true) {
        mensaje = 'desactivar';
      } else {
        mensaje = 'activar';
      }

      // @ts-ignore
      Swal.fire({
        text: '¿Desea '  + mensaje + ' la Subcategoria?',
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
          let estado = false;

          if (changeSubCategoria.activo === true) {
            estado = false;
          } else {
            estado = true;
          }

          let subCategoria = new SubCategoria();
          subCategoria = changeSubCategoria;
          subCategoria.activo = estado;

          this.subCategoriaService.actualizar(subCategoria).subscribe((response) => {
            if (response) {
              const mesajeEstado = response.activo ? 'activado' :  'desactivado';

              Swal.fire({
                type: 'success',
                text: 'La Subcateogoria se ha ' + mesajeEstado,
                position: 'top',
              });

              this.refresTableSubCAat(response);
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
      });
    }

    asociarPartidaSubCategoria(subcategoria: SubCategoria): void {
      this.subCategoriaSend = subcategoria;

      this.modalPartidaCategoria.abrirModal();
    }

    asociarUnidadSubCategoria(subcategoria: SubCategoria):void{
      this.subCategoriaSend = subcategoria;
      this.modalUnidadSubCategoria.abrirModal();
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
      this.moduloSend = "CatSubcategoria";
      this.modalCatalogoImagen.abrirModal();
    }

    recibirCatImagenes(catImagenSend: CatalogoImagenes){
      this.banderaEdicion = true;
      this.catalogoImagen = new CatalogoImagenes();
      this.catalogoImagen =  catImagenSend;
      console.log('soy subcategoria', catImagenSend)
    //  this.obtenerLIstaImagenes();
    }

    editarImagen(catImagen: CatalogoImagenes): void{
      this.banderaEdicion = false;
      this.catImagenesSend = catImagen;
      this.moduloSend = "CatSubcategoria";

      this.modalCatalogoImagen.abrirModal();
    }

    eliminarImagen(subCategoria: SubCategoria): void{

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
          this.subCategoriaService.deleteImagen(subCategoria).subscribe(
            (data) => {
              Swal.fire({
                type: 'success',
                text: 'La imagen se elimino correctamente.',
                position: 'top',
              });
              this.refresTableSubCAat(data);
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
      this.subCategoriaService.deleteImagen(this.subcategoria).subscribe(
        (data) => {
          Swal.fire({
            type: 'success',
            text: 'La imagen se elimino correctamente.',
            position: 'top',
          });
          this.refresTableSubCAat(data);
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
