package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.service.impl.DominioValidoServiceImpl;
import mx.gob.tabasco.sa.anuencia.data.dto.DominioValidoDto;

@RestController
@RequestMapping("/api/dominioValido")
public class DominioValidoResource {
	
	@Autowired
	DominioValidoServiceImpl dominioValidoService;
	
	@GetMapping
	public List<DominioValidoDto>List(){
		return dominioValidoService.list();
	}
	
	@GetMapping("/dominio/{correo}")
	public List<DominioValidoDto> getByDominio(@PathVariable("correo") String correo){
		return dominioValidoService.getByDominio(correo);
		
	}

}
