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

import mx.gob.tabasco.sa.anuencia.data.dto.CategoriaDto;
import mx.gob.tabasco.sa.anuencia.service.CatalogoImagenesService;
import mx.gob.tabasco.sa.anuencia.service.CategoriaService;

@RestController
@RequestMapping("/api/catalogoCategoria")
public class CategoriaResource {
	@Autowired
	CategoriaService categoriaService;
	
	@Autowired
	CatalogoImagenesService catalogoImagenesService;
	
	@GetMapping()
	public List<CategoriaDto> list() {
		return categoriaService.list();
	}
	
	@PostMapping
	public CategoriaDto guardar(@RequestBody CategoriaDto categoriaDto) {
		return categoriaService.guardar(categoriaDto);
	}

	@PutMapping("/{id}")
	public CategoriaDto actualizar(@RequestBody CategoriaDto categoriaDto,
			@PathVariable("id") long id) {
		return categoriaService.actualizar(categoriaDto, id);
	}
	
	@GetMapping("/{id}")
	public CategoriaDto getById(@PathVariable("id") long id) {
		return categoriaService.getById(id);
	}
	
	@DeleteMapping("/eliminarImagen/{id_categoria}")
	public CategoriaDto eliminarImagen(@PathVariable("id_categoria") Long id_categoria) throws Exception {
		
		CategoriaDto categoriaDto = categoriaService.getById(id_categoria);
		
		CategoriaDto categoriaDtoDelete = categoriaService.eliminarImagen(id_categoria);
		
		if (categoriaDto.getImagenDto() != null) {
			
			catalogoImagenesService.eliminarImagen(categoriaDto.getImagenDto().getId());
			
		}
		
		return categoriaDtoDelete;
	}
}
