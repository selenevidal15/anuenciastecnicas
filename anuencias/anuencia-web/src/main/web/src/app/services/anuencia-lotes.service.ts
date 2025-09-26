import { Injectable } from '@angular/core';
import { HttpHeaders, HttpClient, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { AnuenciaLote } from '../model/anuencia-lote';
import { catchError } from 'rxjs/operators';
import {Config} from '../config/config';
import { UnidadMedida } from '../model/unidad_medida';
import { SubCategoria } from '../model/sub-categoria';
import { SubCategoriaDocumentoRequerido } from '../model/sub-categoria-documento-requerido';
import { SubCategoriaDocumentoDto} from '../model/sub-categoria-documento';
import { Categoria } from '../model/categoria';
import { Proyecto } from '../model/proyecto';
import { Partida } from '../model/partida';
import { Articulo } from '../model/articulo';
import { Anuencia } from '../model/anuencia';
import { MttoService } from './mtto.service';

@Injectable({
  providedIn: 'root'
})
export class AnuenciaLotesService {

  authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

  header: HttpHeaders = new HttpHeaders({
    'Authorization': this.authorization
  });

  constructor(private http: HttpClient, private mttoService: MttoService) { }

  getAnuenciaLote(id: number): Observable<AnuenciaLote> {
    return this.http.get<AnuenciaLote>(Config.API_ENDPOINT + '/api/anuenciaLote/' + id.toString(), {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  guardarAnuenciaLote(anuenciaLote: AnuenciaLote): Observable<AnuenciaLote> {
    return this.http.post<AnuenciaLote>(Config.API_ENDPOINT +  '/api/anuenciaLote/', anuenciaLote, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  actualizarAnuenciaLote(anuenciaLote: AnuenciaLote): Observable<AnuenciaLote> {
    this.mttoService.setMttoData(anuenciaLote);
    return this.http.put<AnuenciaLote>(Config.API_ENDPOINT + '/api/anuenciaLote/' + anuenciaLote.id, anuenciaLote, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  eliminarAnuenciaLote(anuenciaLote: AnuenciaLote): Observable<{}>  {
    return this.http.delete(Config.API_ENDPOINT + '/api/anuenciaLote/' + anuenciaLote.id, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getLotes(idAnuencia: number): Observable<AnuenciaLote[]> {
    return this.http.get<AnuenciaLote[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/lista/' + idAnuencia.toString(), {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getLotesDetalle(idAnuencia: number): Observable<AnuenciaLote[]> {
    return this.http.get<AnuenciaLote[]>(`${Config.API_ENDPOINT}/periodoAdministracion/listaDetalle/${idAnuencia.toString()}`, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getProyectos(idEntidad: number): Observable<Proyecto[]> {
    return this.http.get<Proyecto[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/proyectos/' + idEntidad.toString(), {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getPartidasByProyecto(proyectoSelected: Proyecto): Observable<Partida[]> {
    return this.http.get<Partida[]>(Config.API_ENDPOINT + '/api/anuenciaLote/partidasByProyecto/',
    {headers: this.header,
      params: new HttpParams().set('idProyecto', proyectoSelected.id.toString())
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getCategorias(): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/categorias/', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getSubCategorias(): Observable<SubCategoria[]> {
    return this.http.get<SubCategoria[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/subCategorias/', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

   getUnidadesMedida(): Observable<UnidadMedida[]> {
    return this.http.get<UnidadMedida[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/unidades_medida/', {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  subirArchivoLote(formartFile: FormData, idAnuencia:number, idDocRequerido: number): Observable<SubCategoriaDocumentoRequerido>{
    return this.http.post<any>(Config.API_ENDPOINT + '/api/subCategoriaDocumento/subirDocumentoSubCategoria/', formartFile,{headers: this.header}).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }


  actualizarHashSubCategoriaDocumento(documento: SubCategoriaDocumentoDto/*, usuario: string*/): Observable<SubCategoriaDocumentoDto> {
    return this.http.put<SubCategoriaDocumentoDto>(Config.API_ENDPOINT + '/api/subCategoriaDocumento/actualizarHashSubCategoriaDocumento/' + documento.id, documento, {
      headers: this.header//,
      //params: new HttpParams().append('codigoUsuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }


  elimnarRecursoDocumento(idRecursoDocumento: number, columna: string): Observable<{}>  {
    return this.http.delete(Config.API_ENDPOINT + '/api/subCategoriaDocumento/eliminarSubCategoriaDocumento/' + idRecursoDocumento, {
      headers: this.header, params: new HttpParams()
          .set('usuario', sessionStorage.getItem('user'))
          .set('columna', columna)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  descargarRecursoDocumento(id: number): Observable<any> {
    return this.http.get<any>(Config.API_ENDPOINT + '/api/subCategoriaDocumento/descargarSubCategoriaDoc/'+ id , {headers: this.header,
      params: new HttpParams().set('idDocumento', id.toString())
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  descargarRecursoDocumentoByQr(id: number): Observable<any> {
    return this.http.get<any>(Config.API_ENDPOINT + '/periodoAdministracion/descargarSubCategoriaDoc/'+ id , {headers: this.header,
      params: new HttpParams().set('idDocumento', id.toString())
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  getSubCategoriasByCategoria(categoriaSelected: Categoria, idPartida: number): Observable<SubCategoria[]> {
    return this.http.get<SubCategoria[]>(Config.API_ENDPOINT + '/api/anuenciaLote/subCategoriasByCategoria/',
    {headers: this.header,
      params: new HttpParams().append('idCategoria', categoriaSelected.id.toString())
                              .append('idPartida', idPartida.toString())
    }).pipe(
        catchError(e => {
          return throwError(e);
        })
    );
  }

  moveLote(anuencia: Anuencia, anuenciaLote: AnuenciaLote, direccion: string): Observable<AnuenciaLote> {
    return this.http.put<AnuenciaLote>(Config.API_ENDPOINT + '/api/anuenciaLote/move/' + anuencia.id + '/' + anuenciaLote.id, direccion, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  moveLoteHasta(anuencia: Anuencia, anuenciaLote: AnuenciaLote, hasta: number, direccion: string): Observable<AnuenciaLote> {
    return this.http.put<AnuenciaLote>(Config.API_ENDPOINT + '/api/anuenciaLote/moveTo/' + anuencia.id + '/' + anuenciaLote.id, direccion, {
      headers: this.header,
      params: new HttpParams().set('moverHasta', hasta.toString())
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getSubcategoriaDocumento(idSubcategoriaDocumento: number): Observable<SubCategoriaDocumentoDto> {

    return this.http.get<SubCategoriaDocumentoDto>(Config.API_ENDPOINT + '/api/anuenciaLote/getByIdSubCatDoc/' + idSubcategoriaDocumento , {headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  validarDocSubcategoria(idAnuencia: number): Observable<boolean> {
    return this.http.get<boolean>(Config.API_ENDPOINT + '/api/anuenciaLote/validarDocSubcategoria/' + idAnuencia, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  validarConCopia(idAnuencia: number, usuario: string): Observable<boolean> {
    return this.http.get<boolean>(Config.API_ENDPOINT + '/api/anuenciaLote/validarConCopia/', {
      headers: this.header,
      params: new HttpParams().set('usuario', usuario)
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getArticulosByPartida(idPartida: number): Observable<Articulo[]> {
    return this.http.get<Articulo[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/articulosByPartida/'+ idPartida, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getArticulosByPartidaAndEbsOracle(idPartida: number, ebsOracle: string): Observable<Articulo[]> {
    return this.http.get<Articulo[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/articulosByPartidaAndEntidad/'+ idPartida + '/' + ebsOracle, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getUnidadesMedidaBySubCategoria(idSubCategoria:number):Observable<UnidadMedida[]>{
    return this.http.get<UnidadMedida[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/unidadesBySubCategoria/'+ idSubCategoria, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }

  getCategoriasByPartida(idPartida: number): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(Config.API_ENDPOINT +  '/api/anuenciaLote/categoriasByPartida/'+ idPartida, {
      headers: this.header
    }).pipe(
      catchError(e => {
        return throwError(e);
      })
    );
  }
}
