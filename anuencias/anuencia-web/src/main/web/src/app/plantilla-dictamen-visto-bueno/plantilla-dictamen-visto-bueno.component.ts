import {Component, Input, OnInit, ViewChild} from '@angular/core';
import {PlantillaOficio} from '../model/plantilla-oficio';
import {MatPaginator, MatSort, MatTableDataSource} from '@angular/material';
import {PlantillaDictamenVb} from '../model/plantilla-dictamen-vb';
import {PlantillaDictamenVbService} from '../services/plantilla-dictamen-vb.service';
import {ModalDictVbService} from './alta-edicion-dict-vb/modal-dict-vb.service';
import {DatatableConfigGeneral} from '../data-table-config/data-tabla-collapse';

@Component({
  selector: 'app-plantilla-ditamen-visto-bueno',
  templateUrl: './plantilla-dictamen-visto-bueno.component.html',
  styleUrls: ['./plantilla-dictamen-visto-bueno.component.css',
    '../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})
export class PlantillaDictamenVistoBuenoComponent implements OnInit {

  listaPlantillaDicVb: PlantillaDictamenVb [] = [];
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  listaDictVbDataSource: MatTableDataSource<PlantillaDictamenVb> = new MatTableDataSource<PlantillaDictamenVb>([]);

  displayedColumnsDicVb: string[] = ['#', 'tipo', 'usuario', 'fundamentoLegal',  'dictamen', 'notaPlantilla',  'fechaInicioVigencia'];
  expandedElement: PlantillaOficio = new PlantillaOficio();
  @Input() plantillaDictamenVbSend: PlantillaDictamenVb = new PlantillaDictamenVb();

  expandedElementVbDic: PlantillaDictamenVb = new PlantillaDictamenVb();


  constructor(public plantillaDictamenVbService: PlantillaDictamenVbService,
              public modalDictVbService: ModalDictVbService) { }

  ngOnInit() {
    this.obtenerPlantillaDictVb();
  }

  edicionDicVb(plantilla: PlantillaDictamenVb) {
    this.plantillaDictamenVbSend = plantilla;

    this.modalDictVbService.abrirModal();
  }

  obtenerPlantillaDictVb(): void {
    this.plantillaDictamenVbService.list().subscribe(
        (data) => {
          if (data) {
            this.listaPlantillaDicVb = data;

            this.listaPlantillaDicVb.sort((a, b) => {
              if (a.id > b.id) {
                return -1;
              } else if (a.id < b.id) {
                return 1;
              } else {
                return 0;
              }
            });

            // @ts-ignore
            this.listaDictVbDataSource = new MatTableDataSource<PlantillaDictamenVb>(this.listaPlantillaDicVb);
            this.listaDictVbDataSource.sort = this.sort;
            this.listaDictVbDataSource.paginator = this.paginator;
          }

        }, error => {
          alert(error);
        });
  }

  abrirModalPlantillaDictVb() {
    this.plantillaDictamenVbSend = null;
    this.modalDictVbService.abrirModal();
  }

  recibirPlantillaDicVb(plantilla: PlantillaDictamenVb) {
    let asigned = false;

    this.listaPlantillaDicVb.forEach(item => {
      if (item.id === plantilla.id) {
        Object.assign(item, plantilla);
        asigned = true;
      }
    });

    if (!asigned) {
      this.listaPlantillaDicVb.push(plantilla);
    }

    this.listaDictVbDataSource = new MatTableDataSource<PlantillaDictamenVb>(this.listaPlantillaDicVb);
    this.listaDictVbDataSource.sort = this.sort;
    this.listaDictVbDataSource.paginator = this.paginator;
  }
}
