package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.CatRolAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoRolAreaAdministrativaServiceImpl;

@RestController
@RequestMapping("/api/catalogoRolAreaAdministrativa")
public class CatalogoRolAreaAdministrativaResource {
	
	@Autowired
	CatalogoRolAreaAdministrativaServiceImpl catalogoRolAreaServiceImpl;


	@GetMapping()
	public List<CatRolAreaAdministrativaDto> list() {
		return catalogoRolAreaServiceImpl.list();
	}
	
}
