package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.ValidadorDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ValidadorServiceImpl;

@RestController
@RequestMapping("/api/usuarioValidador")
public class ValidadorResource {
	
	@Autowired
	ValidadorServiceImpl validadorServiceImpl;
	
	@GetMapping("/findAll")
	public List<ValidadorDto> getUsuariosValidadores() {
		return validadorServiceImpl.obtenerUsuariosValidadores();
	}

}
