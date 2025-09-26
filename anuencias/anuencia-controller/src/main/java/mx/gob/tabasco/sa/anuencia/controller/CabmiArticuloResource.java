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

import mx.gob.tabasco.sa.anuencia.data.dto.CabmiArticuloDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CabmiArticuloServiceImpl;

@RestController
@RequestMapping("/api/cabmiArticulo")
public class CabmiArticuloResource {
	
	@Autowired
	CabmiArticuloServiceImpl cabmiArticuloServiceImpl;
	
	@GetMapping("/{id}")
	public List<CabmiArticuloDto> list(@PathVariable("id") Long id) {
		return cabmiArticuloServiceImpl.listaByCabmi(id);
	}
	
	@PostMapping()
	public CabmiArticuloDto guadar(@RequestBody CabmiArticuloDto cabmiArticuloDto) {
		return cabmiArticuloServiceImpl.guardar(cabmiArticuloDto);
	}
	
	@PutMapping("/{id}")
	public CabmiArticuloDto actualizar(@PathVariable("id") Long id,
			@RequestBody CabmiArticuloDto proyectoPartidaDto) {
		return cabmiArticuloServiceImpl.actualizar(proyectoPartidaDto,id);
	}

}
