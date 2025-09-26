import { Component, OnInit, Output, EventEmitter, QueryList, ViewChild } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { AnuenciaService } from '../services/anuencia.service';
import { Anuencia } from '../model/anuencia';
import { AnuenciaLote } from '../model/anuencia-lote';
import { AnuenciaLotesService } from '../services/anuencia-lotes.service';
import { DatePipe, Location } from '@angular/common';
import { Big } from 'big.js';
import { PeriodoAdministracionService } from '../services/periodo-administracion.service';
import { PeriodoAdministracionDto } from '../model/periodo-administracion-dto';
import { Config } from '../config/config';
import Swal from 'sweetalert2';
import {MatPaginator, MatPaginatorIntl, MatSort, MatTable, MatTableDataSource} from '@angular/material';
import { DatatableConfigGeneral } from '../data-table-config/data-tabla-collapse';
import { ModalVerDocumentoService } from '../anuencia-consulta/visualizar-documento/modal-ver-documento.service';
import { SubCategoriaDocumentoRequerido } from "../model/sub-categoria-documento-requerido";
import { VisualizarDocumentoService } from '../services/visualizar-documento.service';

@Component({
  selector: 'verificarQR',
  templateUrl: './verificarQR.component.html',
  styleUrls: ['./verficarQR.component.css',
  '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral]
})

export class VerificarQRComponent implements OnInit {
  idAnuencia: string = null;
  anuencia: Anuencia = new Anuencia();
  listaLotes: AnuenciaLote[] = [];
  fechaAutorizacionAnuencia: any;
  rutaImagen: Config = Config.API_ENDPOINT;
  periodoAdministracion: PeriodoAdministracionDto;
  preloader: boolean = false;
  activo: boolean = false;
  showLotes: boolean = false;

  listaAnuenciasLotesDataSource = new MatTableDataSource<AnuenciaLote>([]);
  // @ViewChildren(MatPaginator) paginatorLotes = new QueryList<MatPaginator>();
  // @ViewChildren(MatSort) sortLotes = new QueryList<MatSort>();

  @ViewChild(MatPaginator) paginatorLotes: MatPaginator;
  @ViewChild(MatSort) sortLotes: MatSort;
  displayedColumnsAnuenciasLotes: string[] =
    ['numeroLote', 'cantidad', 'unidadMedida', 'descripcionLoteAbrev', 'descripcion', '#'];//, 'precioEstimado', 'monto', 'estatus'

  listaSubCategoriaDocumentos = new MatTableDataSource<SubCategoriaDocumentoRequerido>([]);
  @ViewChild(MatSort) sortDocumentos = new QueryList<MatSort>();
  displayedColumnsRecursoDocumento: string[] = ['descripcion', 'nombreArchivo'];

  expandedElement: AnuenciaLote = new AnuenciaLote();
  expandedResumen: boolean = false;
  expandedDocumentos: boolean = false;

  cantidadLotes: number;
  //totalLotes: Big = new Big(0.00);

  paramVerDocSend: any;

  constructor(
    private activatedRoute: ActivatedRoute,
    private datePipe: DatePipe,
    public anuenciaService: AnuenciaService,
    public anuenciaLotesService: AnuenciaLotesService,
    public periodoAdministracionService: PeriodoAdministracionService,
    public modalVerDocumentoService: ModalVerDocumentoService,
    public visualizarDocumentoService: VisualizarDocumentoService
  ) { }

  ngOnInit() {
    this.periodoAdministracionService.getConfiguracionPeriodo()
      .subscribe((data) => {
        this.periodoAdministracion = data;
      }, error => {
        Swal.fire({ type: 'error', title: 'Error', position: 'top', text: error.message });
      });

    this.activatedRoute.paramMap
      .subscribe(params => {
        this.showPanelLoader();
        this.inicializarValores();

        if (params.get('id')) {
          this.idAnuencia = params.get('id');
          this.getAnuenciaByHash(this.idAnuencia);
        } else {
          this.hidePanelLoader();
          Swal.fire({ type: 'error', title: 'Error', position: 'top', text: 'No se específico ninguna anuencia.' });
        }
      });
  }

  getAnuenciaByHash(idAnuencia: string): void {
    this.anuenciaService.obtenerAnuenciaByHash(idAnuencia)
      .subscribe((data) => {
        this.anuencia = data;
        //console.log(this.anuencia);
        this.fechaAutorizacionAnuencia = this.datePipe.transform(this.anuencia.fechaAutorizacionAnuencia, 'dd/MM/yyyy');
        if (this.showLotes) this.getLotes(this.anuencia.id);
        else this.hidePanelLoader();
        // this.activo = true;
      }, error => {
        this.hidePanelLoader();
        Swal.fire({ type: 'error', title: 'Error', position: 'top', text: error.error.message });
      }
    );
  }

  getLotes(idAnuencia: number): void {
    this.anuenciaLotesService.getLotesDetalle(idAnuencia)
      .subscribe((response) => {
        this.listaLotes = response;

        this.listaLotes = this.listaLotes.sort((a, b): number => {
          if (a.numeroLote < b.numeroLote) { return -1; }
          if (a.numeroLote > b.numeroLote) { return 1; }
          return 0;
        });

        this.listaAnuenciasLotesDataSource = new MatTableDataSource<AnuenciaLote>(this.listaLotes);
        this.listaAnuenciasLotesDataSource.sort =  this.sortLotes;//.toArray()[1];
        this.listaAnuenciasLotesDataSource.paginator = this.paginatorLotes;//.toArray()[1];

        for (let lote of this.listaLotes) {
          if (!!lote.subCategoria.documentosRequeridos) {
            lote.subCategoria.documentosRequeridos = lote.subCategoria.documentosRequeridos.sort((a, b): number => {
              if (a.descripcionDocumento < b.descripcionDocumento) { return -1; }
              if (a.descripcionDocumento > b.descripcionDocumento) { return 1; }
              return 0;
            });

            for (let documentoRequerido of lote.subCategoria.documentosRequeridos) {
              if (!!documentoRequerido.subCategoriaDocumentoDtos) {
                documentoRequerido.subCategoriaDocumentoDtos = documentoRequerido.subCategoriaDocumentoDtos.sort((a, b): number => {
                  if (a.nombre < b.nombre) { return -1; }
                  if (a.nombre > b.nombre) { return 1; }
                  return 0;
                });
              }
            }
          }
        }

        this.loteRecalculo();
        this.hidePanelLoader();
        }, error => {
          this.hidePanelLoader();
          Swal.fire({ type: 'error', title: 'Error', position: 'top', text: error.error.message });
        }
      );
  }

  inicializarValores(): void {
    this.idAnuencia = '';

    this.anuencia = null;
    this.listaLotes = [];
    this.fechaAutorizacionAnuencia = null;
    this.periodoAdministracion = null;

    this.listaAnuenciasLotesDataSource = new MatTableDataSource<AnuenciaLote>([]);
    this.listaSubCategoriaDocumentos = new MatTableDataSource<SubCategoriaDocumentoRequerido>([]);

    this.expandedElement = null;
    this.expandedResumen = false;
    this.expandedDocumentos = false;

    this.cantidadLotes = 0;
    //this.totalLotes = new Big(0.00);
  }

  showPanelLoader(): void {
    this.preloader = true;
  }

  hidePanelLoader(): void {
    this.preloader = false;
  }

  expandirDatos(elemento: AnuenciaLote, activador: string) {
    if (this.expandedElement !== null && this.expandedElement !== elemento) {
      this.expandedResumen = false;
      this.expandedDocumentos = false;
    }

    if (this.expandedElement === elemento) {
      if (activador === 'Resumen') {
        if (this.expandedResumen) {
          if (!this.expandedDocumentos) this.expandedElement = null;
        }

        this.expandedResumen = !this.expandedResumen;
      } else if (activador === 'Documentos') {
        if (this.expandedDocumentos) {
          if (!this.expandedResumen) this.expandedElement = null;
        }

        this.expandedDocumentos = !this.expandedDocumentos;
      }
    } else {
      this.expandedElement = elemento;

      if (activador === 'Resumen') this.expandedResumen = true;
      else if (activador === 'Documentos') this.expandedDocumentos = true;
    }
  }

  loteRecalculo(): void {
    this.cantidadLotes = 0;
    //this.totalLotes = new Big(0.00);

    if (this.listaLotes.length > 0) {
      this.listaLotes.map(lote => {
        if (lote.activo == true) {
          this.cantidadLotes += 1;
          //this.totalLotes = this.totalLotes.plus(lote.monto);
        }
      });
    }
  }

  obtenerExtension(nombreDocumento:string): string {
    let lastIndexOf = nombreDocumento.lastIndexOf(".");
    let extension =  nombreDocumento.substring(lastIndexOf).toLowerCase();

    return extension;
  }

  evaluarDocumento(criterio: string, documento: any): boolean {
    return this.obtenerExtension(documento.descripcion) == `.${criterio}`;
  }

  visualizarDocumento(tipoReporte: any, esDetallado: string) {
    this.visualizarDocumentoService.ver(this.anuencia.id, tipoReporte, esDetallado);

    // let parametros = {
    //   reporte: tipoReporte,
    //   idAnuencia: this.anuencia.id,
    //   esDetallado: esDetallado
    // };
    //
    // this.paramVerDocSend = parametros;
    // this.modalVerDocumentoService.abrirModal();
  }



  descargarDocumento(id: number) {
    this.anuenciaLotesService.descargarRecursoDocumento(id)
      .subscribe((data) => {
        if (data) {
          let byteCharacters = atob(data.file);
          let byteNumbers = new Array(byteCharacters.length);

          for (var i = 0; i < byteCharacters.length; i++) {
            byteNumbers[i] = byteCharacters.charCodeAt(i);
          }

          var byteArray = new Uint8Array(byteNumbers);
          var file = new Blob([byteArray]);
          var fileURL = URL.createObjectURL(file);

          const anchor = document.createElement('a');
          anchor.download = data.fileName;
          anchor.href = fileURL;
          anchor.click();
        }
      }, error => {
        alert(error);
      });
  }

}
