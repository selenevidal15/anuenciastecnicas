package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaUnidadDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaUnidadMedida;

public interface SubCategoriaUnidadMapper {

	SubCategoriaUnidadDto mapUnidadSubCategoria(SubCategoriaUnidadMedida subcategoriaunidad);

	List<SubCategoriaUnidadDto> mapUnidadesSubCategoria(Collection<SubCategoriaUnidadMedida> subCategoriaUnidades);
	
	SubCategoriaUnidadMedida populatePartidaSubCategoria(SubCategoriaUnidadDto subcategoriaUnidadDto,
			CatalogoUnidadMedida unidad, CatalogoSubCategorias subcategoria);

}
