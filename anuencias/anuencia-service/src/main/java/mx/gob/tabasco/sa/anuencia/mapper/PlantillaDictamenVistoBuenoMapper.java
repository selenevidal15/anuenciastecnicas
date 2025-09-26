package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaDictamenVistoBuenoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface PlantillaDictamenVistoBuenoMapper {
	/**
	 * Plantilla Dictamen visto Bueno.
	 * 
	 * @param plantillaCopiaOficio
	 * @return
	 */
	PlantillaDictamenVistoBuenoDto mapPlantillaDictamenVistoBueno(
			PlantillaDictamenVistoBueno plantillaDictamenVistoBuenoDto);

	PlantillaDictamenVistoBueno populatePlantillaDictamenVistoBueno(
			PlantillaDictamenVistoBuenoDto plantillaDictamenVistoBuenoDto, User usuario,
			CatalogoImagenes logo);

	List<PlantillaDictamenVistoBuenoDto> listaPlantilla(Collection<PlantillaDictamenVistoBueno> plantillas);
}
