package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaConCopiaServiceImpl;

@RestController
@RequestMapping("/api/anuenciaConCopia")
public class AnuenciaConCopiaResource {
	@Autowired
	AnuenciaConCopiaServiceImpl anuenciaConCopiaServiceImpl;

	@PostMapping
	public AnuenciaConCopiaDto guardar(@RequestBody AnuenciaConCopiaDto anuenciaConCopiaDto) {
		return anuenciaConCopiaServiceImpl.guardar(anuenciaConCopiaDto);
	}

	@GetMapping("/lista/{id_anuencia}")
	public List<AnuenciaConCopiaDto> list(@PathVariable("id_anuencia") Long idAnuencia) {
		return anuenciaConCopiaServiceImpl.listaByAnuencia(idAnuencia);
	}

}
