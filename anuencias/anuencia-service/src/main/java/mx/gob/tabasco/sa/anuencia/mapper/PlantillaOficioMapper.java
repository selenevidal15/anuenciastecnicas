package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface PlantillaOficioMapper {
	/**
	 * Plantilla Oficio
	 * 
	 * @param plantillaOficio
	 * @return
	 */
	PlantillaOficioDto mapPlantillaOficio(PlantillaOficio plantillaOficio);

	PlantillaOficio populatePlantillaOficio(PlantillaOficioDto plantillaOficioDto,  CatalogoImagenes logo,
			User usuario);
	
	List<PlantillaOficioDto> listaOficio(Collection<PlantillaOficio> plantillas);
}
