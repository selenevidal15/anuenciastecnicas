package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.MunicipioDto;
import mx.gob.tabasco.sa.anuencia.service.impl.MunicipioServiceImpl;

@RestController
@RequestMapping("/api/municipio")
public class MunicipioResource {
	
	@Autowired
	MunicipioServiceImpl municipioServiceImpl;
	
	@GetMapping("/list")
	public List<MunicipioDto> list() {
		return municipioServiceImpl.list();
	}
	
	@GetMapping("/getByEntidadFederativa/{idEntidadFederativa}")
	public List<MunicipioDto> getByEntidadFederativa(@PathVariable("idEntidadFederativa") Long idEntidadFederativa) {
		return municipioServiceImpl.getByEntidadFederativa(idEntidadFederativa);
		
	}
	
	@GetMapping("/getById/{idMunicipio}")
	public MunicipioDto getById(@PathVariable("idMunicipio") Long idMunicipio) {
		return municipioServiceImpl.getById(idMunicipio);
	}

}
