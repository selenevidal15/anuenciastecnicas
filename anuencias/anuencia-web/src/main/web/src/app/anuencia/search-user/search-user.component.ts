import {Component, EventEmitter, OnInit, Output} from '@angular/core';
import {Usuario} from '../../model/usuario';
import {UsuarioService} from '../../services/usuario.service';
import Swal from 'sweetalert2';

@Component({
    selector: 'app-search-user',
    templateUrl: './search-user.component.html',
    styleUrls: ['./search-user.component.css']
})
export class SearchUserComponent implements OnInit {
    usuarios: Usuario[] = [];
    textSearch: any;
    usuarioSeleccionado: any;
    @Output() selectUsuario = new EventEmitter();
    paqueteSeleccionado: any;
    constructor(public  usuarioService: UsuarioService) {
    }

    ngOnInit() {
    }

    search($event: KeyboardEvent) {
        if ($event.keyCode === 13) {
                this.buscarUsuario(this.textSearch);
        } else {
            this.usuarios = [];
        }
    }

    buscarUsuario(search: string): void {
        if (this.textSearch != null && this.textSearch.length > 0 && this.textSearch.length >= 4) {
            this.usuarioService.search(search).subscribe((data) => {
                if (data !== undefined && data.length > 0) {
                    this.usuarios = [];
                    this.usuarios = data;
                } else {
                    Swal.fire({
                        type: 'info',
                        // tslint:disable-next-line:max-line-length
                        text: 'No se encontraron resultados',
                        position: 'top',
                    });
                }
            }, error => err => {
                this.usuarios = [];
                this.textSearch = null;
                this.usuarioSeleccionado = null;

                Swal.fire({
                    type: 'error',
                    title: 'Error',
                    position: 'top',
                    text: err.message
                });
            });
        } else {

            if (this.textSearch == null || this.textSearch === undefined || this.textSearch === '') {
                Swal.fire({
                    type: 'info',
                    // tslint:disable-next-line:max-line-length
                    text: 'Es necesario capturar un usuario para realizar la busqueda',
                    position: 'top',
                });
            } else if (this.textSearch.length > 0 && this.textSearch.length < 4) {
                Swal.fire({
                    type: 'success',
                    // tslint:disable-next-line:max-line-length
                    text: 'Es necesario capturar almenos 4 letras para realizar la busqueda',
                    position: 'top',
                });
            }

        }
    }


    elegirUsuario(usuario: Usuario) {
        this.usuarioSeleccionado = usuario;
        this.textSearch = null;
        this.usuarios = [];
        this.enviarUsuario();
    }

    enviarUsuario() {
        if (this.usuarioSeleccionado != null && this.usuarioSeleccionado !== undefined) {
            this.selectUsuario.emit(this.usuarioSeleccionado);
        } else {
            Swal.fire({
                type: 'success',
                // tslint:disable-next-line:max-line-length
                text: 'A un no ha seleccionado un usuario.',
                position: 'top',
            });
        }
    }
}
