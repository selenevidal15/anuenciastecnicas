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

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioDto;
import mx.gob.tabasco.sa.anuencia.service.impl.PlantillaOficioServiceImpl;

@RestController
@RequestMapping("/api/plantillaOficio")
public class PlantillaOficioResource {
	@Autowired
	PlantillaOficioServiceImpl plantillaOficioServiceImpl;
	
	@PostMapping
	public PlantillaOficioDto guardar(@RequestBody PlantillaOficioDto plantillaDto) {
		return plantillaOficioServiceImpl.guardar(plantillaDto);
	}
	
	@PutMapping("/{id}")
	public PlantillaOficioDto actualizar(@RequestBody PlantillaOficioDto plantillaDto, @PathVariable("id") long id) {
		return plantillaOficioServiceImpl.actualizar(plantillaDto, id);
	}
	
	@GetMapping()
	public List<PlantillaOficioDto> list() {
		return plantillaOficioServiceImpl.list();
	}
	
	@GetMapping("/{id}")
	public PlantillaOficioDto getById(@PathVariable("id")Long id) {
		return plantillaOficioServiceImpl.getById(id);
	}
}
