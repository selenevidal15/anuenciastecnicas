package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaDictamenVistoBuenoDto;

public interface PlantillaDictamenVistoBuenoService {
	PlantillaDictamenVistoBuenoDto guardar(PlantillaDictamenVistoBuenoDto plantillaDto);
	
	PlantillaDictamenVistoBuenoDto actualizar(PlantillaDictamenVistoBuenoDto plantillaDto ,Long id);
	
	PlantillaDictamenVistoBuenoDto getById(Long id);
	
	List<PlantillaDictamenVistoBuenoDto> list();
}
