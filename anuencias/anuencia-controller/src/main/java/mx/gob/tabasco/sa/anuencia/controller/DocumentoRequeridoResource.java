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

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.service.DocumentoRequeridoService;

@RestController
@RequestMapping("/api/documentoRequerido")
public class DocumentoRequeridoResource {
	@Autowired
	DocumentoRequeridoService documentoRequeridoService;
	
	@GetMapping() 
	public List<AnuenciaDocumentorequeridoDto> list() {
		return documentoRequeridoService.list();
	}
	
	@PostMapping()
	public AnuenciaDocumentorequeridoDto guardar(@RequestBody AnuenciaDocumentorequeridoDto categoriaDto) {
		return documentoRequeridoService.guardar(categoriaDto);
	}

	@PutMapping("/{id}")
	public AnuenciaDocumentorequeridoDto actualizar(@RequestBody AnuenciaDocumentorequeridoDto categoriaDto,
			@PathVariable("id") long id) {
		return documentoRequeridoService.actualizar(categoriaDto, id);
	}
	
	@GetMapping("/{id}")
	public AnuenciaDocumentorequeridoDto getById(@PathVariable("id") long id) {
		return documentoRequeridoService.getById(id);
	}
}
