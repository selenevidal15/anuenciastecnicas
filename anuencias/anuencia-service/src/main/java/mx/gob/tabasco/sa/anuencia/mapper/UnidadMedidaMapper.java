package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.UnidadMedidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;

public interface UnidadMedidaMapper {
	UnidadMedidaDto mapUnidadMedida(CatalogoUnidadMedida unidadMedida);
	
	List<UnidadMedidaDto> mapUnidadesMedida(Collection<CatalogoUnidadMedida> unidadesMedida);
	
	CatalogoUnidadMedida populateUnidadMedida(UnidadMedidaDto unidadMedidaDto);
}
