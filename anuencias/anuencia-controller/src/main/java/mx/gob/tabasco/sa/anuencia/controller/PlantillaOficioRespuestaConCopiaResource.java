package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioRespuestaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.service.PlantillaOficioRespuestaConCopiaService;

@RestController
@RequestMapping("/api/plantillaOficioRespuestaConCopia")
public class PlantillaOficioRespuestaConCopiaResource {
	@Autowired
	PlantillaOficioRespuestaConCopiaService plantillaOficioRespuestaConCopiaService;

	@PostMapping
	public PlantillaOficioRespuestaConCopiaDto guardar(
			@RequestBody PlantillaOficioRespuestaConCopiaDto plantillaOficioRespuestaConCopiaDto) {
		return plantillaOficioRespuestaConCopiaService.guardar(plantillaOficioRespuestaConCopiaDto);
	}

	@PutMapping("/{id}")
	public PlantillaOficioRespuestaConCopiaDto actualizar(
			@RequestBody PlantillaOficioRespuestaConCopiaDto plantillaOficioRespuestaConCopiaDto,
			@PathVariable("id") long id) {
		return plantillaOficioRespuestaConCopiaService.actualizar(plantillaOficioRespuestaConCopiaDto, id);
	}

	@GetMapping("/lista/{id-plantilla}")
	public List<PlantillaOficioRespuestaConCopiaDto> list(@PathVariable("id-plantilla") long id) {
		return plantillaOficioRespuestaConCopiaService.list(id);
	}

	@DeleteMapping("/{id}")
	public PlantillaOficioRespuestaConCopiaDto eliminar(
			@PathVariable("id") long id) throws Exception {

		return plantillaOficioRespuestaConCopiaService.eliminar(id);
	}
	
	@GetMapping("/{id}")
	public PlantillaOficioRespuestaConCopiaDto getById(@PathVariable("id") long id) {
		return plantillaOficioRespuestaConCopiaService.getById(id);
	}
}
