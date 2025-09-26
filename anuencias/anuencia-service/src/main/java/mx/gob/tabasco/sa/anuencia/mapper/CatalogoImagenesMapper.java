package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoImagenesDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;

public interface CatalogoImagenesMapper {
	
	CatalogoImagenesDto mapCatalogoImagenes(CatalogoImagenes catalogoImagenes);
	
	CatalogoImagenes populateCatalogoImagenes(CatalogoImagenesDto catalogoImagenesDto);
	
	List<CatalogoImagenesDto> mapListCatalogoImagenes(List<CatalogoImagenes> catalogoImagenes);

}
