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

import mx.gob.tabasco.sa.anuencia.data.dto.DocumentoDto;
import mx.gob.tabasco.sa.anuencia.service.impl.DocumentoServiceImpl;

@RestController
@RequestMapping("/api/documento")
public class DocumentoResource {

	@Autowired
	DocumentoServiceImpl documentoService;

	@PostMapping("/guardar")
	public DocumentoDto guadar(@RequestBody DocumentoDto documentoDto) {
		return documentoService.guardar(documentoDto);
	}

	@PutMapping("/actualizar/{id}")
	public DocumentoDto actualizar(@PathVariable("id") Long id, @RequestBody DocumentoDto documentoDto) {
		return documentoService.actualizar(id, documentoDto);
	}

	@PutMapping("/cambiarEstado/{id}")
	public DocumentoDto cambiarEstado(@PathVariable("id") Long id,
			@RequestParam(required = false, name = "estado") Boolean estado) {
		return documentoService.cambiarEstado(id, estado);
	}

	@GetMapping("/getById/{id}")
	public DocumentoDto getById(@PathVariable("id") Long id) {
		return documentoService.getById(id);
	}

	@GetMapping("/list")
	public List<DocumentoDto> list() {
		return documentoService.list();
	}
	
	@GetMapping("/listaActivos")
	public List<DocumentoDto> listaActivos() {
		return documentoService.listaActivos();
	}
}
