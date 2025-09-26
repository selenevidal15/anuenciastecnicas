package mx.gob.tabasco.sa.anuencia.service;

import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Nodo;
import mx.gob.tabasco.sa.anuencia.data.model.Proceso;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoNodo;
import mx.gob.tabasco.sa.anuencia.data.model.Secuencia;
import mx.gob.tabasco.sa.anuencia.data.model.User;

/*
 * Servicio que administra el proceso de una entidad
 * 
 * 
 * Reglas:
 * 
 * EVENTOS:
 * 
 * 1.- Un evento de tipo INICIO tiene avance automático
 * 2.- Un evento de tipo INTERMEDIO tiene avance automático y genera la siguiente tarea asociada a dicho evento
 * 3.- Los eventos intermedios se generan cuando se cumple la condición de la compuerta de tipo BASADA_EVENTO
 * 4.- Un evento de tipo FINAL no realiza ningun avance
 * 
 * 
 * ACTIVIDADES:
 * 1.- Las actividades se generan y esperan a ser realizadas.
 * 
 * COMPUERTAS
 * 1.- Las compuertas de tipo EXCLUSIVA validan el estatus de la entidad y avanzan a la secuencia correspondiente
 * (la validacion se hace con el codigo del estatus de la entidad y el codigo del estado asociado a la compuerta)
 * 2.- Las compuertas de tipo BASADA_EVENTO se generan y esperan a que se produzca al menos uno de los eventos asociados a dicha compuerta 
 * */

public interface ProcesoService {
	ProcesoDto crear(ProcesoDto procesoDto);

	ProcesoDto realizarActividad(ProcesoNodoDto procesoNodoDto, String codigoUsuario);

	ProcesoDto validarCompuertaBasadaEvento(ProcesoNodoDto compuerta, String codigoEvento, String codigoUsuario);

	ProcesoDto validarCompuertaExclusiva(ProcesoNodoDto compuerta, String codigoValidar, String codigoUsuario);

	ProcesoNodo crearProcesoNodo(Proceso proceso, Nodo nodo, User usuario);
	
	ProcesoDto crearProcesoNodoDesvalida(ProcesoDto proceso, String observacion, String usuario);

	void iniciar(Proceso proceso, User usuario);

	ProcesoNodo avanzarSecuencia(Proceso proceso, Secuencia secuencia, User usuario);
}
