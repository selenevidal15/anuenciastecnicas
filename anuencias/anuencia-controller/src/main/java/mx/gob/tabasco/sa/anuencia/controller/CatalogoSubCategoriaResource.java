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

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.service.CatalogoImagenesService;
import mx.gob.tabasco.sa.anuencia.service.CatalogoSubCategoriaService;

@RestController
@RequestMapping("/api/catalogoSubCategoria")
public class CatalogoSubCategoriaResource {
	@Autowired
	CatalogoSubCategoriaService catalogoSubCategoriaService;
	
	@Autowired
	CatalogoImagenesService catalogoImagenesService;

	@PostMapping
	public SubCategoriaDto guardar(@RequestBody SubCategoriaDto subCategoriaDto) {
		return catalogoSubCategoriaService.guardar(subCategoriaDto);
	}

	@PutMapping("/{id}")
	public SubCategoriaDto actualizar(@RequestBody SubCategoriaDto subCategoriaDto, @PathVariable("id") long id) {
		return catalogoSubCategoriaService.actualizar(subCategoriaDto, id);
	}

//	@GetMapping("/{id}")
//	public SubCategoriaDto getById(@PathVariable("id") long id) {
//		return catalogoSubCategoriaService.getById(id);
//	}

	@GetMapping("/{id}")
	public List<SubCategoriaDto> list(@PathVariable("id") long idCategoria) {
		return catalogoSubCategoriaService.listByCategoria(idCategoria);
	}
	
	@GetMapping()
	public List<SubCategoriaDto> listByActivo() {
		return catalogoSubCategoriaService.listByActivo();
	}
	
	@DeleteMapping("/eliminarImagen/{id_subcategoria}")
	public SubCategoriaDto eliminarImagen(@PathVariable("id_subcategoria") Long id_subcategoria) throws Exception {
		
		SubCategoriaDto subCategoriaDto = catalogoSubCategoriaService.getById(id_subcategoria);
		
		SubCategoriaDto subCategoriaDtoDelete = catalogoSubCategoriaService.eliminarImagen(id_subcategoria);
		
		if (subCategoriaDto.getImagen() != null) {
			
			catalogoImagenesService.eliminarImagen(subCategoriaDto.getImagen().getId());
			
		}
		
		return subCategoriaDtoDelete;
	}
}
