package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaCopiaOficioDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaCopiaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface PlantillaCopiaOficioMapper {
	PlantillaCopiaOficioDto mapPlantillaCopiaOficio(PlantillaCopiaOficio plantillaCopiaOficio);

	PlantillaCopiaOficio populatePlantillaCopiaOficio(PlantillaCopiaOficioDto plantillaOficioDto, User usuario,
			Anuencia anuencia);
	
	List<PlantillaCopiaOficioDto> listaConCopia(Collection<PlantillaCopiaOficio> usuarioPlantilla);
}
