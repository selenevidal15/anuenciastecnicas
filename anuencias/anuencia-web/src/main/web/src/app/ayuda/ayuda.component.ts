import { Component, OnInit } from '@angular/core';
import {ModalAyudaService} from './modal-ayuda.service';

@Component({
  selector: 'app-ayuda',
  templateUrl: './ayuda.component.html',
  styleUrls: ['./ayuda.component.css']
})
export class AyudaComponent implements OnInit {

  constructor(public modalAyudaService: ModalAyudaService) { }

  ngOnInit() {
  }

}
