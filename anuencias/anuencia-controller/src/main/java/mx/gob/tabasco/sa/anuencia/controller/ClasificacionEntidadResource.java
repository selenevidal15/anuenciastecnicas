package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.ClasificacionEntidadDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ClasificacionEntidadServiceImpl;

@RestController
@RequestMapping("/api/clasificacionEntidad")
public class ClasificacionEntidadResource {

	@Autowired
	ClasificacionEntidadServiceImpl clasificacionEntidadService;

	@GetMapping("/list")
	public List<ClasificacionEntidadDto> list() {
		return clasificacionEntidadService.list();
	}
}


