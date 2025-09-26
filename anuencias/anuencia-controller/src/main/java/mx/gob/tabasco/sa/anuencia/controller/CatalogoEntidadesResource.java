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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoEntidadServiceImpl;

@RestController
@RequestMapping("/api/catalogoEntidades")
public class CatalogoEntidadesResource {
	@Autowired
	CatalogoEntidadServiceImpl catalogoEntidadServiceImpl;

	@PostMapping
	public CatalogoEntidadesDto guardar(@RequestBody CatalogoEntidadesDto catEntDto) {
		return catalogoEntidadServiceImpl.guardar(catEntDto);
	}

	@PutMapping("/{id}")
	public CatalogoEntidadesDto actualizar(@RequestBody CatalogoEntidadesDto catEntDto, @PathVariable("id") long id) {
		return catalogoEntidadServiceImpl.actualizar(catEntDto, id);
	}

	@GetMapping()
	public List<CatalogoEntidadesDto> list() {
		return catalogoEntidadServiceImpl.list();
	}
	
	@GetMapping("/listAll")
	public List<CatalogoEntidadesDto> listAll() {
		return catalogoEntidadServiceImpl.listAll();
	}

	@GetMapping("/{id}")
	public CatalogoEntidadesDto getById(@PathVariable("id") Long id) {
		return catalogoEntidadServiceImpl.getById(id);
	}

	@PutMapping("/cambiarEstado/{idEntidad}")
	public CatalogoEntidadesDto cambiarEstadoEntidad(@PathVariable("idEntidad") Long idEntidad,
			@RequestParam(required = false, name = "estado") Boolean estado) {
		return catalogoEntidadServiceImpl.cambiarEstado(idEntidad, estado);

	}
	
	@DeleteMapping("/eliminarImagen/{id_entidad}")
	public CatalogoEntidadesDto eliminarImagen(@PathVariable("id_entidad") Long id_entidad) throws Exception {
		
		//CatalogoEntidadesDto catalogoEntidadesDto = categoriaService.getById(id_categoria);
		
		CatalogoEntidadesDto catalogoEntidadesDtoDelete = catalogoEntidadServiceImpl.eliminarImagen(id_entidad);
		
		//if (categoriaDto.getImagenDto() != null) {
			
	//		catalogoImagenesService.eliminarImagen(categoriaDto.getImagenDto().getId());
			
		//}
		
		return catalogoEntidadesDtoDelete;
	}
	
}
