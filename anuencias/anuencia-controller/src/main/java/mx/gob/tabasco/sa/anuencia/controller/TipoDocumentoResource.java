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

import mx.gob.tabasco.sa.anuencia.data.dto.TipoDocumentoDto;
import mx.gob.tabasco.sa.anuencia.service.CatalogoImagenesService;
import mx.gob.tabasco.sa.anuencia.service.impl.TipoDocumentoServiceImpl;

@RestController
@RequestMapping("/api/tipoDocumento")
public class TipoDocumentoResource {

	@Autowired
	TipoDocumentoServiceImpl tipoDocumentoService;
	
	@Autowired
	CatalogoImagenesService catalogoImagenesService;

	@PostMapping()
	public TipoDocumentoDto guardar(@RequestBody TipoDocumentoDto tipoDocumentoDto) {
		return tipoDocumentoService.guardar(tipoDocumentoDto);
	}

	@PutMapping("/{id}")
	public TipoDocumentoDto actualizar(@PathVariable("id") Long id, @RequestBody TipoDocumentoDto tipoDocumentoDto) {
		return tipoDocumentoService.actualizar(id, tipoDocumentoDto);
	}
	
	@GetMapping("/{id}")
	public TipoDocumentoDto getById(@PathVariable("id") Long id) {
		return tipoDocumentoService.getById(id);
	}

	@GetMapping()
	public List<TipoDocumentoDto> list() {
		return tipoDocumentoService.list();
	}
	
	@GetMapping("/listAll")
	public List<TipoDocumentoDto> listAll() {
		return tipoDocumentoService.listAll();
	}
	
	@DeleteMapping("/eliminarImagen/{id_tipo_documento}")
	public TipoDocumentoDto eliminarImagen(@PathVariable("id_tipo_documento") Long id_tipo_documento) throws Exception {
		
		TipoDocumentoDto tipoDocumentoDto = tipoDocumentoService.getById(id_tipo_documento);
		
		TipoDocumentoDto tipoDocumentoDtoDelete = tipoDocumentoService.eliminarImagen(id_tipo_documento);
		
		if (tipoDocumentoDto.getImagen() != null) {
			
			catalogoImagenesService.eliminarImagen(tipoDocumentoDto.getImagen().getId());
			
		}
		
		return tipoDocumentoDtoDelete;
	}
	
}
