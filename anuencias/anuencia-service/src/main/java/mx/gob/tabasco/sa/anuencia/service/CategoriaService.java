package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CategoriaDto;

public interface CategoriaService {
	
	CategoriaDto guardar(CategoriaDto categoria);

	CategoriaDto actualizar(CategoriaDto categoria, Long id);

	CategoriaDto eliminar(Long id);

	CategoriaDto getById(Long id);
	
	List<CategoriaDto> list();
	
	List<CategoriaDto> listByPartida(Long idPartida);
	
	CategoriaDto eliminarImagen(Long id);
}
