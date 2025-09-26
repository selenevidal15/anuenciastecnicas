package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ModuloServiceImpl;

@RestController
@RequestMapping("/api/modulo")
public class ModuloResorce {
	@Autowired
	ModuloServiceImpl moduloService;
	
	@GetMapping()
	public List<ModuloDto> getModulosAccion(@RequestParam(required = false, name = "codigo_rol") String codigo_rol){
		return moduloService.obtenerModulos(codigo_rol);
	}
}
