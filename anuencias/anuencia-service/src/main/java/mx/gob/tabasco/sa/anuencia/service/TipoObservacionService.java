package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoObservacionDto;

public interface TipoObservacionService {
	
	TipoObservacionDto guardar(TipoObservacionDto tipoObservacionDto);
	
	 TipoObservacionDto getById(Long id);
		
		TipoObservacionDto actualizar(TipoObservacionDto tipoObservacionDto, Long id);
	
		List<TipoObservacionDto> list();
		
		List<TipoObservacionDto> listAll();
}
