package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDto;

public interface CatalogoSubCategoriaService {
	
	SubCategoriaDto guardar(SubCategoriaDto subCategoria);

	SubCategoriaDto actualizar(SubCategoriaDto subCategoria, Long id);

	SubCategoriaDto eliminar(Long id);

	SubCategoriaDto getById(Long id);
	
	List<SubCategoriaDto> listByCategoria(Long idCategoria);
	
	List<SubCategoriaDto> listByActivo();
	
	SubCategoriaDto eliminarImagen(Long id);
}
