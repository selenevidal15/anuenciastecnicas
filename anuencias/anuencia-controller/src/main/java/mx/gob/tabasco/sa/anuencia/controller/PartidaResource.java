package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.PartidaServiceImpl;

@RestController
@RequestMapping("/api/partida")
public class PartidaResource {
	@Autowired
	PartidaServiceImpl partidaServiceImpl;
	
	@PostMapping
	public PartidaDto guardar(@RequestBody PartidaDto partidaDto) {
		return partidaServiceImpl.guardar(partidaDto);
	}

	@PutMapping("/{id}")
	public PartidaDto actualizar(@RequestBody PartidaDto partidaDto,
			@PathVariable("id") long id) {
		return partidaServiceImpl.actualizar(partidaDto, id);
	}

	@GetMapping
	public List<PartidaDto> list() {
		return partidaServiceImpl.listPartida();
	}
	
	@GetMapping("/{id}")
	public PartidaDto getById(@PathVariable("id") long id) {
		return partidaServiceImpl.getById(id);
	}
	
	@GetMapping("/byCodigo/{codigo}")
	public PartidaDto getByCodigo(@PathVariable("codigo") String codigo) {
		return partidaServiceImpl.getByCodigo(codigo);
	}
	
	@GetMapping("/byCodigoList/{codigo}")
	public List<PartidaDto> getByCodigoList(@PathVariable("codigo") String codigo) {
		return partidaServiceImpl.getByCodigoList(codigo);
	}
	
}
