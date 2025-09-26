package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaSolicitudDto;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;
import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface PlantillaSolicitudMapper {
	PlantillaSolicitudDto mapPlantillaSolicitud(PlantillaSolicitud plantillaSolicitud);

	PlantillaSolicitud populatePlantillaSolicitud(PlantillaSolicitudDto plantillaSolicitudDto, 
			User usuarioDestinario,User usuarioAtencion);
	
	List<PlantillaSolicitudDto> list(Collection<PlantillaSolicitud> plantillas);
}
