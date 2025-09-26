package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion;

public interface TipoObservacionMapper {
	TipoObservacionDto mapTipoObservacion(TipoObservacion tipoObservacion);
	
	List<TipoObservacionDto> mapTipoObservaciones(Collection<TipoObservacion> listaTipoObservaciones);
	
	TipoObservacion populateTipoObservacion(TipoObservacionDto tipoObservacionDto);
	
}
