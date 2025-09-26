package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioRespuestaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaSolicitudDto;
import mx.gob.tabasco.sa.anuencia.service.PlantillaOficioRespuestaConCopiaService;
import mx.gob.tabasco.sa.anuencia.service.PlantillaSolicitudService;

@RestController
@RequestMapping("/api/plantillaSolicitud")
public class PlantillaSolicitudResource {
	@Autowired
	PlantillaSolicitudService plantillaSolicitudService;
	
	@Autowired
	PlantillaOficioRespuestaConCopiaService plantillaOficioRespuestaConCopiaService;

	@PostMapping
	public PlantillaSolicitudDto guardar(@RequestBody PlantillaSolicitudDto plantillaDto) {
		return plantillaSolicitudService.guardar(plantillaDto);
	}

	@PutMapping("/{id}")
	public PlantillaSolicitudDto actualizar(@RequestBody PlantillaSolicitudDto plantillaDto,
			@PathVariable("id") long id) {
		return plantillaSolicitudService.actualizar(plantillaDto, id);
	}

	@GetMapping()
	public List<PlantillaSolicitudDto> list() {
		return plantillaSolicitudService.list();
	}

	@GetMapping("/{id}")
	public PlantillaSolicitudDto getById(@PathVariable("id") long id) {
		return plantillaSolicitudService.getById(id);
	}
	
	@GetMapping("/copia-solicitud/{idPlantillaSolicitud}")
	public List<PlantillaOficioRespuestaConCopiaDto> getListaConCopiaSolicitud(@PathVariable("idPlantillaSolicitud") long id) {
		return plantillaOficioRespuestaConCopiaService.listConCopiaSolicitud(id);
	}
}
