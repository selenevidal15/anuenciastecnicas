package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoProgramaDto;

public interface CatalogoProgramaService {

	CatalogoProgramaDto guardar(CatalogoProgramaDto programa);

	CatalogoProgramaDto actualizar(CatalogoProgramaDto programa);

	CatalogoProgramaDto eliminar(Long id);

	CatalogoProgramaDto getById(Long id);

	List<CatalogoProgramaDto> listaProgramas();
	
	CatalogoProgramaDto activarDesactivarEstatus(Long id, boolean estado);
}
