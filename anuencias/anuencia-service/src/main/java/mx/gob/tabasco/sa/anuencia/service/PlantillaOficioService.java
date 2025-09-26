package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioDto;

public interface PlantillaOficioService {
	PlantillaOficioDto guardar(PlantillaOficioDto plantilla);
	
	PlantillaOficioDto actualizar(PlantillaOficioDto plantilla,Long id);
	
	PlantillaOficioDto eliminar(Long id);
	
	PlantillaOficioDto getById(Long id);
	
	List<PlantillaOficioDto> list();
}
