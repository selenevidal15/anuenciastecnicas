package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoProgramaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPrograma;

public interface CatalogoProgramaMapper {
	CatalogoProgramaDto mapProyecto(CatalogoPrograma programa);

	List<CatalogoProgramaDto> mapProgramas(Collection<CatalogoPrograma> programas);
}
