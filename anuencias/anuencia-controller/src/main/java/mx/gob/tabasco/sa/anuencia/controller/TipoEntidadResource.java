package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoEntidadDto;
import mx.gob.tabasco.sa.anuencia.service.impl.TipoEntidadServiceImpl;

@RestController
@RequestMapping("/api/tipoEntidad")
public class TipoEntidadResource {

	@Autowired
	TipoEntidadServiceImpl tipoEntidadService;

	@GetMapping("/list")
	public List<TipoEntidadDto> list() {
		return tipoEntidadService.list();
	}
}
