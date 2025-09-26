import {Injectable} from '@angular/core';
import {ConstModule} from './const-module';
import {AnuenciaObservacion} from '../model/anuencia-observacion';
import {Anuencia} from '../model/anuencia';
import {PermisoService} from '../services/permiso.service';

@Injectable({
    providedIn: 'root'
})
export class ValidaGenericUtilService {
    Const = ConstModule;
    disableOpcion = true;
    disableOpcion2 = false;
    objObservacionSolventar: AnuenciaObservacion = new AnuenciaObservacion();

    constructor(private permisoService: PermisoService) {
    }

    /**
     * Validacion para activar campo de captura de solventacion de observacion.
     * @param listaValidar
     * @param modulo
     * @param idEntidadGenerica
     * @param columna
     * @param obj
     */
    // @ts-ignore
    activeCampoObservacion(listaValidar: AnuenciaObservacion[], modulo: string, idEntidadGenerica: any, columna, obj: Anuencia): boolean {
        let valor = true;

        if (obj === undefined  || obj === null) {
            valor = false;
            return valor;
        }

        if(obj.id === undefined || obj.id === null) {
            valor = false;
            return valor;
        }

        if (obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO) {
            valor = false;
            return valor;
        }

        if (obj.id && obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION) {

            if (listaValidar !== undefined && listaValidar !== null && listaValidar.length > 0) {

                listaValidar.some(data => {

                    if (modulo === this.Const.ANUENCIA) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA && data.idAnuencia === idEntidadGenerica && data.nombreColumna === columna) {
                                valor = true;
                                return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_DOC) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                                valor = true;
                                return valor;
                        } else if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica && columna == null) {
                            valor = false;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_LOT) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA_LOT && data.idAnuenciaLote === idEntidadGenerica && data.nombreColumna === columna) {
                                valor = true;
                                return valor;
                            // tslint:disable-next-line:max-line-length
                        } else if (data.modulo === this.Const.ANUENCIA_LOT && data.idAnuenciaLote === idEntidadGenerica && columna == null) {
                            valor = false;
                            return valor;
                        }  else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_SUB_CAT_DOC) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.idSubCatDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                                valor = true;
                                return valor;
                        } else if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.idSubCatDocumento === idEntidadGenerica && columna == null) {
                            valor = false;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    }
                });
            } else {
                valor = true;
                return valor;
            }
        } else {
            valor = true;
            return valor;
        }

        return valor;
    }

    validarEditarColumnaObservacion(anuencia: Anuencia): boolean {

        if (anuencia !== undefined && anuencia !== null && anuencia.id) {
            // tslint:disable-next-line:max-line-length
            if ((anuencia.estatusAnuenciaDto !== undefined && anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION)
            ) {
                this.disableOpcion2 = true;
            }
        }

        return this.disableOpcion2;
    }

    validarIgualdad(dataInicial: any, datoFinal: any, datoFinalObser: any): boolean {
        if (dataInicial != null && datoFinal != null && dataInicial !== datoFinal.toString() && datoFinalObser !== datoFinal.toString()) {
            return true;
        } else {
            return false;
        }
    }

    // @ts-ignore
    getGenericObservacion(observacionList: AnuenciaObservacion[], modulo: string, columna, idEntidadGenerica: number, datoFinal: any, anuencia: Anuencia): AnuenciaObservacion {
        this.objObservacionSolventar = null;

        if (this.validarEditarColumnaObservacion(anuencia)) {
            if (observacionList !== undefined &&
                observacionList.length > 0) {

                // @ts-ignore
                observacionList.some(data => {

                    if (modulo === this.Const.ANUENCIA) {
                        if (data.modulo === this.Const.ANUENCIA && data.idAnuencia === idEntidadGenerica && data.nombreColumna === columna) {
                            // @ts-ignore
                            if (this.validarIgualdad(data.datoInicial, datoFinal, data.datoFinal)) {
                                this.objObservacionSolventar = data;
                                this.objObservacionSolventar.datoFinal = datoFinal;

                                return this.objObservacionSolventar;
                            }
                        }

                    } else if (modulo === this.Const.ANUENCIA_LOT) {

                        if (data.modulo === this.Const.ANUENCIA_LOT && data.idAnuenciaLote === idEntidadGenerica && data.nombreColumna === columna) {
                            if (this.validarIgualdad(data.datoInicial, datoFinal, data.datoFinal)) {
                                this.objObservacionSolventar = data;
                                this.objObservacionSolventar.datoFinal = datoFinal;

                                return this.objObservacionSolventar;
                            }
                        }
                    } else if (modulo === this.Const.ANUENCIA_DOC) {

                        if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                            // @ts-ignore
                            if (this.validarIgualdad(data.datoInicial, datoFinal, data.datoFinal)) {
                                this.objObservacionSolventar = data;
                                this.objObservacionSolventar.datoFinal = datoFinal;

                                return this.objObservacionSolventar;
                            } else {
                                if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica && data.nombreColumna === this.Const.ANU_DOC_DOC) {
                                    this.objObservacionSolventar = data;
                                    this.objObservacionSolventar.datoFinal = datoFinal;

                                    return this.objObservacionSolventar;
                                }
                            }
                        }
                    } else if (modulo === this.Const.ANUENCIA_SUB_CAT_DOC) {

                        if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.idSubCatDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                            // @ts-ignore
                            if (this.validarIgualdad(data.datoInicial, datoFinal, data.datoFinal)) {
                                this.objObservacionSolventar = data;
                                this.objObservacionSolventar.datoFinal = datoFinal;

                                return this.objObservacionSolventar;
                            }
                        }
                    }
                });
            }
        }
        // tslint:disable-next-line:no-unused-expression
        return this.objObservacionSolventar;
    }

    noObservable(anuencia: Anuencia): boolean {
        let valorSinObservacion = false;

        if (anuencia !== undefined && anuencia !== null && anuencia.id) {
            if ((anuencia.estatusAnuenciaDto !== undefined && anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO) || (this.permisoService.getPermission('CAPTURA', 'EDITAR_DATOS_GENERALES'))
             || (this.permisoService.getPermission('CAPTURA', 'MODIFICAR_PREVALIDADA'))) {
                valorSinObservacion = false;
            } else {
                valorSinObservacion = true;
            }
        } else {
            valorSinObservacion = false;
        }

        return valorSinObservacion;
    }

    botonObservable(anuencia: Anuencia): boolean {
        let valorSinObservacion = false;

        if (anuencia !== undefined && anuencia !== null && anuencia.id) {
            if ((anuencia.estatusAnuenciaDto !== undefined && anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_RECIBIDA ||
                anuencia.estatusAnuenciaDto !== undefined && anuencia.estatusAnuenciaDto.codigo === this.Const.OBSERVACIONES_SOLVENTADAS ||
                anuencia.estatusAnuenciaDto !== undefined && anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_ENVALIDACION
            )
            ) {
                valorSinObservacion = true;
            } else {
                valorSinObservacion = false;
            }
        } else {
            valorSinObservacion = false;
        }

        return valorSinObservacion;
    }

    botonNoObservable(anuencia: Anuencia): boolean {

        let valorSinObservacion = true;

        if (anuencia !== undefined && anuencia !== null && anuencia.id) {
            if ((anuencia.estatusAnuenciaDto !== undefined && anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO)
            ) {
                valorSinObservacion = true;
            } else {
                valorSinObservacion = false;
            }
        } else {
            valorSinObservacion = false;
        }

        return valorSinObservacion;
    }


    campoObservable(anuencia: Anuencia): boolean {

        let valorObservacion = true;

        if (anuencia !== undefined && anuencia !== null && anuencia.id) {
            if ((this.permisoService.getPermission('CAPTURA', 'SOLVENTAR_OBSERVACION') && anuencia.estatusAnuenciaDto !== undefined && (anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO ||
                anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION))
            ) {
                valorObservacion = false;
            } else {
                valorObservacion = true;
            }
        } else {
            valorObservacion = false;
        }

        return valorObservacion;
    }

    mostrarCheckSolventado(observacionList: AnuenciaObservacion[], modulo: string, columna, idEntidadGenerica: number, anuencia: Anuencia): boolean {
        let solventado = false;

        if (anuencia !== undefined && anuencia.id !== undefined && anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION) {
            if (observacionList !== undefined && observacionList.length > 0) {

                // @ts-ignore
                observacionList.some(data => {

                    if (modulo === this.Const.ANUENCIA) {
                        if (data.modulo === this.Const.ANUENCIA && data.idAnuencia === idEntidadGenerica && data.nombreColumna === columna) {
                            // @ts-ignore
                            if (data.datoFinal !== null && data.datoFinal !== undefined && data.datoFinal !== '') {
                                solventado = true;
                                return solventado;
                            }
                        }

                    } else if (modulo === this.Const.ANUENCIA_LOT) {

                        if (data.modulo === this.Const.ANUENCIA_LOT && data.idAnuenciaLote === idEntidadGenerica && data.nombreColumna === columna) {
                            if (data.datoFinal !== null && data.datoFinal !== undefined /*&& data.datoFinal !== ''*/) {
                                solventado = true;
                                return solventado;
                            }
                        }
                    } else if (modulo === this.Const.ANUENCIA_DOC) {

                        if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                            if (data.datoFinal !== null && data.datoFinal !== undefined && data.datoFinal !== '') {
                                solventado = true;
                                return solventado;
                            }
                        }
                    } else if (modulo === this.Const.ANUENCIA_SUB_CAT_DOC) {

                        if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.idSubCatDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                            if (data.datoFinal !== null && data.datoFinal !== undefined && data.datoFinal !== '') {
                                solventado = true;
                                return solventado;
                            }
                        }
                    }
                });
            }
        }

        return solventado;
    }

    // @ts-ignore
    getDetalleObservacion(observacionList: AnuenciaObservacion[], modulo: string, columna, idEntidadGenerica: number): AnuenciaObservacion {
        this.objObservacionSolventar = null;


        if (observacionList !== undefined &&
            observacionList.length > 0) {

            // @ts-ignore
            observacionList.some(data => {

                if (modulo === this.Const.ANUENCIA) {
                    if (data.modulo === this.Const.ANUENCIA && data.idAnuencia === idEntidadGenerica && data.nombreColumna === columna) {

                        this.objObservacionSolventar = data;

                        return this.objObservacionSolventar;

                    }

                } else if (modulo === this.Const.ANUENCIA_LOT) {

                    if (data.modulo === this.Const.ANUENCIA_LOT && data.idAnuenciaLote === idEntidadGenerica && data.nombreColumna === columna) {
                        this.objObservacionSolventar = data;
                        return this.objObservacionSolventar;

                    }
                } else if (modulo === this.Const.ANUENCIA_DOC) {

                    if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                        // @ts-ignore
                        this.objObservacionSolventar = data;

                        return this.objObservacionSolventar;

                    }
                } else if (modulo === this.Const.ANUENCIA_SUB_CAT_DOC) {

                    if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.idSubCatDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                        // @ts-ignore
                        this.objObservacionSolventar = data;
                        return this.objObservacionSolventar;
                    }
                }
            });
        }

        // tslint:disable-next-line:no-unused-expression
        return this.objObservacionSolventar;
    }

    indicadorConObservaciones(listaValidar: AnuenciaObservacion[], modulo: string, idEntidadGenerica: any, obj: Anuencia): boolean {
        let valor = true;

        if (obj === undefined  || obj === null) {
            valor = false;
            return valor;
        }

        if(obj.id === undefined || obj.id === null) {
            valor = false;
            return valor;
        }

        if (obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO) {
            valor = false;
            return valor;
        }

        if (obj.id && obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION ||
            obj.estatusAnuenciaDto.codigo === this.Const.OBSERVACIONES_SOLVENTADAS ||
            obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_ENVALIDACION) {

            if (listaValidar !== undefined && listaValidar !== null && listaValidar.length > 0) {

                listaValidar.some(data => {

                    if (modulo === this.Const.ANUENCIA) {

                        if (data.modulo === this.Const.ANUENCIA && data.idAnuencia === idEntidadGenerica) {
                            valor = true;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_DOC) {

                        if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica) {
                            valor = true;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_LOT) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA_LOT && data.idAnuenciaLote === idEntidadGenerica) {
                            valor = true;
                            return valor;
                        } else if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.pivoteIdLote === idEntidadGenerica) {
                            valor = true;
                            return valor;
                        }  else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_SUB_CAT_DOC) {

                        if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.idSubCatDocumento === idEntidadGenerica) {
                            valor = true;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    }
                });
            } else {
                valor = false;
                return valor;
            }
        } else {
            valor = false;
            return valor;
        }

        return valor;
    }

    campoConPrivilegios(anuencia: Anuencia): boolean {

        let valorObservacion = true;

        if (anuencia !== undefined && anuencia !== null && anuencia.id) {
            if (((this.permisoService.getPermission('CAPTURA', 'SOLVENTAR_OBSERVACION') && anuencia.estatusAnuenciaDto !== undefined && (anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO ||
                anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION))) || (this.permisoService.getPermission('CAPTURA', 'EDITAR_DATOS_GENERALES')) || ((this.permisoService.getPermission('CAPTURA', 'MODIFICAR_PREVALIDADA')) && (anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_PRE_VALIDADA))
            ) {
                valorObservacion = false;
            } else {
                valorObservacion = true;
            }
        } else {
            valorObservacion = false;
        }

        return valorObservacion;
    }

    activeDetalleObservacion(listaValidar: AnuenciaObservacion[], modulo: string, idEntidadGenerica: any, columna, obj: Anuencia): boolean {
        let valor = true;

        if (obj === undefined  || obj === null) {
            valor = false;
            return valor;
        }

        if(obj.id === undefined || obj.id === null) {
            valor = false;
            return valor;
        }

        if (obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO) {
            valor = false;
            return valor;
        }

        if (obj.id && obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION ||
            obj.id && obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_ENVALIDACION ||
            obj.id && obj.estatusAnuenciaDto.codigo === this.Const.OBSERVACIONES_SOLVENTADAS) {

            if (listaValidar !== undefined && listaValidar !== null && listaValidar.length > 0) {

                listaValidar.some(data => {

                    if (modulo === this.Const.ANUENCIA) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA && data.idAnuencia === idEntidadGenerica && data.nombreColumna === columna) {
                            valor = true;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_DOC) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                            valor = true;
                            return valor;
                        } else if (data.modulo === this.Const.ANUENCIA_DOC && data.idAnuenciaDocumento === idEntidadGenerica && columna == null) {
                            valor = false;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_LOT) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA_LOT && data.idAnuenciaLote === idEntidadGenerica && data.nombreColumna === columna) {
                            valor = true;
                            return valor;
                            // tslint:disable-next-line:max-line-length
                        } else if (data.modulo === this.Const.ANUENCIA_LOT && data.idAnuenciaLote === idEntidadGenerica && columna == null) {
                            valor = false;
                            return valor;
                        }  else {
                            valor = false;
                            return valor;
                        }
                    } else if (modulo === this.Const.ANUENCIA_SUB_CAT_DOC) {
                        // tslint:disable-next-line:max-line-length
                        if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.idSubCatDocumento === idEntidadGenerica && data.nombreColumna === columna) {
                            valor = true;
                            return valor;
                        } else if (data.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && data.idSubCatDocumento === idEntidadGenerica && columna == null) {
                            valor = false;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    }
                });
            } else {
                valor = false;
                return valor;
            }
        } else {
            valor = false;
            return valor;
        }

        return valor;
    }

    indicadorSolventadoTabla(listaValidar: AnuenciaObservacion[], modulo: string, idEntidadGenerica: any, obj: Anuencia): boolean {
        let valor = true;

        if (obj === undefined  || obj === null) {
            valor = false;
            return valor;
        }

        if(obj.id === undefined || obj.id === null) {
            valor = false;
            return valor;
        }

        if (obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO) {
            valor = false;
            return valor;
        }

        if (obj.id && obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION ||
            obj.id && obj.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_ENVALIDACION ||
            obj.id && obj.estatusAnuenciaDto.codigo === this.Const.OBSERVACIONES_SOLVENTADAS) {

            if (listaValidar !== undefined && listaValidar !== null && listaValidar.length > 0) {
                if (modulo === this.Const.ANUENCIA_DOC) {

                    const existeObservacionDocumento = listaValidar.find(item => {
                        return item.modulo === this.Const.ANUENCIA_DOC && item.idAnuenciaDocumento === idEntidadGenerica;
                    });

                    if (existeObservacionDocumento != null) {

                        const tablaDocumento = listaValidar.find(item => {
                            // tslint:disable-next-line:max-line-length
                            return item.modulo === this.Const.ANUENCIA_DOC && item.idAnuenciaDocumento === idEntidadGenerica && item.codigoEstatusObservacion === 'OBSERVADO';
                        });

                        if (tablaDocumento == null) {
                            valor = true;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    } else {
                        valor = false;
                        return valor;
                    }

                } else if (modulo === this.Const.ANUENCIA_LOT) {

                    const existeObservacionLote = listaValidar.find(item => {
                        return item.modulo === this.Const.ANUENCIA_LOT && item.idAnuenciaLote === idEntidadGenerica;
                    });

                    const existeObservacionSubCategoria = listaValidar.find(item => {
                        return item.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && item.pivoteIdLote === idEntidadGenerica;
                    });

                    if (existeObservacionLote != null || existeObservacionSubCategoria != null) {

                        const tabladLote = listaValidar.find(item => {
                            return item.modulo === this.Const.ANUENCIA_LOT && item.idAnuenciaLote === idEntidadGenerica && item.codigoEstatusObservacion === 'OBSERVADO';
                        });

                        const tabladSubCategoria = listaValidar.find(item => {
                            return item.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && item.pivoteIdLote === idEntidadGenerica && item.codigoEstatusObservacion === 'OBSERVADO';
                        });

                        if (tabladLote == null && tabladSubCategoria == null) {
                            valor = true;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    }  else {
                        valor = false;
                        return valor;
                    }

                } else if (modulo === this.Const.ANUENCIA_SUB_CAT_DOC) {

                    const existeObservacionSubCategoria = listaValidar.find(item => {
                        return item.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && item.idSubCatDocumento === idEntidadGenerica;
                    });

                    if (existeObservacionSubCategoria != null) {

                        const tabladSubCategoria = listaValidar.find(item => {
                            return item.modulo === this.Const.ANUENCIA_SUB_CAT_DOC && item.idSubCatDocumento === idEntidadGenerica && item.codigoEstatusObservacion === 'OBSERVADO';
                        });

                        if (tabladSubCategoria == null) {
                            valor = true;
                            return valor;
                        } else {
                            valor = false;
                            return valor;
                        }
                    } else {
                        valor = false;
                        return valor;
                    }
                }
            } else {
                valor = false;
                return valor;
            }
        } else {
            valor = false;
            return valor;
        }

        return valor;
    }

    botonConPrivilegios(anuencia: Anuencia): boolean {

        let valorObservacion = true;

        if (anuencia !== undefined && anuencia !== null && anuencia.id) {
            if (((anuencia.estatusAnuenciaDto !== undefined && (anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_REGISTRO_INTERNO ||
                anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_ANUENCIA_CONOBSERVACION))) || (this.permisoService.getPermission('CAPTURA', 'EDITAR_DATOS_GENERALES')) || ((this.permisoService.getPermission('CAPTURA', 'MODIFICAR_PREVALIDADA')) && (anuencia.estatusAnuenciaDto.codigo === this.Const.ESTATUS_PRE_VALIDADA))
            ) {
                valorObservacion = false;
            } else {
                valorObservacion = true;
            }
        } else {
            valorObservacion = false;
        }

        return valorObservacion;
    }
}
