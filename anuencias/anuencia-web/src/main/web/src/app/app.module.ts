import { BrowserModule } from '@angular/platform-browser';
import { NgModule, LOCALE_ID, CUSTOM_ELEMENTS_SCHEMA  } from '@angular/core';
import {FormsModule, ReactiveFormsModule} from '@angular/forms';
import {RouterModule, Routes} from '@angular/router';
import { HTTP_INTERCEPTORS, HttpClientModule } from '@angular/common/http';
import {DatePipe} from '@angular/common';
import { NgSelectModule } from '@ng-select/ng-select';

import { AppComponent } from './app.component';
import { AnuenciaComponent } from './anuencia/anuencia.component';
import { LoginComponent } from './login/login.component';
import 'reflect-metadata';
import { AnuenciaService } from './services/anuencia.service';
import { HeaderComponent } from './header/header.component';
import { FooterComponent } from './footer/footer.component';
import { MenuComponent } from './menu/menu.component';
import { AdminUserRolComponent } from './admin-user-rol/admin-user-rol.component';
import {BrowserAnimationsModule} from '@angular/platform-browser/animations';

import { OauthService } from './services/security/oauth.service';
import { OauthGuardService } from './services/security/oauth.guard.service';
import { OauthInterceptorService } from './services/security/oauth.interceptor.service';
import { HeaderInterceptor } from './services/security/header.interceptor.service';
import { registerLocaleData } from '@angular/common';
import localeEs from '@angular/common/locales/es-MX';
import { RECAPTCHA_SETTINGS, RecaptchaFormsModule, RecaptchaModule, RecaptchaSettings } from 'ng-recaptcha';
import {VerificarQRComponent} from './verificar/verificarQR.component';
import { environment } from '../environments/environment';

/**
 * Importaciones de modulos libreirias de angular material
 */
import {MaterialModulo} from './data-table-config/material-modulo';
import { AltaEdicionRolComponent } from './admin-user-rol/alta-edicion-rol/alta-edicion-rol.component';
import { AltaEdicionUsuarioComponent } from './admin-user-rol/alta-edicion-usuario/alta-edicion-usuario.component';
import { SeguimientoComponent } from './anuencia/seguimiento/seguimiento.component';
import { ObservacionesComponent } from './anuencia/observaciones/observaciones.component';
import { ConfirmDialogComponent } from './alert/confirm-dialog.component';
import { AnuenciaBandejaComponent } from './anuencia/anuencia-bandeja/anuencia-bandeja.component';
import {TooltipDirective} from './util/TooltipDirective';
import {ObservacionDetalleComponent} from './anuencia/observacion-detalle/observacion-detalle.component';
import { AnuenciaLotesComponent } from './anuencia/anuencia-lotes/anuencia-lotes.component';
import { UsuarioAnuenciaComponent } from './anuencia/usuario-anuencia/usuario-anuencia.component';
import { CKEditorModule } from '@ckeditor/ckeditor5-angular';
import { ValidacionComponent } from './anuencia/validacion/validacion.component';
import { PermisoService } from './services/permiso.service';
import { NotificacionComponent } from './menu/notificacion/notificacion.component';
import { ObservacionSoloLecturaComponent } from './anuencia/observacion-solo-lectura/observacion-solo-lectura.component';
import { SearchUserComponent } from './anuencia/search-user/search-user.component';
import { PlantillaOficioDictamenVbComponent } from './plantilla-oficio-dictamen-vb/plantilla-oficio-dictamen-vb.component';
import { AltaEdicionOficioComponent } from './plantilla-oficio-dictamen-vb/alta-edicion-oficio/alta-edicion-oficio.component';
import { AltaEdicionDictVbComponent } from './plantilla-dictamen-visto-bueno/alta-edicion-dict-vb/alta-edicion-dict-vb.component';
import { UploadFileComponent } from './anuencia/upload-file/upload-file.component';
import { UploadFileLoteComponent } from './anuencia/upload-file-lote/upload-file-lote.component';
import { SearchAnuenciaComponent } from './anuencia/search-anuencia/search-anuencia.component';
import { FirmaComponent } from './anuencia/firma-anuencia/modal-firma.component';
import { ColorPickerModule } from 'ngx-color-picker';

// Mascaras para la configuracion de separadores de numeros con separadores
import { CurrencyMaskModule } from 'ng2-currency-mask';
import { CurrencyMaskConfig, CURRENCY_MASK_CONFIG } from 'ng2-currency-mask/src/currency-mask.config';
import { AyudaComponent } from './ayuda/ayuda.component';
import { PlantillaDictamenVistoBuenoComponent } from './plantilla-dictamen-visto-bueno/plantilla-dictamen-visto-bueno.component';
import { CatalogoImagenesComponent } from './catalogo-imagenes/catalogo-imagenes.component';
import { AltaEdicionCatalogoImagenComponent } from './alta-edicion-catalogo-imagen/alta-edicion-catalogo-imagen.component';
import { PlantillaSolicitudComponent } from './plantilla-solicitud/plantilla-solicitud.component';
import { AltaEdicionPlantillaSolicitudComponent } from './plantilla-solicitud/alta-edicion-plantilla-solicitud/alta-edicion-plantilla-solicitud.component';
import { SearchProveedorComponent } from './search-proveedor/search-proveedor.component';
import { CatalogoEntidadComponent } from './catalogo-entidad/catalogo-entidad.component';
import { CatalogoAreaAdministrativaComponent } from './catalogo-area-administrativa/catalogo-area-administrativa.component';

import { AltaEdicionCatAreaAdministrativaComponent } from './catalogo-area-administrativa/alta-edicion-cat-area-administrativa/alta-edicion-cat-area-administrativa.component';
import { AltaEdicionCatEntidadesComponent } from './catalogo-entidad/alta-edicion-cat-entidades/alta-edicion-cat-entidades.component';
import { CargaCatArticulosComponent } from './catalogo-articulo/carga-cat-articulo/modal-carga-cat-articulos.component';
import { TipoDocumentoComponent } from './tipo-documento/tipo-documento.component';
import { DocumentoComponent } from './documento/documento.component';
import { AltaEdicionDocumentoComponent } from './documento/alta-edicion-documento/alta-edicion-documento.component';
import { SubtipoDocumentoComponent } from './subtipo-documento/subtipo-documento.component';
import { AltaEdicionSubtipoDocumentoComponent } from './subtipo-documento/alta-edicion-subtipo-documento/alta-edicion-subtipo-documento.component';
import { AltaEdicionTipoDocumentoComponent } from './tipo-documento/alta-edicion-tipo-documento/alta-edicion-tipo-documento.component';
import { PerfilUsuarioComponent } from './perfil-usuario/perfil-usuario.component';
import { CatalogoProyectosComponent } from './catalogo-proyectos/catalogo-proyectos.component';
import { AltaEdicionProyectoComponent } from './catalogo-proyectos/alta-edicion-proyecto/alta-edicion-proyecto.component';
import { CatalogoProveedorComponent } from './catalogo-proveedores/catalogo-proveedores.component';
import { AltaEdicionProveedorComponent } from './catalogo-proveedores/alta-edicion-proveedor/alta-edicion-proveedor.component';

import { CatalogoPartidasComponent } from './catalogo-partidas/catalogo-partidas.component';
import { AltaEdicionPartidaComponent } from './catalogo-partidas/alta-edicion-partida/alta-edicion-partida.component';
import { ProyectoPartidaComponent } from './catalogo-proyectos/proyecto-partida/proyecto-partida.component';
import { CatalogoCategoriaComponent } from './catalogo-categoria/catalogo-categoria.component';
import { AltaEdicionCategoriaComponent } from './catalogo-categoria/alta-edicion-categoria/alta-edicion-categoria.component';
import { AltaEdicionSubcategoriaComponent } from './catalogo-categoria/alta-edicion-subcategoria/alta-edicion-subcategoria.component';
import { PartidaCategoriaComponent } from './catalogo-categoria/partida-categoria/partida-categoria.component';
import { SubCategoriaUnidadComponent } from './catalogo-categoria/subcategoria-unidad-medida/subcategoria-unidad-medida.component';
import { CatalogoArticuloComponent} from './catalogo-articulo/catalogo-articulo.component';
import { CatalogoUnidadMedidaComponent } from './catalogo-unidad-medida/catalogo-unidad-medida.component';
import { AltaEdicionCatalogoUnidadMedidaComponent } from './catalogo-unidad-medida/alta-edicion-catalogo-unidad-medida/alta-edicion-catalogo-unidad-medida.component';
import { DocumentoRequeridoComponent } from './documento-requerido/documento-requerido.component';
import { AltaEdicionDocumentoRequeridoComponent } from './documento-requerido/alta-edicion-documento-requerido/alta-edicion-documento-requerido.component';
import { AltaEdicionSubcategoriaDocRequeridoComponent } from './documento-requerido/alta-edicion-subcategoria-doc-requerido/alta-edicion-subcategoria-doc-requerido.component';
import { TipoObservacionComponent } from './tipo-observacion/tipo-observacion.component';
import { AltaEdicionTipoObservacionComponent } from './tipo-observacion/alta-edicion-tipo-observacion/alta-edicion-tipo-observacion.component';
import { CatalogoColoresComponent } from './catalogo-colores/catalogo-colores.component';
import { AltaEdicionColoresComponent } from './alta-edicion-colores/alta-edicion-colores.component';
import { AnuenciaConsultaComponent } from './anuencia-consulta/anuencia-consulta.component';
import { VisualizarDocumentoComponent } from './anuencia-consulta/visualizar-documento/visualizar-documento.component';
import { CatalogoFirmanteComponent } from './catalogo-firmante/catalogo-firmante.component';
import { AltaEdicionFirmanteComponent } from './catalogo-firmante/alta-edicion-firmante/alta-edicion-firmante.component';
import { AltaEdicionProgramaComponent } from './catalogo-programas/alta-edicion-programa/alta-edicion-programa.component';
import { CatalogoProgramasComponent } from './catalogo-programas/catalogo-programas.component';
import { AltaEdicionCatArticulosComponent } from './catalogo-articulo/alta-edicion-cat-articulo/alta-edicion-cat-articulos.component';
import { PerfilDatosRequeridosComponent } from './perfil-usuario/datos-requeridos/datos-requeridos.component';
import { ResetearContraseniaComponent } from './recupera-contrasenia/resetear-contrasenia.component';
import { RecuperaContraseniaComponent } from './recupera-contrasenia/recupera-contrasenia.component';

import { ConfirmarVerificarComponent } from './perfil-usuario/confirmar-verificar/confirmar-verificar.component';
registerLocaleData(localeEs, 'es-MX');

const routes: Routes = [
    {path: '', redirectTo: 'login', pathMatch: 'full'},
    {path: 'login', component: LoginComponent},
    {path: 'verificarQR/:id', component: VerificarQRComponent},
    {path: 'menu', component: MenuComponent, canActivate: [OauthGuardService]},
    {path: 'anuencia', component: AnuenciaComponent, canActivate: [OauthGuardService]},
    {path: 'anuencia/:id', component: AnuenciaComponent, canActivate: [OauthGuardService]},
    {path: 'bandeja', component: AnuenciaBandejaComponent, canActivate: [OauthGuardService]},
    {path: 'usuario', component: AdminUserRolComponent, canActivate: [OauthGuardService]},
    {path: 'usuarioFirmante', component: CatalogoFirmanteComponent, canActivate: [OauthGuardService]},
    {path: 'plantillaOficio', component: PlantillaOficioDictamenVbComponent, canActivate: [OauthGuardService]},
    {path: 'plantillaDictamenVb', component: PlantillaDictamenVistoBuenoComponent, canActivate: [OauthGuardService]},
    {path: 'catalogoImagenes', component: CatalogoImagenesComponent, canActivate: [OauthGuardService]},
    {path: 'plantillaSolicitud', component: PlantillaSolicitudComponent, canActivate: [OauthGuardService]},
    {path: 'catalogoEntidad', component: CatalogoEntidadComponent, canActivate: [OauthGuardService]},
    {path: 'catalogoAreaAdministrativa', component: CatalogoAreaAdministrativaComponent, canActivate: [OauthGuardService]},
    {path: 'catalogoEntidades', component: CatalogoEntidadComponent, canActivate: [OauthGuardService]},
    {path: 'tipoDocumento', component: TipoDocumentoComponent, canActivate: [OauthGuardService]},
    {path: 'documento', component: DocumentoComponent, canActivate: [OauthGuardService]},
    {path: 'subtipoDocumento', component: SubtipoDocumentoComponent, canActivate: [OauthGuardService]},
    {path: 'proyecto', component: CatalogoProyectosComponent, canActivate: [OauthGuardService]},
    {path: 'proveedor', component: CatalogoProveedorComponent, canActivate: [OauthGuardService]},
    {path: 'partida', component: CatalogoPartidasComponent, canActivate: [OauthGuardService]},
    {path: 'categoria', component: CatalogoCategoriaComponent, canActivate: [OauthGuardService]},
    {path: 'unidadMedida', component: CatalogoUnidadMedidaComponent, canActivate: [OauthGuardService]},
    {path: 'articulo', component: CatalogoArticuloComponent, canActivate: [OauthGuardService]},
    {path: 'documentoRequerido', component: DocumentoRequeridoComponent, canActivate: [OauthGuardService]},
    {path: 'tipoObservacion', component: TipoObservacionComponent, canActivate: [OauthGuardService]},
    {path: 'catalogoColores', component: CatalogoColoresComponent, canActivate: [OauthGuardService]},
    {path: 'anuenciaConsulta', component: AnuenciaConsultaComponent, canActivate: [OauthGuardService]},
    {path: 'catalogoProgramas', component: CatalogoProgramasComponent, canActivate: [OauthGuardService]},
	{path: 'perfilDatosRequeridos', component: PerfilDatosRequeridosComponent, canActivate: [OauthGuardService]},
    {path: 'resetearContrasenia', component: ResetearContraseniaComponent},
    {path: 'recuperaContrasenia', component: RecuperaContraseniaComponent},
];

// Configuracion global para el comportamiento del tipo de mascara del input.
export const CustomCurrencyMaskConfig: CurrencyMaskConfig = {
    align: 'left',
    allowNegative: false,
    decimal: '.',
    precision: 2,
    prefix: '',
    suffix: '',
    thousands: ','
};

// @ts-ignore
@NgModule({
  declarations: [
    AppComponent,
    AnuenciaComponent,
    LoginComponent,
    HeaderComponent,
    FooterComponent,
    MenuComponent,
    AdminUserRolComponent,
    AltaEdicionRolComponent,
    AltaEdicionUsuarioComponent,
    SeguimientoComponent,
    ObservacionesComponent,
    AnuenciaBandejaComponent,
    ConfirmDialogComponent,
    TooltipDirective,
    ObservacionDetalleComponent,
    AnuenciaLotesComponent,
    UsuarioAnuenciaComponent,
    ValidacionComponent,
    NotificacionComponent,
    ObservacionSoloLecturaComponent,
    SearchUserComponent,
    PlantillaOficioDictamenVbComponent,
    AltaEdicionOficioComponent,
    AltaEdicionDictVbComponent,
    UploadFileComponent,
    UploadFileLoteComponent,
    SearchAnuenciaComponent,
    FirmaComponent,
    AyudaComponent,
    PlantillaDictamenVistoBuenoComponent,
    CatalogoImagenesComponent,
    AltaEdicionCatalogoImagenComponent,
    PlantillaSolicitudComponent,
    AltaEdicionPlantillaSolicitudComponent,
    SearchProveedorComponent,
    CatalogoEntidadComponent,
    CatalogoAreaAdministrativaComponent,
    AltaEdicionCatAreaAdministrativaComponent,
    AltaEdicionCatEntidadesComponent,
    CargaCatArticulosComponent,
    TipoDocumentoComponent,
    DocumentoComponent,
    AltaEdicionDocumentoComponent,
    SubtipoDocumentoComponent,
    AltaEdicionSubtipoDocumentoComponent,
    AltaEdicionTipoDocumentoComponent,
    PerfilUsuarioComponent,
    CatalogoProyectosComponent,
    AltaEdicionProyectoComponent,
    CatalogoProveedorComponent,
    AltaEdicionProveedorComponent,
    CatalogoPartidasComponent,
    AltaEdicionPartidaComponent,
    ProyectoPartidaComponent,
    CatalogoCategoriaComponent,
    AltaEdicionCategoriaComponent,
    AltaEdicionSubcategoriaComponent,
    PartidaCategoriaComponent,
    SubCategoriaUnidadComponent,
    CatalogoUnidadMedidaComponent,
    CatalogoArticuloComponent,
    AltaEdicionCatalogoUnidadMedidaComponent,
    DocumentoRequeridoComponent,
    AltaEdicionDocumentoRequeridoComponent,
    AltaEdicionSubcategoriaDocRequeridoComponent,
    TipoObservacionComponent,
    AltaEdicionTipoObservacionComponent,
    CatalogoColoresComponent,
    AltaEdicionColoresComponent,
    AnuenciaConsultaComponent,
    VisualizarDocumentoComponent,
    CatalogoFirmanteComponent,
    AltaEdicionFirmanteComponent,
    VerificarQRComponent,
    AltaEdicionProgramaComponent,
    CatalogoProgramasComponent,
	AltaEdicionCatArticulosComponent,
	PerfilDatosRequeridosComponent,
    ResetearContraseniaComponent,
    RecuperaContraseniaComponent,
    ConfirmarVerificarComponent
  ],
    imports: [
        BrowserModule,
        FormsModule,
        HttpClientModule,
        BrowserAnimationsModule,
        RouterModule.forRoot(routes,{ useHash: true}),
        MaterialModulo,
        CKEditorModule,
        ReactiveFormsModule,
        CurrencyMaskModule,
        NgSelectModule,
        ColorPickerModule,
		RecaptchaModule,
        RecaptchaFormsModule
    ],
  entryComponents: [AltaEdicionRolComponent],
  providers: [
    AnuenciaService, DatePipe, PermisoService
    , OauthGuardService, OauthService
    , { provide: HTTP_INTERCEPTORS, useClass: OauthInterceptorService, multi: true }
    , { provide: HTTP_INTERCEPTORS, useClass: HeaderInterceptor, multi: true }
    , { provide: LOCALE_ID, useValue: 'es-MX'}
    , { provide: CURRENCY_MASK_CONFIG, useValue: CustomCurrencyMaskConfig }
	, { provide: RECAPTCHA_SETTINGS, useValue: {
      siteKey: environment.recaptcha.siteKey,
    } as RecaptchaSettings }
  ],
  bootstrap: [AppComponent],
  schemas: [
  CUSTOM_ELEMENTS_SCHEMA
],
})
export class AppModule { }

//platformBrowserDynamic().bootstrapModule(AppModule);
