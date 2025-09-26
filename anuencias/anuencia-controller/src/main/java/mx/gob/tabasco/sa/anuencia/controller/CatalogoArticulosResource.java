package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import mx.gob.tabasco.sa.anuencia.data.dto.ArticuloDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoArticuloServiceImpl;


@RestController
@RequestMapping("/api/articulo")
public class CatalogoArticulosResource {
	
	@Autowired
	CatalogoArticuloServiceImpl catalogoArticuloServiceImpl;
	
	@PostMapping
	public ArticuloDto guardar(@RequestBody ArticuloDto articulo) {
		return catalogoArticuloServiceImpl.guardar(articulo);
		
	} 

	@PutMapping("/{id}")
	public ArticuloDto actualizar(@RequestBody ArticuloDto articulo, @PathVariable("id") long id) {
		return catalogoArticuloServiceImpl.actualizar(articulo, id);		
	}
	
	@GetMapping("/listAll")
	public List<ArticuloDto> listAll() {
		return catalogoArticuloServiceImpl.listAll();
	}
	
	@GetMapping("/{id}")
	public ArticuloDto getById(@PathVariable("id") Long id) {		
		return catalogoArticuloServiceImpl.getById(id);
	}
	
	@PutMapping("/cambiarEstado/{idArticulo}")
	public ArticuloDto cambiarEstadoArticulo(@PathVariable("idArticulo") Long idArticulo,
			@RequestParam(required = false, name = "estado") Boolean estado) {
		return catalogoArticuloServiceImpl.cambiarEstado(idArticulo, estado);

	}
	
	@PostMapping("/subirArchivo")
	public  Map<String, Object> subirArchivo(@RequestParam(required = false, name = "archivo") MultipartFile archivo		
			) throws Exception {		
		return catalogoArticuloServiceImpl.guardarArchivo(archivo);
	}
	
}
