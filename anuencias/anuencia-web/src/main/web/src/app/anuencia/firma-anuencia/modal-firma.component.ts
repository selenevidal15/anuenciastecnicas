import {Component, ElementRef, EventEmitter, Input, OnInit, Output, ViewChild} from '@angular/core';
import {ModalFirmaService} from './modal-firma.service';
import {AnuenciaService} from 'src/app/services/anuencia.service';
import Swal from 'sweetalert2';
import {ConstModule} from '../../util/const-module';
import {Anuencia} from '../../model/anuencia';
import {AnuenciaLote} from '../../model/anuencia-lote';
import {AnuenciaLotesService} from '../../services/anuencia-lotes.service';
import {AnuenciaDocumentoService} from '../../services/anuencia-documento.service';
import {AnuenciaDocumentoRequeridoDto} from '../../model/anuencia-documento-requeridoDto';
import {AlertWorkingService} from '../../util/alert-working.service';
import {FirmaService} from '../../services/firma-hash.service';

@Component({
  selector: 'firmar-anuencia',
  templateUrl: './modal-firma.component.html',
  styleUrls: ['./modal-firma.component.css']
})

export class FirmaComponent implements OnInit {
  archivoSeleccionadoCer: File;
  archivoSeleccionadoKey: File;

  @ViewChild('fileInputCer') fileInputCer: ElementRef;
  @ViewChild('fileInputKey') fileInputKey: ElementRef;
  @Output() validaFirma = new EventEmitter();
  @Input() paramAnuenciaUpl: Anuencia;
  @Input() hashDoc: string;
  @Input() hashLote: string;

  nombreDocumento: string;
  contrasenia: string;
  descripcionDocumento: string = '';
  certificado: string;
  chkRecordar: boolean = false;
  listaLotes: AnuenciaLote[] = [];
  listaValidaRequeridos: AnuenciaDocumentoRequeridoDto[] = [];

  MODULOCONF = ConstModule;
  anuencia: Anuencia = new Anuencia();

  _registroCer = {
	cer: null,
	key: null,
	password: ''
  }

  selloAnuencia = {
  selloDigital: null,
  numeroCertificado: null
  }

  solicitarCertificado: boolean;

  constructor(public modalFirmaService: ModalFirmaService,
              public anuenciaLotesService: AnuenciaLotesService,
              public anuenciaDocumentoService: AnuenciaDocumentoService,
              public alertWorkingService: AlertWorkingService,
              public anuenciaService: AnuenciaService,
              public firmaService: FirmaService) {
  }

  ngOnInit() {

    let __lsCertificado = localStorage.getItem('certificate');
    let __lsCertificadoNombre = localStorage.getItem('certificate_name');

    if (__lsCertificado != null && __lsCertificadoNombre != null) {
        this.solicitarCertificado = false;
    } else {
        this.solicitarCertificado = true;
    }
  }

  selecccionarChkRecordar() {
    if (this.chkRecordar){
      this.chkRecordar = false;
    }
    else{
      this.chkRecordar = true;
    }
  }

  validarDatosFirma() {
    let __lsCertificado = localStorage.getItem('certificate');
    let __lsCertificadoNombre = localStorage.getItem('certificate_name');
    let __lsKey = localStorage.getItem('key');
    let __lsKeyName = localStorage.getItem('key_name');
    let __chkLocalStorage = !!__lsCertificado && !!__lsCertificadoNombre;
    let __criterioValidacion = __chkLocalStorage ? 'keyPasswordFirmarDocumentos' : 'cerKeyPasswwordFirmarDocumentos';

    if (__chkLocalStorage) {
      $.when(this.fnDataURLtoFile(__lsCertificado, __lsCertificadoNombre))
        .done(data => {
          this._registroCer.cer = data;
        });
      $.when(this.fnDataURLtoFile(__lsKey, __lsKeyName))
        .done(data => {
          this._registroCer.key = data;
        });
    } else {
        if (this.chkRecordar) {
          this.fnGetBase64(this._registroCer.cer)
            .then((dt: any) => {
              localStorage.setItem('certificate', dt);
              localStorage.setItem('certificate_name', this._registroCer.cer.name);
            });

          this.fnGetBase64(this._registroCer.key)
            .then((dt: any) => {
              localStorage.setItem('key', dt);
              localStorage.setItem('key_name', this._registroCer.key.name);
            });

          localStorage.setItem('password', this._registroCer.password);
        }
    }

    this._registroCer.password = this.contrasenia;
    let __msj = this.fnValidarDatos(__criterioValidacion);
	  if (__msj.length == 0) {
 		    this.fnValidarCertificado();
	  } else {
		   //alert({ title: 'Datos Requeridos', icon: 'fa fa-warning', type: 'red', content: __msj });
       Swal.fire({ type: 'warning', html: __msj, position: 'top' });
	  }
  }

  fnGetBase64(pFile) {
    return new Promise((resolve, reject) => {
      const READER = new FileReader();
  		READER.readAsDataURL(pFile);
  		READER.onload = () => resolve(READER.result);
  		READER.onerror = error => reject(error);
  	});
  }

  fnValidarDatos(pSeccion: any) {
    	let __msj = '';

    	if (pSeccion === 'cerKeyPasswwordFirmarDocumentos') {
    		if (this._registroCer.cer == null || this._registroCer.cer == undefined)
    			__msj += '<li> Certificado (.cer) </li>';
    		if (this._registroCer.key == null || this._registroCer.key == undefined)
    			__msj += '<li> Clave privada (.key) </li>';
    		if (this._registroCer.password == null || this._registroCer.password == undefined || this._registroCer.password == '')
    			__msj += '<li> Contraseña de clave privada </li>';
    	} else if (pSeccion === 'keyPasswordFirmarDocumentos') {
    		if (this._registroCer.key == null || this._registroCer.key == undefined)
    			__msj += '<li> Clave privada (.key) </li>';
    		if (this._registroCer.password == null || this._registroCer.password == undefined || this._registroCer.password == '')
    			__msj += '<li> Contraseña de clave privada </li>';
    	}

      __msj = __msj.length > 0 ? `<ul>${__msj}</ul>` : '';

    	return __msj;
  }

  fnDataURLtoFile(pDataurl: any, pFilename: any) {
  	let __arr = pDataurl.split(',');
  	let __mime = __arr[0].match(/:(.*?);/)[1];
    let __bstr = atob(__arr[1]);
    let __n = __bstr.length;
  	let __u8arr = new Uint8Array(__n);
  	while(__n--) { __u8arr[__n] = __bstr.charCodeAt(__n); }
  	return new File([__u8arr], pFilename, { type: __mime });
  }

  validarExtension(tipo: string): boolean {
    let chk: boolean = false;

    if (tipo === 'cer') chk = tipo.match(/cer\/*/) === null ? false : true;
    if (tipo === 'key') chk = tipo.match(/key\/*/) === null ? false : true;

    return chk;
  }


  seleccionarArchivo(event: any, tipo: string): void {
    if (event.target.files.length > 0) {
      let archivo: File = event.target.files[0];
      let expresion = tipo === 'cer' ? /cer\/*/ : /key\/*/;

      if (archivo.type.match(expresion) === null) {
        Swal.fire({ type: 'warning', text: `Solo se permite seleccionar ${tipo}.`, position: 'top' });
      } else {
        if (archivo.size > (5 * 1024)) {
          Swal.fire({ type: 'warning', text: 'El archivo excede el tamaño permitido (5 KB)', position: 'top' });
        } else {
          if (tipo === 'cer') this.archivoSeleccionadoCer = archivo;
          if (tipo === 'key') this.archivoSeleccionadoKey = archivo;
        }
      }
    } else {
      if (tipo === 'cer') this.archivoSeleccionadoCer = null;
      if (tipo === 'key') this.archivoSeleccionadoKey = null;
    }
  }


  seleccionarArchivoCer(event) {
    var mimeType = event.target.files[0].type;
    if (mimeType.match(/cer\/*/) == null) {
      Swal.fire({
        type: 'warning',
        text: 'Solo se permite seleccionar cer.',
        position: 'top',
      });
    }
    else{
      this.archivoSeleccionadoCer = event.target.files[0];
      this._registroCer.cer = event.target.files[0];
    }
  }

  seleccionarArchivoKey(event) {
    this.archivoSeleccionadoKey = event.target.files[0];
    if (this.archivoSeleccionadoKey.name.match(/key\/*/) == null){
      Swal.fire({
        type: 'warning',
        text: 'Solo se permite seleccionar key.',
        position: 'top',
      });
    }
    else{
      this.archivoSeleccionadoKey = event.target.files[0];
      this._registroCer.key = event.target.files[0];
    }
  }

  almacenarPassword(){
    this._registroCer.password = this.contrasenia;
  }

  limpiarFileCer() {
    this.fileInputCer.nativeElement.value = '';
    this.archivoSeleccionadoCer = null;
  }

  limpiarFileKey() {
    this.fileInputKey.nativeElement.value = '';
    this.archivoSeleccionadoKey = null;
  }

  fnValidarCertificado() {
    const formData = new FormData();
    formData.append('cer', this._registroCer.cer);
    formData.append('key', this._registroCer.key);
    formData.append('password', this.contrasenia);
    formData.append('hash', '123');
    let tipoFirmante : string;

    if (this.paramAnuenciaUpl.estatusAnuenciaDto.codigo == this.MODULOCONF.ESTATUS_ANUENCIA_FIRMA_DICTAMEN){
      tipoFirmante = 'FIRMADICTAMEN';
    }else{
      tipoFirmante = 'FIRMAOFICIO';
    }

    this.firmaService.obtenerToken().subscribe((dataToken) => {
      //this.firmaService.validarCertificadoAll(formData, dataToken.access_token).subscribe(
      this.firmaService.firmaHashMasivaV2(formData, dataToken.access_token).subscribe(
          (data) => {
              //if ( data.message.toUpperCase() == 'CERTIFICADO VALIDO') {
              if (data.codigo == "OK"){
                this.fnValidarFirmante(data,tipoFirmante);
              }
              else{
                Swal.fire({
                  type: 'warning',
                  text: 'Certificado no válido:'+data.mensaje,
                  position: 'top',
                });
              }
          }, error => {
            Swal.fire({
              type: 'warning',
              text: 'Error: '+error.error.mensaje,
              position: 'top',
            });
          }
        );
    }, error => {
      this.alertWorkingService.cerrarAlertWorking();
      Swal.fire({ type: 'warning', text: error.error.message, position: 'top' });
    });
}

fnValidarFirmante(pCertificado: any, tipoFirmante: any){
  	let _numCertificado = encodeURI(pCertificado.certificado.numSerial);
    let _usuario = sessionStorage.getItem('user');
    const formData = new FormData();
    let hashFirma = "";
    if (this.paramAnuenciaUpl.estatusAnuenciaDto.codigo == this.MODULOCONF.ESTATUS_ANUENCIA_FIRMA_DICTAMEN)
      hashFirma = this.paramAnuenciaUpl.hashCadenaOriginal+"|";
    else
      hashFirma = this.paramAnuenciaUpl.hashCadenaOriginalOficio+"|";
    //ya no se firman hash de documentos individuales
    /*if (this.hashDoc)
        hashFirma = hashFirma+this.hashDoc;
    if (this.hashLote)
        hashFirma = hashFirma+this.hashLote;*/

    formData.append('cer', this._registroCer.cer);
    formData.append('key', this._registroCer.key);
    formData.append('password', this.contrasenia);
    formData.append('hash', hashFirma);

    this.alertWorkingService.alertWorking('Procesando...');
    this.anuenciaService.getUsuarioFirmante(_usuario,_numCertificado, tipoFirmante).subscribe((response) => {
           if (response) {
              this.firmaService.obtenerToken().subscribe((dataToken) => {
                this.firmaService.firmaHashMasivaV2(formData, dataToken.access_token).subscribe((data) => {
                  if (data){
                      const { codigo } =  data;
                      if( codigo === 'OK' || codigo === 'FVN' || codigo ==='FVR') {
                        this.selloAnuencia.numeroCertificado = _numCertificado;
                        //this.selloAnuencia.selloDigital = selloFirma;
                        let tipoFirma = '';
                        if (this.paramAnuenciaUpl.estatusAnuenciaDto.codigo == this.MODULOCONF.ESTATUS_ANUENCIA_FIRMA_DICTAMEN){
                           tipoFirma ="DICTAMEN";
                        }else{
                          tipoFirma = "OFICIO";
                        }
                        //actulizar el sello y numero certificado en documentos
                         this.anuenciaService.actualizaFirmaHashMasivo(this.paramAnuenciaUpl, data,tipoFirma).subscribe((response) => {
                           if (response) {
                             this.alertWorkingService.cerrarAlertWorking();
                             this.validaFirma.emit(this.selloAnuencia);
                             this.modalFirmaService.cerrarModal();
                             //this.anuenciaValidacion = response;
                           }
                         }, error => {
                           this.alertWorkingService.cerrarAlertWorking();
                           Swal.fire({
                             position: 'top',
                             type: 'error',
                             text: 'Ocurrió un error al firmar los documentos de la anuencia',
                             footer: error.message,
                             showConfirmButton: true,
                             allowOutsideClick: false,
                             width: 500
                           });
                         });
                        /****/
                        /***/
                      } else {
                        this.alertWorkingService.cerrarAlertWorking();
                        Swal.fire({
                          position: 'top',
                          type: 'error',
                          text: 'Ocurrió un error al firmar los documentos de la anuencia',
                          footer: data.mensaje,
                          showConfirmButton: true,
                          allowOutsideClick: false,
                          width: 500
                        });
                      }
                  }
                }, error => {
                  this.alertWorkingService.cerrarAlertWorking();
                  Swal.fire({
                    position: 'top',
                    type: 'error',
                    text: 'Ocurrió un error al firmar los documentos de la anuencia',
                    footer: error.message,
                    showConfirmButton: true,
                    allowOutsideClick: false,
                    width: 500
                  });
                });
              }, error => {
                this.alertWorkingService.cerrarAlertWorking();
                Swal.fire({ type: 'warning', text: error.error.message, position: 'top' });
              });

           }
        }, error => {
          this.alertWorkingService.cerrarAlertWorking();
          Swal.fire({ type: 'warning', text: error.error.message, position: 'top' });
        }
    );
}

  cerrarModal() {
    this.modalFirmaService.cerrarModal();
  }

}
