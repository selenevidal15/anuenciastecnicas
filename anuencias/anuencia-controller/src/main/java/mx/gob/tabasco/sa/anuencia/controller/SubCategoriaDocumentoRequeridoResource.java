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

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoRequeridoDto;
import mx.gob.tabasco.sa.anuencia.service.impl.SubCategoriaDocumentoRequeridoServiceImpl;

@RestController
@RequestMapping("/api/subCategoriaDocumentoRequerido")
public class SubCategoriaDocumentoRequeridoResource {

	@Autowired
	SubCategoriaDocumentoRequeridoServiceImpl subCategoriaDocumentoRequeridoServiceImpl;

	@GetMapping()
	public List<SubCategoriaDocumentoRequeridoDto> list() {
		return subCategoriaDocumentoRequeridoServiceImpl.list();
	}

	@PostMapping()
	public SubCategoriaDocumentoRequeridoDto guardar(@RequestBody SubCategoriaDocumentoRequeridoDto categoriaDto) {
		return subCategoriaDocumentoRequeridoServiceImpl.guardar(categoriaDto);
	}

	@PutMapping("/{id}")
	public SubCategoriaDocumentoRequeridoDto actualizar(@RequestBody SubCategoriaDocumentoRequeridoDto categoriaDto,
			@PathVariable("id") long id) {
		return subCategoriaDocumentoRequeridoServiceImpl.actualizar(categoriaDto, id);
	}

	@GetMapping("/{id}")
	public SubCategoriaDocumentoRequeridoDto getById(@PathVariable("id") long id) {
		return subCategoriaDocumentoRequeridoServiceImpl.getById(id);
	}
}
