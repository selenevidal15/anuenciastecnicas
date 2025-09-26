package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaSolicitudDto;

public interface PlantillaSolicitudService {

	PlantillaSolicitudDto guardar(PlantillaSolicitudDto plantilla);

	PlantillaSolicitudDto actualizar(PlantillaSolicitudDto plantilla, Long id);

	PlantillaSolicitudDto eliminar(Long id);

	PlantillaSolicitudDto getById(Long id);

	List<PlantillaSolicitudDto> list();
}
