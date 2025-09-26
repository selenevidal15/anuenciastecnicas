package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaCopiaOficioDto;
import mx.gob.tabasco.sa.anuencia.service.impl.PlantillaCopiaOficioServiceImpl;

@RestController
@RequestMapping("/api/plantillaCopiaOficio")
public class PlantillaCopiaOficioResource {
	@Autowired
	PlantillaCopiaOficioServiceImpl plantillaCopiaOficioServiceImpl;

	@PostMapping
	public PlantillaCopiaOficioDto guardarAnuenciaLote(@RequestBody PlantillaCopiaOficioDto plantillaDto) {
		return plantillaCopiaOficioServiceImpl.guardar(plantillaDto);
	}

	@DeleteMapping("/{id}")
	public void eliminar(@PathVariable("id") long id) {
		plantillaCopiaOficioServiceImpl.eliminar(id);
	}

	@GetMapping("/{id_anuencia}")
	public List<PlantillaCopiaOficioDto> list(@PathVariable("id_anuencia") Long idAnuencia,
			@RequestParam(required = false, name = "tipo") String tipo) {
		return plantillaCopiaOficioServiceImpl.list(idAnuencia,tipo);
	}
}
