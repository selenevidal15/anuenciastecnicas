import {Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import Swal from "sweetalert2";
import {Partida} from '../../model/partida';
import {ModalPartidaService} from '../modal-partida.service';
import {CatalogoPartidaService} from '../../services/catalogo-partida.service';
import {Ejercicio} from '../../model/ejercicio';

@Component({
  selector: 'app-alta-edicion-partida',
  templateUrl: './alta-edicion-partida.component.html',
  styleUrls: ['./alta-edicion-partida.component.css']
})
export class AltaEdicionPartidaComponent implements OnInit {
  @Input() partidaReceive: Partida = new Partida();
  @Output() partidaSaved = new EventEmitter();
  partida: Partida = new Partida();
  ejercicioVigente: Ejercicio = new Ejercicio();

  submitted: boolean;

  constructor(
      public modalPartidaService: ModalPartidaService,
      public partidaService: CatalogoPartidaService
  ) {
  }

  ngOnInit() {
    this.getPartida();
    this.getEjercicioVigente();
  }

  guardar(): void {

    this.partidaService.guardar(this.partida).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: ' La partida se guardo correctamente.',
          position: 'top',
        });

        this.partidaSaved.emit(data);
        this.modalPartidaService.cerrarModal();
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
    this.partidaService.actualizar(this.partida).subscribe((data) => {
      if (data) {
        Swal.fire({
          type: 'success',
          // tslint:disable-next-line:max-line-length
          text: 'La partida se actualizó correctamente.',
          position: 'top',
        });

        this.partidaSaved.emit(data);
        this.modalPartidaService.cerrarModal();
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

    if (this.partida.id) {
      this.actualizar();
    } else {
      this.partida.ejercicio = this.ejercicioVigente.id;

      this.guardar();
    }
  }


  getPartida(): void {

    if (this.partidaReceive != null && this.partidaReceive.id !== undefined && this.partidaReceive.id !== null) {

      this.partidaService.get(this.partidaReceive.id).subscribe((data) => {
        if (data) {
          this.partida = data;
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


  getEjercicioVigente(): void {

    this.partidaService.getEjercicioVigente().subscribe((data) => {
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


  textRestriccion($event: any ): void {
    if (this.partida.codigo != null && this.partida.codigo !== '') {

      this.partida.codigo = this.partida.codigo.toUpperCase().replace(' ', '');
    }
  }


}
