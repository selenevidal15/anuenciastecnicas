package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoTipoFirmaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoTipoFirmaServiceImpl;

@RestController
@RequestMapping("/api/tipoFirmante")
public class CatalogoTipoFirmaResource {
	
	@Autowired
	CatalogoTipoFirmaServiceImpl catalogoTipoFirmaServiceImpl;
	
	@GetMapping("/findAll")
	public List<CatalogoTipoFirmaDto> obtenerCatalogoTiposFirmas() {
		return catalogoTipoFirmaServiceImpl.obtenerCatalogoTiposFirmas();
	}
	
	@GetMapping("/findById/{id}")
	public CatalogoTipoFirmaDto obtenerCatalogoTipoFirma(@PathVariable("id") long id) {
		return catalogoTipoFirmaServiceImpl.obtenerCatalogoTipoFirma(id);
	}
}
