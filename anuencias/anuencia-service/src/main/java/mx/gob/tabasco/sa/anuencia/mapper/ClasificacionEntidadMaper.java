package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ClasificacionEntidadDto;
import mx.gob.tabasco.sa.anuencia.data.model.ClasificacionEntidad;

public interface ClasificacionEntidadMaper {

	ClasificacionEntidadDto mapClasificacionEntidad(ClasificacionEntidad clasificacionEntidad); 

	List<ClasificacionEntidadDto> mapListaClasificacionEntidad(Collection<ClasificacionEntidad> listaClasificacionEntidad);
}
