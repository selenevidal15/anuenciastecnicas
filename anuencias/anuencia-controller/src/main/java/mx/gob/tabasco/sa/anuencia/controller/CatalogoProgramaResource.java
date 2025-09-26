package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoProgramaDto;
import mx.gob.tabasco.sa.anuencia.service.CatalogoProgramaService;

@RestController
@RequestMapping("/api/catalogoPrograma")
public class CatalogoProgramaResource {
	
	@Autowired
	CatalogoProgramaService programaService;
	
	
	@PostMapping("/save")
	public CatalogoProgramaDto guardar(@RequestBody CatalogoProgramaDto catalogoProgramaDto) {
		return programaService.guardar(catalogoProgramaDto);
	}

	@PutMapping("update")
	public CatalogoProgramaDto actualizar(@RequestBody CatalogoProgramaDto catalogoProgramaDto) {
		return programaService.actualizar(catalogoProgramaDto);
	}

	@GetMapping()
	public List<CatalogoProgramaDto> list() {
		return programaService.listaProgramas();
	}

	@GetMapping("/{id}")
	public CatalogoProgramaDto getById(@PathVariable("id") long id) {
		return programaService.getById(id);
	}

	@PutMapping("/activar-desactivar/{id}")
	public CatalogoProgramaDto getActivarDesactivar(@PathVariable("id") long id, 
		@RequestBody CatalogoProgramaDto programaDto, 
		@RequestParam(required = false, name = "estado") Boolean estado) {
		return programaService.activarDesactivarEstatus(id, estado);
	}
}
