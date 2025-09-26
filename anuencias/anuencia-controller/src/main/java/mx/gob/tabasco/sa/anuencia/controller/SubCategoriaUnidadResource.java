package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaUnidadDto;
import mx.gob.tabasco.sa.anuencia.service.SubCategoriaUnidadService;

@RestController
@RequestMapping("/api/subCategoriaUnidad")
public class SubCategoriaUnidadResource {
	
	@Autowired
	SubCategoriaUnidadService subCategoriaUnidadService;	
	
	@GetMapping("/{id}")
	public List<SubCategoriaUnidadDto> list(@PathVariable("id") long id) {
		return subCategoriaUnidadService.list(id);
	}
	
	@GetMapping("/unidadesBySubCategoria/{idSubCategoria}")
	public List<SubCategoriaUnidadDto> listBySubCategoriaAndActivo(@PathVariable("idSubCategoria") long idSubCategoria) {
		return subCategoriaUnidadService.listBySubCategoriaAndActivo2(idSubCategoria);
	}
	
	@PostMapping
	public SubCategoriaUnidadDto guardar(@RequestBody SubCategoriaUnidadDto subcategoriaUnidadDto) {		
		return subCategoriaUnidadService.guardar(subcategoriaUnidadDto);		
	}
	
	@PutMapping("/{id}")
	public SubCategoriaUnidadDto actualizar(@RequestBody SubCategoriaUnidadDto subcategoriaUnidadDto, @PathVariable("id") long id) {
		return subCategoriaUnidadService.actualizar(subcategoriaUnidadDto,id);
	}
	
	@DeleteMapping("/eliminarUnidadSubCategoria/{id_unidad_subcategoria}")
	public void eliminarUnidad(@PathVariable("id_unidad_subcategoria") Long id_unidad_subcategoria ) throws Exception {
		subCategoriaUnidadService.eliminarUnidadSubCategoria(id_unidad_subcategoria);
	}
}
