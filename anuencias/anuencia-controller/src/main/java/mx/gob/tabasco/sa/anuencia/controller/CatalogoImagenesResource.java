package mx.gob.tabasco.sa.anuencia.controller;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoImagenesDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoImagenesServiceImpl;

@Controller
@RestController
@RequestMapping("/api/catalogoImagenes")
public class CatalogoImagenesResource {
	
	@Autowired
	CatalogoImagenesServiceImpl catalogoImagenesServiceImpl;
	
	@PostMapping("/guardarImagen")
	public CatalogoImagenesDto guardarImagen(@RequestParam(required = false, name = "imagen") MultipartFile imagen,
			@RequestPart("modulo") String modulo,
			@RequestPart("catalogImagenes") String catalogoImagenesDto) throws Exception {
		
		return catalogoImagenesServiceImpl.guardarImagen(imagen, modulo, catalogoImagenesDto);
	}
	
	@PutMapping("/actualizarImagen")
	public CatalogoImagenesDto actualizarImagen(@RequestParam(required = false, name = "imagen") MultipartFile imagen,
			@RequestPart("catalogoImagenesDto") String catalogoImagenesDto,
			@RequestPart("isEntidad") String isEntidad) throws Exception {
		
		return catalogoImagenesServiceImpl.actualizarImagen(imagen, catalogoImagenesDto, Boolean.valueOf(isEntidad));
	}
	
	@DeleteMapping("/eliminarImagen/{id_catImagen}")
	public void eliminarImagen(@PathVariable("id_catImagen") Long id_catImagen) throws Exception {
		
		CatalogoImagenesDto catalogoImagenes = catalogoImagenesServiceImpl.getCatalogoImagenesById(id_catImagen);
		
		catalogoImagenesServiceImpl.eliminarImagenAdmin(id_catImagen);
		
		if (catalogoImagenes != null) {

			String nombreArchivoDelete = catalogoImagenes.getDescripcion();

			if (nombreArchivoDelete != null && nombreArchivoDelete.length() > 0) {
				Path rutaArchivo = Paths.get(catalogoImagenes.getRuta()).resolve(nombreArchivoDelete).toAbsolutePath();
				File archivo = rutaArchivo.toFile();
				if (archivo.exists() && archivo.canRead()) {
					archivo.delete();
				}
			}
			
		}
	}
	
	@GetMapping()
	public List<CatalogoImagenesDto> listCatalogoImagenes() {
		
		return catalogoImagenesServiceImpl.listCatalogoImagenes();
	}
	
	@GetMapping("{id_imagen}")
	public CatalogoImagenesDto getById(@PathVariable("id_imagen") Long id_imagen) throws Exception {
		
		return catalogoImagenesServiceImpl.getCatalogoImagenesById(id_imagen);
		
	}

}
