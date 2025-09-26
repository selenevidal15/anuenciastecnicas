package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaDto;

public interface PartidaService {
	List<PartidaDto> listByProyecto(Long idProyecto);
	
	List<PartidaDto> listPartida();
	
	PartidaDto guardar(PartidaDto partida);
	
	PartidaDto actualizar(PartidaDto partida,Long id);
	
	PartidaDto getById(Long id);
	
	PartidaDto getByCodigo(String codigo);
	
	List<PartidaDto> getByCodigoList(String codigo);
}
