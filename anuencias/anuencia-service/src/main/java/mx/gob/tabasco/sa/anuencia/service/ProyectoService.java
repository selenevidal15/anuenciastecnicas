package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.EjercicioDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoDto;

public interface ProyectoService {
	List<ProyectoDto> list(Long idEntidad);
	
	ProyectoDto guardar(ProyectoDto proyecto);
	
	ProyectoDto actualizar(ProyectoDto proyecto,Long id);
	
	ProyectoDto eliminar(Long id);
	
	ProyectoDto getById(Long id);
	
	List<ProyectoDto> listaProyectos();
	
	EjercicioDto obtenerEjercicioVigente();
}
