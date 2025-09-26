package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioRespuestaConCopiaDto;

public interface PlantillaOficioRespuestaConCopiaService {
	PlantillaOficioRespuestaConCopiaDto guardar(PlantillaOficioRespuestaConCopiaDto plantilla);
	
	PlantillaOficioRespuestaConCopiaDto actualizar(PlantillaOficioRespuestaConCopiaDto plantilla,Long id);
	
	PlantillaOficioRespuestaConCopiaDto eliminar(Long id);
	
	PlantillaOficioRespuestaConCopiaDto getById(Long id);
	
	List<PlantillaOficioRespuestaConCopiaDto> list(Long idPlantilla);

	List<PlantillaOficioRespuestaConCopiaDto> listConCopiaSolicitud(Long idPlantillaSolicitud);
}
