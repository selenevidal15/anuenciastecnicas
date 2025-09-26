package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaSubCategoriaDto;

public interface PartidaCategoriaService {
	PartidaSubCategoriaDto guardar(PartidaSubCategoriaDto partida);

	PartidaSubCategoriaDto actualizar(PartidaSubCategoriaDto partida, Long id);

	PartidaSubCategoriaDto eliminar(Long id);

	PartidaSubCategoriaDto getById(Long id);
	
	List<PartidaSubCategoriaDto> list(Long idCategoria);
	
	void eliminarPartidaCategoria(Long id);
}
