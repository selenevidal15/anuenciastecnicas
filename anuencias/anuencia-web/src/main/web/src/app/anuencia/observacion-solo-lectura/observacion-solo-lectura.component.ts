import {Component, Input, OnInit} from '@angular/core';
import {ModalSoloLecturaService} from './modal-solo-lectura.service';
import {ParamObservacion} from '../../model/param-observacion';
import {AnuenciaObservacion} from '../../model/anuencia-observacion';

@Component({
  selector: 'app-observacion-solo-lectura',
  templateUrl: './observacion-solo-lectura.component.html',
  styleUrls: ['./observacion-solo-lectura.component.css']
})
export class ObservacionSoloLecturaComponent implements OnInit {
  @Input() observacionDetalle: AnuenciaObservacion = new AnuenciaObservacion();

  constructor(public modaSoloLectura: ModalSoloLecturaService) { }

  ngOnInit() {
  }

}
