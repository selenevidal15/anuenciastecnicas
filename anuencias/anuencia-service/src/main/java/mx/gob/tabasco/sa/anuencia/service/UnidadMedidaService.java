package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.UnidadMedidaDto;

public interface UnidadMedidaService {
	
	UnidadMedidaDto guardar(UnidadMedidaDto unidadMedidaDto);
	
	UnidadMedidaDto actualizar(UnidadMedidaDto unidadMedidaDto, Long id);
	
	UnidadMedidaDto getById(Long id);
	
	List<UnidadMedidaDto> list();
	
	List<UnidadMedidaDto> listAll();
	
}
