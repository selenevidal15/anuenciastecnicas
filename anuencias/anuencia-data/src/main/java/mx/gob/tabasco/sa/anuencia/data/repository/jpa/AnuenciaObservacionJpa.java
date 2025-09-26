package mx.gob.tabasco.sa.anuencia.data.repository.jpa;

import java.util.List;
import java.util.Optional;

import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;

public interface AnuenciaObservacionJpa {
	/**
	 * Criteria JPA para obtener la observacion realizada a una columna de cierta entidad.
	 * @param idColumna- id de la columna a buscar su observacion.
	 * @param idAnuencia- id anuencia a buscar su observacion.
	 * @param idAnuenciaLote- id de anuencia lote a buscar su observacion
	 * @param idAnuenciaDocumento- id de la anuencia documento a buscar su observacion.
	 * @param idAnuenciaInsumo- id de la anuencia insumo a buscar su observacion.
	 * @return AnuenciaObservacion-Objeto encontrado de acuerdo a los parametros recibidos.
	 */
	Optional<AnuenciaObservacion> obtenerAnuenciaObservacionColumn(Long idColumna, Long idAnuencia, Long idAnuenciaLote,
			Long idAnuenciaDocumento, Long idAnuenciaInsumo, Long idPaquete);
	
	int countObservacionesPaquete (Long idPaquete);
	
	int countObservacionesSinValidar (Long idAnuencia);
	
	List<AnuenciaObservacion> observacionesSinValidar(Long idAnuencia);
}
