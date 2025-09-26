export class ConstModule {
  // ---------------------APARTADO PARA CONFIGURACION DE COLUMNAS Y MODULOS A OBSERVAR----------------

  // -------ALTA MODULO A OBSERVAR------------------

  static  ANUENCIA = 'ANUENCIA';
  static  ANUENCIA_DOC  = 'ANUENCIA_DOCUMENTOS';
  static  ANUENCIA_SUB_CAT_DOC = 'SUBCATEGORIA_DOCUMENTO';
  static  ANUENCIA_LOT = 'ANUENCIA_LOTES';

  // -----------------------------------------------------

  // COLUMNAS OBSERVABLES DEL MODULO DE ANUENCIA.

  static  ANUENCIA_DESC  = 'desc_anuencia';
  static  ANUENCIA_JUST  = 'justificacion_anuencia';
  static  ANUENCIA_FECHA_SOLICITA = 'fecha_solicitud_anuencia';
  static  ANUENCIA_NUM_SOLICITUD  = 'num_solicitud_anuencia';
  static  ANUENCIA_TIPO_ANUENCIA = 'cve_tipo_anuencia';
  static  ANUENCIA_ENTIDAD_SOLICITANTE = 'cve_entidad_solicitante';
  static  ANUENCIA_AREA_ADM_SOLICITANTE = 'cve_area_admin_solicitamte';
  static  ANUENCIA_NUM_REQUISICION = 'num_requisicion';
  static  ANUENCIA_NUM_OFI_SOLICITUD = 'num_oficio_solicitud';
  static  ANUENCIA_FECHA_RECEP_OFI_SOLICITUD = 'fecha_recepcion_oficio_solicitud';
  static  ANUENCIA_FECHA_OFI_SOLICITUD = 'fecha_oficio_solicitud';
  static  ANUENCIA_NUM_OFI_RESPUESTA = 'num_oficio_respuesta_anuencia';
  static  ANUENCIA_FECH_OFI_RESPUESTA = 'fecha_oficio_respuesta_anuencia';
  static  ANUENCIA_FECH_ENTREGA_OFI_RESPUESTA = 'fecha_entrega_oficio_respuesta_anuencia';
  static  ANUENCIA_NUMERO_SOLICITUD_REQUISICION = 'num_solicitud_requisicion';

  // -------COLUMNAS OBSERVABLES DEL MODULO DE ANUENCIA LOTES.-----------
  static  ANUENCIA_LOTE_NUM = 'numero_lote';
  static  ANUENCIA_LOTE_DESC = 'desc_lote';
  static  ANUENCIA_LOTE_DESC_ABREV = 'desc_lote_abrev';
  static  ANUENCIA_LOTE_CANT = 'cantidad';
  static  ANUENCIA_LOTE_PRECIO = 'precio_unitario';
  static  ANUENCIA_LOTE_CVE_UNIDAD_MED = 'cve_unidad_medida';
  static  ANUENCIA_LOTE_CVE_CAT = 'cve_categoria';
  static  ANUENCIA_LOTE_CVE_SUBCAT = 'cve_subcategoria';
  static  ANUENCIA_LOTE_CVE_PROYECTO = 'cve_proyecto';
  static  ANUENCIA_LOTE_CVE_PARTIDA = 'cve_partida';
  static  ANUENCIA_LOTE_CVE_ARTICULO = 'cve_articulo';
  static  ANUENCIA_LOTE_DESC_CATEGORIA = 'desc_categoria';
  static  ANUENCIA_LOTE_DESC_SUBCATEGORIA = 'desc_subcategoria';

  // --------COLUMNAS DEL MODULO DE SUBCATEGORIA_DOCUMENTO.-------------

  static SUBCATEGORIA_DOC_CVE = 'cve_subcategoria_documento';
  static SUBCATEGORIA_DOC_CVE_PROVEEDOR = 'cve_proveedor';
  static SUBCATEGORIA_DOC_FECHA_DOCUMENTO = 'fecha_documento';
  static SUBCATEGORIA_DOC_NOMBRE_DOCUMENTO = 'nombre_documento';

  // ---------COLUMNAS OBSERVABLES DEL MODULO DE ANUENCIA_DOCUMENTOS.---------

  static ANU_DOC_DOC = 'cve_anuencia_documento';
  static ANU_DOC_PROVEEDOR = 'cve_proveedor';
  static ANU_DOC_FECHA_DOC = 'fecha_documento';
  static ANU_DOC_NOM_DOC = 'nombre_documento';

  // -----------------------------------------------FIN APARTADO DE CONSTANTE DE OBSERVACIONES----------------------------

  // Estatus por lo que pasara una observacion.

  static ESTATUS_OBSERVACION_REGISTRADA = 'REGISTRADA';
  static ESTATUS_OBSERVACION_ENVIADA = 'ENVIADA';
  static ESTATUS_OBSERVACION_SOLVENTADA = 'SOLVENTADA';
  static ESTATUS_OBSERVACION_REVISADA = 'REVISADA';
  static ESTATUS_OBSERVACION_APROBADA = 'APROBADA';
  static ESTATUS_OBSERVACION_RECHAZADA = 'RECHAZADA';
  static ESTATUS_OBSERVACION_OBSERVADO = 'OBSERVADO';
  static ESTATUS_OBSERVACION_REOBSERVADO = 'REOBSERVADO';

  // ESTATUS DE LA ANUENCIA
  static ESTATUS_REGISTRO_INTERNO = 'REGISTROINTERNO';
  static ESTATUS_ANUENCIA_ENVIADA = 'ENVIADA';
  static ESTATUS_ANUENCIA_RECIBIDA = 'RECIBIDA';
  static ESTATUS_ANUENCIA_ENVALIDACION = 'ENVALIDACION';
  static ESTATUS_ANUENCIA_CONOBSERVACION = 'CONOBSERVACIONES';
  static OBSERVACIONES_SOLVENTADAS = 'OBSERVACIONESSOLVENTADAS';
  static ESTATUS_CALIFICADA = 'CALIFICADA';

  static ESTATUS_ANUENCIA_VALIDADA_PARA_FIRMA = 'VALIDADAPARAFIRMA';
  static ESTATUS_ANUENCIA_FIRMA_DICTAMEN = 'FIRMADICTAMEN';
  static ESTATUS_ANUENCIA_FIRMA_OFICIO = 'FIRMAOFICIO';

  static ESTATUS_AUTORIZADA = 'AUTORIZADA';
  static ESTATUS_RECHAZADA = 'RECHAZADA';
  static ESTATUS_CANCELADA = 'CANCELADA';
  static ESTATUS_PRE_VALIDADA = 'PRE_VALIDADA';
  static ESTATUS_FINALIZADA = 'FINALIZADA';
  static ESTATUS_FINALIZADA_RECHAZADA = 'FINALIZADA_RECHAZADA';

  //COMPUERTAS DEL PROCESO
  static CALIFICACION = 'VALIDACION';
  static AUTORIZACION = 'AUTORIZACION';
  static FINALIZACION = 'FINALIZACION';
  static POS_FINALIZACION = 'POS_FINALIZACION';

  // EVENTOS DEL PROCESO DE LA ANUENCIA
  static CALIFICACION_VALIDADOR = 'VALIDACION_VALIDADOR';
  static CALIFICACION_AUTORIZA = 'VALIDACION_AUTORIZA';
  static ENVIO_OBSERVACIONES = 'ENVIO_OBSERVACIONES';
  static APROBACION = 'APROBACION';
  static DES_VALIDACION = 'DES_VALIDACION';
  static ENVIAR_SOLICITUD_ANUENCIA = 'ENVIAR_SOLICITUD_S.A.I.G.';
  static ENVIAR_SOLICITUD_VALIDACION = 'ENVIAR_SOLICITUD_VALIDADOR';
  static RECIBIR_SOLICITUD_ANUENCIA = 'RECIBIR_SOLICITUD_C.M.A.I.G.';
  static PROCESO_VALIDACION = 'RECIBIR_SOLICITUD_VALIDADOR';
  static ENVIAR_CORRECCIONES = 'ENVIAR_CORRECCIONES';
  static EVENTO_PREVALIDACION = 'ENVIO_PREVALIDACION';
  static EVENTO_VALIDACION = 'ENVIO_VALIDACION';
  static EVENTO_FINALIZACION = 'FINALIZA';
  //Firmas
  static REVISAR_VALIDACION = 'REVISAR_VALIDACION';
  static VALIDACION_REVISOR = 'VALIDACION_REVISOR';
  static FIRMA_DICTAMEN = 'FIRMA_DICTAMEN';
  static ENVIAR_FIRMA_DICTAMEN = 'ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.';
  static EVENTO_FIRMA_OFICIO = 'FIRMAR_ANUENCIA_C.M.A.I.G.';
  static EVENTO_FIRMA_DICTAMEN = 'IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.';
  static EVENTO_VALIDACION_PARA_FIRMA = 'VALIDACION_PARA_FIRMA';

  //Firmas

  // TIPO PROCESO
  static COMPUERTA = 'COMPUERTA';
  static BASADA_EVENTOS = 'BASADA_EVENTOS';
  static ACTIVIDAD = 'ACTIVIDAD';

  // CODIGO ACTIVIDAD
  static RECIBIR_OBSERVACIONES = 'RECIBIR_OBSERVACIONES';
  static REVISAR_OBSERVACIONES_SOLVENTADAS = 'RECIBIR_OBSERVACIONES_SOLVENTADAS';

  // Comodin de la categorizacion del recurso solicitado en lote
  static CATEGORIZACION_COMODIN = ' No definido';

  // Versiín de la aplicación
  static VERSION_BUILD = '1.0-202005232345';

  // TIPO DE REPORTE

  static TIPO_VISTO_BUENO = 'VISTOBUENO';
  static TIPO_DICTAMEN = 'DICTAMEN';

  static MODIFICO_DATO = 'MODIFICO_DATO';
  static MODIFICO_DOCUMENTO = 'MODIFICO_DOCUMENTO';

  static getMaxDate() : string {
    let today = new Date();
    let year = today.getFullYear();
    let month = today.getMonth() + 1;
    let day = today.getDate();

    let response = year + '-' + ('00' + month).slice(-2) + '-' + ('00' + day).slice(-2);
    return response;
  }

  static validarFechaLesserToday(fecha: any): boolean {
    //agregarle pipe al today  this.datePipe.transform(this.fechaDocumento, 'yyyy-MM-dd z')).toString());

    let today = new Date();
    console.log("new Date:"+new Date);
    let compare = new Date(fecha);
    console.log("si "+ compare+" es mayor que "+today);
    if(compare > today){
      return false;
    }else{
      return true;
    }
  }
}
