package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocSolventaObserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteSolventaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionPaqueteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionSolventaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.PaqueteModuloObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCatDocSolventaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacionPaquete;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;

/**
 * @author cmaig
 */
public interface ObservacionService {

	/**
	 * @param anuenciaObservacionDto objeto que se guaradara en la BD
	 * @return anuenciaObservacionDto con el objeto guardado.
	 */
	AnuenciaObservacionDto guardarAnuenciaObservacion(ObservacionDto observacionDto)throws Exception;

	/**
	 * @param anuenciaObservacionDto-objeto que se va actualizar.
	 * @return anuenciaObservacionDto-objeto actualizado en la base de datos.
	 * @throws Exception 
	 */
	AnuenciaObservacionDto actualizarAnuenciaObservacion(AnuenciaObservacionDto anuenciaObservacionDto, long idObservacion) throws Exception;
	
	/**
	 * @param idObservacion-id del objeto anuencia observacion que se va a eliminar.
	 * @return AnuenciaObservacionDto- Objeto eliminado de la base de datos.
	 */
	AnuenciaObservacionDto eliminarAnuenciaObservacion(Long idPaquete, Long idObservacion) throws Exception;

	/**
	 * @param listaObservacionDto- lista de Observaciones Dto a guardar.
	 * @return listaObservacionDto-lista de observaciones que se guardaron en BD.
	 * @throws Exception 
	 */
	List<AnuenciaObservacionDto> actualizarObservacionesMasivo(List<AnuenciaObservacionDto> listaObservacionDto, String usuarioSesion, Long id_paquete,String usuarioApruebaRechaza) throws Exception;
	
	/**
	 * @param codigoEntidad-Observacion de la entidad configurada.
	 * @param Columna- parametro para saber si esta configurada la columna a observar.
	 * @param idEntidadGenerica- id de la entidad generica para saber si tiene dada de alta un registro en anuencai observacion.
	 * @return ObservacionDto- obsjeto que contiene la anuencia observacion columna a observar.
	 */
	ObservacionDto getColumnObservar (String codigoEntidad, String Columna,Long idEntidadGenerica) throws Exception;
	
	/**
	 * Metodo para obtener el listado de columnas a observar
	 * @param codigoEntidad- entidad a observar.
	 * @param folio_anuencia- folio de la anuencia a observar.
	 * @return lista de columnas para observacion.
	 * @throws Exception 
	 */
	List<ObservacionDto> obtenerColumnasTablasObservar(String codigoEntidad, Long idEntidadGenerica, AnuenciaObservacionPaquete paquete) throws Exception;
	
	/**
	 * Obtiene agrupados por paquete y modulos las observaciones de una anuencia.
	 * @param idAnuencia
	 * @return PaqueteModuloObservacionDto
	 */
	List<PaqueteModuloObservacionDto> getPaqueteObservacionDetalle (long idAnuencia);
	
	/**
	 * Actualiza el paquete de observacion.
	 * @param paqueteDto
	 * @param idPaquete
	 * @return AnuenciaObservacionPaqueteDto
	 * @throws Exception
	 */
	AnuenciaObservacionPaqueteDto actualizarPaqueteObservacion(AnuenciaObservacionPaqueteDto paqueteDto, long idPaquete, String usuario) throws Exception;
	
	/**
	 * Retorna lista de observaciones generales a la anuencia.
	 * para poder solventarlas.
	 * @param id_anuencia
	 * @return AnuenciaObservacionDto
	 */
	List<AnuenciaObservacionDto> getObservacionesGenerales(long id_anuencia);
	
	/**
	 * Solventa la observacion de una anuencia y actualiza su observacion en dato final.
	 * @param solventa
	 * @return AnuenciaObservacionSolventaDto
	 * @throws Exception 
	 */
	AnuenciaObservacionSolventaDto updateAnuenciaSolventa (AnuenciaObservacionSolventaDto solventa, String usuarioSesion) throws Exception;
	
	/**
	 * Solventa la observacion de una anuencia lote y actualiza su observacion en dato final.
	 * @param solventa
	 * @return AnuenciaLoteSolventaObservacionDto
	 * @throws Exception 
	 */
	AnuenciaLoteSolventaObservacionDto updateAnuenciaLoteSolventa(AnuenciaLoteSolventaObservacionDto solventa, String usuarioSesion) throws Exception;
	
	/**
	 * Solventa la observacion de una anuencia documentos y actualiza su observacion en dato final.
	 * @param solventa
	 * @return AnuenciaDocSolventaObserDto
	 * @throws Exception 
	 */
	AnuenciaDocSolventaObserDto  updateAnuenciaDocumentoSolventa (AnuenciaObservacionDto solventa, AnuenciaDocumento anuenciaDocumento, String Evento, String usuarioSesion,Long  id_observacion,String columna) throws Exception;

	SubCatDocSolventaObservacionDto updateSubCategoriaDocumentoSolventa(AnuenciaObservacionDto solventa,
			SubCategoriaDocumento subCatDocumento, String Evento, String usuarioSesion, String tipoObservacion,
			String columna) throws Exception;
}
