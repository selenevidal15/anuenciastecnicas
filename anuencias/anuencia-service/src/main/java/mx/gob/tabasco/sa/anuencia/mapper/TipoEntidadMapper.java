package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoEntidadDto;
import mx.gob.tabasco.sa.anuencia.data.model.TipoEntidad;

public interface TipoEntidadMapper {
	
	TipoEntidadDto mapTipoEntidad(TipoEntidad tipoEntidad); 

	List<TipoEntidadDto> mapListaTiposEntidad(Collection<TipoEntidad> listaTiposEntidad);
}
