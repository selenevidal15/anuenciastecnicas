package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoColoresDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;

public interface CatalogoColoresMapper {
	
	CatalogoColoresDto mapCatalogoColores(CatalogoColores catalogoColores);
	
	CatalogoColores populateCatalogoColoreS(CatalogoColoresDto catalogoColoresDto);
	
	List<CatalogoColoresDto> mapListaCatalogoColores(List<CatalogoColores> listaCatalogoColores);	
}
