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

import mx.gob.tabasco.sa.anuencia.data.dto.UnidadMedidaDto;
import mx.gob.tabasco.sa.anuencia.service.UnidadMedidaService;

@RestController
@RequestMapping("/api/unidadMedida")
public class UnidadMedidaResource {
	
	@Autowired
	UnidadMedidaService unidadMedidaService;
	
	@PostMapping
	public UnidadMedidaDto guardar(@RequestBody UnidadMedidaDto unidadMedidaDto) {
		return unidadMedidaService.guardar(unidadMedidaDto);
	}

	@PutMapping("/{id}")
	public UnidadMedidaDto actualizar(@RequestBody UnidadMedidaDto unidadMedidaDto,
			@PathVariable("id") long id) {
		return unidadMedidaService.actualizar(unidadMedidaDto, id);
	}
	
	@GetMapping("/{id}")
	public UnidadMedidaDto getById(@PathVariable("id") long id) {
		return unidadMedidaService.getById(id);
	}
	
	@GetMapping()
	public List<UnidadMedidaDto> list() {
		return unidadMedidaService.list();
	}
	
	@GetMapping("/listAll")
	public List<UnidadMedidaDto> listAll() {
		return unidadMedidaService.listAll();
	}

}
