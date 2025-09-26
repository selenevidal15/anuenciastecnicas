package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaUnidadDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UnidadMedidaDto;

public interface SubCategoriaUnidadService {
	List<SubCategoriaUnidadDto> list(Long idSubCategoria);
	
	List<UnidadMedidaDto> listBySubCategoriaAndActivo(Long idSubCategoria);
	
	List<SubCategoriaUnidadDto> listBySubCategoriaAndActivo2(Long idSubCategoria);
	
	SubCategoriaUnidadDto guardar(SubCategoriaUnidadDto subcategoriaUnidad);
	
	SubCategoriaUnidadDto actualizar(SubCategoriaUnidadDto subcategoriaUnidad, Long id);
	
	void eliminarUnidadSubCategoria(Long id);

}
