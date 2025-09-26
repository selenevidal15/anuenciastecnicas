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

import mx.gob.tabasco.sa.anuencia.data.dto.SubtipoDocumentoDto;
import mx.gob.tabasco.sa.anuencia.service.CatalogoImagenesService;
import mx.gob.tabasco.sa.anuencia.service.impl.SubtipoDocumentoServiceImpl;

@RestController
@RequestMapping("/api/subtipoDocumento")
public class SubtipoDocumentoResource {

	@Autowired
	SubtipoDocumentoServiceImpl subtipoDocumentoService;
	
	@Autowired
	CatalogoImagenesService catalogoImagenesService;
	
	@PostMapping
	public SubtipoDocumentoDto guardar(@RequestBody SubtipoDocumentoDto subtipoDocumentoDto) {
		return subtipoDocumentoService.guardar(subtipoDocumentoDto);
	}
	
	@PutMapping("/{id}")
	public SubtipoDocumentoDto actualizar(@PathVariable("id") Long id, @RequestBody SubtipoDocumentoDto subtipoDocumentoDto) {
		return subtipoDocumentoService.actualizar(id, subtipoDocumentoDto);
	}
	
	@GetMapping
	public List<SubtipoDocumentoDto> list() {
		return subtipoDocumentoService.list();
	}
	
	@GetMapping("/listAll")
	public List<SubtipoDocumentoDto> listAll() {
		return subtipoDocumentoService.listAll();
	}
	
	@GetMapping("/{id}")
	public SubtipoDocumentoDto getById(@PathVariable("id") Long id) {
		return subtipoDocumentoService.getById(id);
	}
	
	@GetMapping("/getByTipoDocumento/{idTipoDocumento}")
	public List<SubtipoDocumentoDto> getByTipoDocumento(@PathVariable("idTipoDocumento") Long idTipoDocumento) {
		return subtipoDocumentoService.getByTipoDocumento(idTipoDocumento);
	}
	
	@DeleteMapping("/eliminarImagen/{id_tipoDocumento}")
	public SubtipoDocumentoDto eliminarImagen(@PathVariable("id_tipoDocumento") Long id_tipoDocumento) throws Exception {
		
		SubtipoDocumentoDto subtipoDocumentoDto = subtipoDocumentoService.getById(id_tipoDocumento);
		
		SubtipoDocumentoDto subtipoDocumentoDelete= subtipoDocumentoService.eliminarImagen(id_tipoDocumento);
		
		if (subtipoDocumentoDto.getImagen() != null) {
			
			catalogoImagenesService.eliminarImagen(subtipoDocumentoDto.getImagen().getId());
			
		}
		
		return subtipoDocumentoDelete;
	}
	
//	@PostMapping("/guardar")
//	public SubtipoDocumentoDto guardar(@RequestBody SubtipoDocumentoDto subtipoDocumentoDto) {
//		return subtipoDocumentoService.guardar(subtipoDocumentoDto);
//	}
//	
//	@PutMapping("/actualizar/{id}")
//	public SubtipoDocumentoDto actualizar(@PathVariable("id") Long id, @RequestBody SubtipoDocumentoDto subtipoDocumentoDto) {
//		return subtipoDocumentoService.actualizar(id, subtipoDocumentoDto);
//	}
//	
//	@GetMapping("getById/{id}")
//	public SubtipoDocumentoDto getById(@PathVariable("id") Long id) {
//		return subtipoDocumentoService.getById(id);
//	}
//
//	@GetMapping("/getByTipoDocumento/{idTipoDocumento}")
//	public List<SubtipoDocumentoDto> getByTipoDocumento(@PathVariable("idTipoDocumento") Long idTipoDocumento) {
//		return subtipoDocumentoService.getByTipoDocumento(idTipoDocumento);
//	}
//
//	@GetMapping("/list")
//	public List<SubtipoDocumentoDto> list() {
//		return subtipoDocumentoService.list();
//	}
	
}
