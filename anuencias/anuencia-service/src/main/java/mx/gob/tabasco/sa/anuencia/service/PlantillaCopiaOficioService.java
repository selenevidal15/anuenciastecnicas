package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaCopiaOficioDto;

public interface PlantillaCopiaOficioService {

	PlantillaCopiaOficioDto guardar(PlantillaCopiaOficioDto PlantillaCopiaOficioDto);
	
	PlantillaCopiaOficioDto actualizar(PlantillaCopiaOficioDto PlantillaCopiaOficioDto,Long id_plantilla);
	
	void eliminar(Long id);
	
	PlantillaCopiaOficioDto getById(Long id);
	
	List<PlantillaCopiaOficioDto> list(Long IdAnuencia,String tipo);
}
