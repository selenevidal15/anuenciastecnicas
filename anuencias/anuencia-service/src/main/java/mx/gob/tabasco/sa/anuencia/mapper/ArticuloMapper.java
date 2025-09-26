package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;

public interface ArticuloMapper {

	ArticuloDto mapArticulo(CatalogoArticulos articulo); 
	
	List<ArticuloDto> mapArticulos(Collection<CatalogoArticulos> articulos);
	CatalogoArticulos populateCatalogoArticulos(ArticuloDto articuloDto, CatalogoPartidas partida, CatalogoUnidadMedida unidadMedida);

}
