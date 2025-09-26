import {Component, OnInit} from '@angular/core';
import {PermisoService} from './services/permiso.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
  title = 'anuencias-app';

  constructor(public permisoService: PermisoService) {
  }

  ngOnInit() {

    if (sessionStorage.getItem('user') !== null) {
      this.permisoService.loadPermission(sessionStorage.getItem('user'));
    }
  }
}
