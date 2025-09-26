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

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaDictamenVistoBuenoDto;
import mx.gob.tabasco.sa.anuencia.service.impl.PlantillaDictamenVistoBuenoServiceImpl;

@RestController
@RequestMapping("/api/plantillaDictamenVistoBueno")
public class PlantillaDictamenVistoBuenoResource {
	@Autowired
	PlantillaDictamenVistoBuenoServiceImpl plantillaDictamenVistoBuenoService;

	@PostMapping
	public PlantillaDictamenVistoBuenoDto guardar(@RequestBody PlantillaDictamenVistoBuenoDto plantillaDto) {
		return plantillaDictamenVistoBuenoService.guardar(plantillaDto);
	}

	@PutMapping("/{id}")
	public PlantillaDictamenVistoBuenoDto actualizar(@RequestBody PlantillaDictamenVistoBuenoDto plantillaDto,
			@PathVariable("id") Long id) {
		return plantillaDictamenVistoBuenoService.actualizar(plantillaDto, id);
	}

	@GetMapping()
	public List<PlantillaDictamenVistoBuenoDto> list() {
		return plantillaDictamenVistoBuenoService.list();
	}

	@GetMapping("/{id}")
	public PlantillaDictamenVistoBuenoDto getById(@PathVariable("id") Long id) {
		return plantillaDictamenVistoBuenoService.getById(id);
	}
}
