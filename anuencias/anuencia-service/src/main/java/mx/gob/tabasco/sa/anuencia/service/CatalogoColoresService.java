package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoColoresDto;

public interface CatalogoColoresService {
	
	CatalogoColoresDto guardar(CatalogoColoresDto catalogoColoresDto);
	
	CatalogoColoresDto actualizar(Long id, CatalogoColoresDto catalogoColoresDto);
	
	CatalogoColoresDto getById(Long id);
	
	List<CatalogoColoresDto> list();
	
	List<CatalogoColoresDto> listAll();
}
