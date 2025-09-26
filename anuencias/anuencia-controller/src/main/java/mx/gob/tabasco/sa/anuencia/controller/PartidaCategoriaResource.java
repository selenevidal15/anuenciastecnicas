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

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaSubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.service.PartidaCategoriaService;

@RestController
@RequestMapping("/api/partidaCategoria")
public class PartidaCategoriaResource {
	@Autowired
	PartidaCategoriaService partidaCategoriaService;
	
	
	@GetMapping("/{id}")
	public List<PartidaSubCategoriaDto> list(@PathVariable("id") long id) {
		return partidaCategoriaService.list(id);
	}
	
	@PostMapping
	public PartidaSubCategoriaDto guardar(@RequestBody PartidaSubCategoriaDto categoriaDto) {
		return partidaCategoriaService.guardar(categoriaDto);
	}

	@PutMapping("/{id}")
	public PartidaSubCategoriaDto actualizar(@RequestBody PartidaSubCategoriaDto categoriaDto,
			@PathVariable("id") long id) {
		return partidaCategoriaService.actualizar(categoriaDto, id);
	}
	
	@DeleteMapping("/eliminarPartidaCategoria/{id_partida_subcategoria}")
	public void eliminarImagen(@PathVariable("id_partida_subcategoria") Long id_partida_subcategoria) throws Exception {
		
		partidaCategoriaService.eliminarPartidaCategoria(id_partida_subcategoria);
		
	}
	
//	@GetMapping("/{id}")
//	public PartidaCategoriaDto getById(@PathVariable("id") long id) {
//		return partidaCategoriaService.getById(id);
//	}
}
