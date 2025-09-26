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

import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoPartidaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ProyectoPartidaServiceImpl;

@RestController
@RequestMapping("/api/proyectoPartida")
public class ProyectoPartidaResource {
	@Autowired
	ProyectoPartidaServiceImpl proyectoPartidaServiceImpl;

	@PostMapping()
	public ProyectoPartidaDto guadar(@RequestBody ProyectoPartidaDto proyectoPartidaDto) {
		return proyectoPartidaServiceImpl.guardar(proyectoPartidaDto);
	}

	@PutMapping("/{id}")
	public ProyectoPartidaDto actualizar(@PathVariable("id") Long id,
			@RequestBody ProyectoPartidaDto proyectoPartidaDto) {
		return proyectoPartidaServiceImpl.actualizar(proyectoPartidaDto,id);
	}

	@GetMapping("/{id}")
	public List<ProyectoPartidaDto> list(@PathVariable("id") Long id) {
		return proyectoPartidaServiceImpl.listaPorProyecto(id);
	}
}
