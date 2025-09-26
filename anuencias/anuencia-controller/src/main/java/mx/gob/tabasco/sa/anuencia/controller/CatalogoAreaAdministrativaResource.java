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

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoAreaAdministrativaServiceImpl;

@RestController
@RequestMapping("/api/catalogoAreaAdministrativa")
public class CatalogoAreaAdministrativaResource {

	@Autowired
	CatalogoAreaAdministrativaServiceImpl catalogoAreaAdministrativaServiceImpl;

	@PostMapping
	public CatalogoAreaAdministrativaDto guardar(
			@RequestBody CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto) {
		return catalogoAreaAdministrativaServiceImpl.guardar(catalogoAreaAdministrativaDto);
	}

	@PutMapping("/{id}")
	public CatalogoAreaAdministrativaDto actualizar(@PathVariable("id") Long id,
			@RequestBody CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto) {
		return catalogoAreaAdministrativaServiceImpl.actualizar(id, catalogoAreaAdministrativaDto);
	}

	@GetMapping
	public List<CatalogoAreaAdministrativaDto> list() {
		return catalogoAreaAdministrativaServiceImpl.list();
	}
	
	@GetMapping("/listAll")
	public List<CatalogoAreaAdministrativaDto> listAll() {
		return catalogoAreaAdministrativaServiceImpl.listAll();
	}

	@GetMapping("/{id}")
	public CatalogoAreaAdministrativaDto getById(@PathVariable("id") Long id) {
		return catalogoAreaAdministrativaServiceImpl.getById(id);
	}

	@PutMapping("/{id}/status")
	public CatalogoAreaAdministrativaDto actualizarEstatusAreaAdministrativa(@PathVariable("id") Long id,
			@RequestParam(required = false, name = "estado") Boolean estatus) {
		return catalogoAreaAdministrativaServiceImpl.cambiarEstado(id, estatus);
	}
	
	@GetMapping("/catAreaAdminByEntidad/{idEntidad}")
	public List<CatalogoAreaAdministrativaDto> listCatAreaAdmin(@PathVariable("idEntidad") long idEntidad) {
		return catalogoAreaAdministrativaServiceImpl.listCatAreaAdminPorEntidad(idEntidad);
	}

}
