package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoPartidaDto;

public interface ProyectoPartidaService {
	List<ProyectoPartidaDto> list();
	
	ProyectoPartidaDto guardar(ProyectoPartidaDto proyecto);
	
	ProyectoPartidaDto actualizar(ProyectoPartidaDto proyecto,Long id);
	
	ProyectoPartidaDto eliminar(Long id);
	
	ProyectoPartidaDto getById(Long id);
	
	List<ProyectoPartidaDto> listaPorProyecto(Long idProyecto);
}
