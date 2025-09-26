package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioRespuestaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficioRespuestaConCopia;

public interface PlantillaOficioRespuestaConCopiaMapper {

	PlantillaOficioRespuestaConCopiaDto mapPlantillaOficioRespuestaConCopia(PlantillaOficioRespuestaConCopia plantilla);

	PlantillaOficioRespuestaConCopia populatePlantillaOficioRespuestaConCopia(
			PlantillaOficioRespuestaConCopiaDto plantillaDto, PlantillaOficio oficio);

	List<PlantillaOficioRespuestaConCopiaDto> listaPlantillaOficioRespuestaConCopia(Collection<PlantillaOficioRespuestaConCopia> plantillas);
}
