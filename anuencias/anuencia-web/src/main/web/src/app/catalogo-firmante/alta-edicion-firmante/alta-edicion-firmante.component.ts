import { Component, Input, Output, OnInit, EventEmitter, ElementRef, ViewChild } from '@angular/core';
import { FormControl } from '@angular/forms';

import Swal from 'sweetalert2';

import { UsuarioFirmante } from '../../model/usuario-firmante';
import { TituloFirmante } from "../../model/titulo-firmante";
import { TipoFirmante } from "../../model/tipo-firmante";
import { Usuario } from "../../model/usuario";

import { UsuarioFirmanteService } from '../../services/usuario-firmante.service';
import { TipoFirmanteService } from '../../services/tipo-firmante.service';
import { AnuenciaService } from '../../services/anuencia.service';
import { UsuarioService } from '../../services/usuario.service';
import { ModalUsuarioFirmanteService } from "../modal-usuario-firmante.service";
import { FirmaService } from '../../services/firma-hash.service';
import { GestorCertService } from '../../services/gestor-cert.service';

// declare var widgetFirmaTabasco: (object: any) => void;
// declare var onUpdateAccessToken: (accesstoken: string) => void;
// declare var onDestroyWidget: () => void;

@Component({
  selector: 'app-alta-edicion-firmante',
  templateUrl: './alta-edicion-firmante.component.html',
  styleUrls: ['./alta-edicion-firmante.component.css']
})
export class AltaEdicionFirmanteComponent implements OnInit {

  @Input() usuarioFirmanteReceive: UsuarioFirmante = new UsuarioFirmante();
  @Input() operacion: string = 'nuevo';
  @Output() onUsuarioFirmanteSaved: EventEmitter<UsuarioFirmante> = new EventEmitter();

  @ViewChild('archivoCer') archivoCer: ElementRef;
  @ViewChild('archivoKey') archivoKey: ElementRef;

  archivoCerSeleccionado: File;
  archivoKeySeleccionado: File;

  usuarioFirmante: UsuarioFirmante = new UsuarioFirmante();

  claveTitulo: string;
  idTipoFirmante: number;
  descripcionDocumento: string = 'Seleccione un archivo';
  submitted: boolean;
  curpUsuario: string;

  listaTituloFirmante = [{clave: 'C.'}, {clave: 'CP.'}, {clave: 'Dr.'}, {clave: 'Lic.'}, {clave: 'Ing.'}, {clave: 'Mtr.'}, {clave: 'Profr.'}, {clave: 'Téc.'}];
  listaTiposFirmantes: TipoFirmante[] = [];

  searchUsuario: FormControl = new FormControl();
  usuarios: Usuario[] = [];

  //fnWidget = require('../../../lib/firma-tabasco.js');

  constructor(
    public usuarioFirmanteService: UsuarioFirmanteService,
    public tipoFirmanteService: TipoFirmanteService,
    public anuenciaService: AnuenciaService,
    public usuarioService: UsuarioService,
    public modalUsuarioFirmanteService: ModalUsuarioFirmanteService,
    public firmaService: FirmaService,
    public gestorCertService: GestorCertService) { }

  ngOnInit() {
    this.searchUsuario.valueChanges
		.subscribe(termino => {
			this.usuarios = [];
			if (termino !== undefined && termino.length > 4) {
				this.usuarioService.searchByNombreCompleto(termino)
					.subscribe((data) => {
						this.usuarios = data;
            //console.log(data);
					}, error => {
						Swal.fire({ type: 'error', title: 'Error', position: 'top', text: error.err.message });
					});
			} else {
        this.usuarioFirmante.usuario = '';
      }
		});

    this.getUsuarioFirmante();
    this.getTiposFirmantes();
  }

  elegirUsuario(event: any, usuario: Usuario): void {
    if (usuario !== null && usuario.id) {
      this.usuarioFirmante.usuario = usuario.usuario;
      this.searchUsuario.setValue(usuario.nombreCompleto);
      this.curpUsuario = usuario.curp;
    } else {
      this.usuarioFirmante.usuario = '';
      this.curpUsuario = '';
    }
  }

  obtenerExtension(nombre: string): string {
    let ext = nombre.trim().length > 0 ? nombre.slice((nombre.lastIndexOf(".") - 1 >>> 0) + 2) : '';
    return ext;
  }

  formatearFecha(fecha: string): string {
    let auxFecha = fecha.split(' ')[0];
    let arrayFecha = auxFecha.includes('/') ? auxFecha.split('/') : auxFecha.split('-');
    return arrayFecha[2] + '-' + arrayFecha[1] + '-' + arrayFecha[0];
  }

  validarFormulario(): string {
    let mensaje: string = '';

    if (this.usuarioFirmante.usuario == '' || this.usuarioFirmante.usuario == undefined || this.usuarioFirmante.usuario == null) {
      mensaje = '<li>Usuario</li>';
    }

    if (this.usuarioFirmante.nombre == '' || this.usuarioFirmante.nombre == undefined || this.usuarioFirmante.nombre == null) {
      mensaje += '<li>Nombre Completo</li>';
    }

    if (this.usuarioFirmante.tituloUsuario == '' || this.usuarioFirmante.tituloUsuario == undefined || this.usuarioFirmante.tituloUsuario == null) {
      mensaje += '<li>Título</li>';
    }

    if (this.usuarioFirmante.catalogoTipoFirma == 0 || this.usuarioFirmante.catalogoTipoFirma == undefined || this.usuarioFirmante.catalogoTipoFirma == null) {
      mensaje += '<li>Firma Asignada</li>'
    }

    if (this.usuarioFirmante.cargoUsuarioFirmante == '' || this.usuarioFirmante.cargoUsuarioFirmante == undefined || this.usuarioFirmante.cargoUsuarioFirmante == null) {
      mensaje += '<li>Cargo</li>';
    }

    if (this.archivoCerSeleccionado == null || this.archivoCerSeleccionado == undefined) {
      mensaje += '<li>Certificado (.cer)</li>';
    }

    if (this.archivoKeySeleccionado == null || this.archivoKeySeleccionado == undefined) {
      mensaje += '<li>Clave privada (.key)</li>';
    }

    if (this.usuarioFirmante.contraseniaSat == '' || this.usuarioFirmante.contraseniaSat == undefined || this.usuarioFirmante.contraseniaSat == null) {
      mensaje += '<li>Contraseña</li>';
    }

    if (mensaje !== '') {
      mensaje = `<ul>${mensaje}</ul>`;
    }

    return mensaje;
  }

  getUsuarioFirmante(): void {
    if (this.usuarioFirmanteReceive !== null && this.usuarioFirmanteReceive.id !== undefined && this.usuarioFirmanteReceive.id !== null) {
      this.usuarioFirmanteService.obtenerFirmante(this.usuarioFirmanteReceive.id)
        .subscribe((data) => {
          console.log(data);
          this.usuarioFirmante = data;
          // if (this.operacion === 'edicion') {
          //   console.log(this.usuarios);
          //   this.usuarioFirmante.usuario = this.usuarios[0].usuario;
          //   this.curpUsuario = this.usuarios[0].curp;
          // }

          // this.firmaService.obtenerToken().subscribe((dataToken) => {
          //   //this.addWidget("../../src/assets/firma-tabasco.js");
          //   widgetFirmaTabasco({
          //     accesstoken: dataToken.access_token,
          //     appendTo: document.getElementById('widget-test'),
          //     hash: 'ABCDEFGH001|ABCDEFGH002|ABCDEFGH003',
          //     onSuccess: (data:any) => {
          //       console.log(data);
          //     },
          //     onError: (error:any) => {
          //       console.log(error);
          //     }
          //   });
          // });


        }, error => {
          Swal.fire({ type: 'error', title: 'Error', text: error.error.message, position: 'top' });
        });
    }
  }

  getTiposFirmantes(): void {
    this.tipoFirmanteService.obtenerTiposFirmantes()
      .subscribe((data) => {
        this.listaTiposFirmantes = data;
      }, error => {
        Swal.fire({ type: 'error', title: 'Error', text: error.error.message, position: 'top' });
      });
  }

  limpiarArchivo(event: any): void {
    const tipo = event.target.dataset.tipo;

    if (tipo == 'cer') {
      this.archivoCer.nativeElement.value = "";
      this.archivoCerSeleccionado = null;
    } else {// key
      this.archivoKey.nativeElement.value = "";
      this.archivoKeySeleccionado = null;
    }
  }

  seleccionarArchivo(event: any): void {
    const tipo = event.target.dataset.tipo;
    const extension = this.obtenerExtension(event.target.files[0].name);

    if (tipo !== extension) {
      Swal.fire({ type: 'warning', text: `Solo se permite seleccionar un archivo de tipo ${tipo}`, position: 'top' });
    } else {
      if (tipo == 'cer') {
        this.archivoCerSeleccionado = event.target.files[0];
      } else {
        this.archivoKeySeleccionado = event.target.files[0];
      }
    }
  }

  recuperarContenido(file: File): any {
    let cerName: string;
    let cerPem: any;
    let certificado: any;
    let reader = new FileReader();

    console.log(file);
    if(!!file) {
      console.log('aquí...');
      reader.readAsArrayBuffer(file);
      reader.onload = () => {
        console.log('load...');
        let ext = file.name.split('.');
        if(ext[ext.length - 1]==="cer") {
          cerName = file.name;
          cerPem = reader.result;

          let x = { 'code': '500'
            , 'status': 'error'
            , 'message': 'No fue posible leer el archivo.'
            , 'data': cerPem }//this.leerArchivo(reader.result)
          console.log(x);
          return x;
        } else {
          return { 'code': '500'
            , 'status': 'error'
            , 'message': 'No fue posible leer el archivo.' }
        }
      };
    } else {
      return { 'code': '500'
        , 'status': 'error'
        , 'message': 'El archivo no puede ser un objeto null.' }
    }
  }

  validarCertificadoV2() {
    // let mensaje: string = this.validarFormulario();
    // if (mensaje == '') {
      const formData = new FormData();
      formData.append('cer', this.archivoCerSeleccionado);
      formData.append('key', this.archivoKeySeleccionado);
      formData.append('password', this.usuarioFirmante.contraseniaSat);
      formData.append('hash','123');
      this.firmaService.obtenerToken().subscribe((dataToken) => {
      this.firmaService.firmaHashMasivaV2(formData, dataToken.access_token).subscribe((data) => {
          console.log(data);
          //if (data.vigencia == 1) {
            if (data.codigo.toUpperCase() == 'OK') {
              if (this.usuarioFirmante.id) this.actualizar(data.certificado);
              else this.guardar(data.certificado);
            } else Swal.fire({ type: 'warning', text: data.mensaje, position: 'top' });
          /*} else {
            Swal.fire({ type: 'warning', text: 'El Certificado no es vigente.', position: 'top' });
          }*/
        }, error => {
          Swal.fire({ type: 'warning', text: error.error.mensaje, position: 'top' });
        });
      }, error => {
        Swal.fire({ type: 'warning', text: error.error.message, position: 'top' });
      });
    // }
    // else {
    //   Swal.fire({ type: 'warning', position: 'top', html: `Los siguientes campos son requeridos: <br><div style="display: block;text-align: justify;">${mensaje}</div>` });
    // }
  }

  validaCurpCert() {
    let mensaje: string = this.validarFormulario();
    if (mensaje == '') {
      // console.log('pre: ' + this.curpUsuario);
      // console.log(this.usuarios);
      if (this.operacion === 'edicion' && ((this.curpUsuario === '' || this.curpUsuario === undefined) && this.usuarios.length > 0)) {
        // this.usuarioFirmante.usuario = this.usuarios[0].usuario;
        this.curpUsuario = this.usuarios[0].curp;
        // console.log('post: ' + this.curpUsuario);
      }


      const formData = new FormData();
      formData.append('cer', this.archivoCerSeleccionado);
      this.firmaService.obtenerToken().subscribe((dataToken) => {
        this.firmaService.validarCertificadoAll(formData, dataToken.access_token).subscribe((response) => {
          // console.log(response);
          if (response.code === 'OK') {
            if (response.data.numSerial == this.curpUsuario) {
              this.validarCertificadoV2();
            } else {
              Swal.fire({ type: 'warning', position: 'top', html: `La curp del usuario seleccionado no corresponde con el certificado proporcionado.` });
            }
          } else {
            Swal.fire({ type: 'warning', position: 'top', html: `Fallo la validación de la curp del certificado.` });
          }
        });
      });
    } else {
      Swal.fire({ type: 'warning', position: 'top', html: `Los siguientes campos son requeridos: <br><div style="display: block;text-align: justify;">${mensaje}</div>` });
    }
  }

  validarCertificado() {
    let mensaje: string = this.validarFormulario();

    if (mensaje == '') {
      const formData = new FormData();
      formData.append('cer', this.archivoCerSeleccionado);
      formData.append('key', this.archivoKeySeleccionado);
      formData.append('password', this.usuarioFirmante.contraseniaSat);
      this.firmaService.obtenerToken().subscribe((dataToken) => {
      this.firmaService.validarCertificadoAll(formData, dataToken.access_token).subscribe((data) => {
          //console.log(data);
          //if (data.vigencia == 1) {
            if (data.message.toUpperCase() == 'CERTIFICADO VALIDO') {
              if (this.usuarioFirmante.id) {
                this.actualizar(data.data);
              } else {
                this.guardar(data.data);
              }
            } else {
              Swal.fire({ type: 'warning', text: 'El Certificado no es válido.', position: 'top' });
            }
          /*} else {
            Swal.fire({ type: 'warning', text: 'El Certificado no es vigente.', position: 'top' });
          }*/
        }, error => {
          Swal.fire({ type: 'warning', text: error.error.message, position: 'top' });
        });
      }, error => {
        Swal.fire({ type: 'warning', text: error.error.message, position: 'top' });
      });
    } else {
      Swal.fire({ type: 'warning', position: 'top', html: `Los siguientes campos son requeridos: <br><div style="display: block;text-align: justify;">${mensaje}</div>` });
    }
  }

  guardar(data: any): void {
    this.usuarioFirmante.cerOriginal = this.archivoCerSeleccionado.name;
    this.usuarioFirmante.keyOriginal = this.archivoKeySeleccionado.name;
    this.usuarioFirmante.numCertificado = data.numSerial;
    //this.usuarioFirmante.numCertificado = data.numCertificado;
    this.usuarioFirmante.vigenciaCertificado = this.formatearFecha(data.vigencia);
    //this.usuarioFirmante.vigenciaCertificado = this.formatearFecha(data.fechaVigencia);
    this.usuarioFirmante.fechaValidacion = this.formatearFecha(data.vigencia);
    //this.usuarioFirmante.fechaValidacion = this.formatearFecha(data.fechaVigencia);
    this.usuarioFirmante.contraseniaSat = null;

    this.usuarioFirmanteService.guardarFirmante(this.usuarioFirmante)
      .subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            text: 'El usuario firmante se guardo correctamente.',
            position: 'top'
          });

          this.onUsuarioFirmanteSaved.emit(data);
          this.modalUsuarioFirmanteService.cerrarModal();
        }
      }, error => {
        Swal.fire({ type: 'error', title: 'Error', text: error.error.message, position: 'top' });
      });
  }

  actualizar(data: any): void {
    this.usuarioFirmante.cerOriginal = this.archivoCerSeleccionado.name;
    this.usuarioFirmante.keyOriginal = this.archivoKeySeleccionado.name;
    this.usuarioFirmante.numCertificado = data.numSerial;
    //this.usuarioFirmante.numCertificado = data.numCertificado;
    this.usuarioFirmante.vigenciaCertificado = this.formatearFecha(data.vigencia);
    //this.usuarioFirmante.vigenciaCertificado = this.formatearFecha(data.fechaVigencia);
    this.usuarioFirmante.fechaValidacion = this.formatearFecha(data.vigencia);
    //this.usuarioFirmante.fechaValidacion = this.formatearFecha(data.fechaVigencia);
    this.usuarioFirmante.contraseniaSat = null;

    this.usuarioFirmanteService.actualizarFirmante(this.usuarioFirmante)
      .subscribe((data) => {
        if (data) {
          Swal.fire({
            type: 'success',
            text: 'El usuario firmante se actualizo correctamente.',
            position: 'top'
          });

          this.onUsuarioFirmanteSaved.emit(data);
          this.modalUsuarioFirmanteService.cerrarModal();
        }
      }, error => {
        Swal.fire({ type: 'error', title: 'Error', text: error.error.message, position: 'top' });
      });
  }

  cerrarModal(): void {
    this.modalUsuarioFirmanteService.cerrarModal();
  }

  onSubmit() {
    //this.validarCertificadoV2();
    this.validaCurpCert();
  }

}
