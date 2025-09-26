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

import mx.gob.tabasco.sa.anuencia.data.dto.EjercicioDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoDto;
import mx.gob.tabasco.sa.anuencia.service.ProyectoService;

@RestController
@RequestMapping("/api/proyecto")
public class ProyectoResource {
	@Autowired
	ProyectoService proyectoService;
	
	
	@PostMapping
	public ProyectoDto guardar(@RequestBody ProyectoDto proyectoDto) {
		return proyectoService.guardar(proyectoDto);
	}

	@PutMapping("/{id}")
	public ProyectoDto actualizar(@RequestBody ProyectoDto proyectoDto,
			@PathVariable("id") long id) {
		return proyectoService.actualizar(proyectoDto, id);
	}

	@GetMapping()
	public List<ProyectoDto> list() {
		return proyectoService.listaProyectos();
	}

	@GetMapping("/{id}")
	public ProyectoDto getById(@PathVariable("id") long id) {
		return proyectoService.getById(id);
	}
	
	@GetMapping("/ejercicio-vigente")
	public EjercicioDto getEjercioVigente() {
		return proyectoService.obtenerEjercicioVigente();
	}
}
