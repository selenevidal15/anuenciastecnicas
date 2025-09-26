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
import mx.gob.tabasco.sa.anuencia.data.dto.CatProveedoresDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ProveedorServiceImpl;

@RestController
@RequestMapping("/api/proveedor/")
public class ProveedorResource {
	@Autowired
	ProveedorServiceImpl proveedorService;
	
	
	@PostMapping
	public CatProveedoresDto guardar(@RequestBody CatProveedoresDto proveedorDto) {
		return proveedorService.guardar(proveedorDto);
	}
	
	@PutMapping("/{id}")
	public CatProveedoresDto actualizar(@RequestBody CatProveedoresDto proveedorDto, @PathVariable("id") long id) {
		return proveedorService.actualizar(proveedorDto, id);
		
	}
	
	@GetMapping()
	public List<CatProveedoresDto>list() {
		return proveedorService.list();
	}	
	
	@GetMapping("/{id}")
	public CatProveedoresDto getById(@PathVariable("id") long id) {
		return proveedorService.getById(id);
	}
	
	@GetMapping("/search")
	public List<CatProveedoresDto> search(
			@RequestParam(required = false, name = "textoBuscar") String textoBuscar) {
		return proveedorService.search(textoBuscar);
	}
}
