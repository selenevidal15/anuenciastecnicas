package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoObservacionDto;
import mx.gob.tabasco.sa.anuencia.service.impl.TipoObservacionServiceImpl;

@Controller
@RestController
@RequestMapping("/api/tipoObservacion")
public class TipoObservacionResource {
	@Autowired
	TipoObservacionServiceImpl tipoObservacionServiceImpl;
	
	@PostMapping
	public TipoObservacionDto guardar(@RequestBody TipoObservacionDto tipoObservacionDto) {
		return tipoObservacionServiceImpl.guardar(tipoObservacionDto);
	}

	@PutMapping("/{id}")
	public TipoObservacionDto actualizar(@RequestBody TipoObservacionDto tipoObservacionDto,
			@PathVariable("id") long id) {
		return tipoObservacionServiceImpl.actualizar(tipoObservacionDto, id);
	}
	
	@GetMapping("/{id}")
	public TipoObservacionDto getById(@PathVariable("id") long id) {
		return tipoObservacionServiceImpl.getById(id);
	}
	

	@GetMapping()
	public List<TipoObservacionDto> list() {	
		return tipoObservacionServiceImpl.list();
	}
	
	@GetMapping("/listAll")
	public List<TipoObservacionDto> listAll() {	
		return tipoObservacionServiceImpl.listAll();
	}
}
