import { Component, OnInit, ViewChild, Input } from '@angular/core';
import { DatatableConfigGeneral } from '../../data-table-config/data-tabla-collapse';
import { MatTableDataSource, MatSort, MatPaginator } from '@angular/material';
import { CatalogoAreaAdministrativaService } from '../../services/catalogo-area-administrativa.service';
import { ExcelService } from "../../services/excel-service";
import Swal from 'sweetalert2';
import { Router } from '@angular/router';
import { TitularesAreaAdministrativa } from 'src/app/model/titular-area-administrativa';

@Component({
  selector: 'app-reporte-titular',
  templateUrl: './reporte-titulares.component.html',
  styleUrls: ['./reporte-titulares.component.css', '../../data-table-config/css/data-table-animation.css'],
  animations: [DatatableConfigGeneral],
})

export class ReporteTitularComponent implements OnInit {
      
  listaTitulares: TitularesAreaAdministrativa[] = [];
  listaTitularesSource = new MatTableDataSource<TitularesAreaAdministrativa>([]);

    displayedcolumnsTitularAreaAdministrativa: string[] = [
    'descripcionDependencia','rol', 'nombre', 'cargo', 'correo', 'telefono1', 'telefono2'
  ];
 
  activar = false;

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  expandedElement: TitularesAreaAdministrativa = new TitularesAreaAdministrativa();  
  @Input() index: number = null;
  banderaFiltro = false;
  valor: any;

  constructor(public catalogoAreaAdministrativaService: CatalogoAreaAdministrativaService,
              public excelService: ExcelService,
              public router: Router) { }

  ngOnInit() {

 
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
      
      this.getlistaTitulares();
  }

  
  descargarExcel(){
    this.excelService.exportexcel();
  }

  getlistaTitulares(): void {
    this.catalogoAreaAdministrativaService.getReporteTitulares().subscribe(
      (data) => {
        if (data) {

          data.forEach(item => {
            if (item.descripcionDependencia != null) {                
              this.listaTitulares.push(item);              
            }
          });

          this.listaTitularesSource = new MatTableDataSource<TitularesAreaAdministrativa>(this.listaTitulares);
          this.listaTitularesSource.sort = this.sort;
          this.listaTitularesSource.paginator = this.paginator;
          Swal.close();
        }

      }, error => {
        alert(error);
      }
    );
  }

 
  habilitarFiltro() {
    if (this.banderaFiltro != null && this.banderaFiltro === true) {
      this.banderaFiltro = false;
    } else  {
      this.banderaFiltro = true;
    }
}

filterTitularAreAdmininistrativa(filterValue: KeyboardEvent) {
  this.listaTitularesSource.filter = this.valor.trim().toLowerCase();
}

limpiarFilter() {
this.listaTitularesSource.filter = '';
this.valor = '';
}

}
