package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.EntidadFederativaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.EntidadFederativaServiceImpl;

@RestController
@RequestMapping("/api/entidadFederativa")
public class EntidadFederativaResource {
	
	@Autowired
	EntidadFederativaServiceImpl entidadFederativaServiceImpl;
	
	@GetMapping
	public List<EntidadFederativaDto> list() {
		return entidadFederativaServiceImpl.list();
	}
	
	@GetMapping("/getById/{idEntidadFederativa}")
	public EntidadFederativaDto getById(@PathVariable("idEntidadFederativa") Long idEntidadFederativa) {
		return entidadFederativaServiceImpl.getById(idEntidadFederativa);
	}

}
