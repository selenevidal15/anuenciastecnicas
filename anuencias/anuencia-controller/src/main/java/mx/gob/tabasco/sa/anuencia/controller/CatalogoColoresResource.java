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

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoColoresDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoColoresServiceImpl;

@RestController
@RequestMapping("/api/catalogoColores")
public class CatalogoColoresResource {

	@Autowired
	CatalogoColoresServiceImpl catalogoColoresService;

	@PostMapping
	public CatalogoColoresDto guardar(@RequestBody CatalogoColoresDto catalogoColoresDto) {
		return catalogoColoresService.guardar(catalogoColoresDto);
	}

	@PutMapping("/{id}")
	public CatalogoColoresDto actualizar(@PathVariable("id") Long id,
			@RequestBody CatalogoColoresDto catalogoColoresDto) {
		return catalogoColoresService.actualizar(id, catalogoColoresDto);
	}

	@GetMapping("/{id}")
	public CatalogoColoresDto getById(@PathVariable("id") Long id) {
		return catalogoColoresService.getById(id);
	}

	@GetMapping
	public List<CatalogoColoresDto> list() {
		return catalogoColoresService.list();
	}
	
	@GetMapping("/listAll")
	public List<CatalogoColoresDto> listAlll() {
		return catalogoColoresService.listAll();
	}
}
