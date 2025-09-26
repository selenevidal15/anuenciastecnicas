package mx.gob.tabasco.sa.anuencia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.FoliacionDto;
import mx.gob.tabasco.sa.anuencia.service.impl.FoliacionServiceImpl;

@RestController
@RequestMapping("/api/foliacion")
public class FoliacionResource {
	@Autowired
	FoliacionServiceImpl foliacionServiceImpl;
		
	@GetMapping()
	public FoliacionDto getFoliacion(@RequestParam(required = false, name = "tipo_folio") String tipo_folio) {
		FoliacionDto foliacion = new FoliacionDto();
		foliacion.setTipo(tipo_folio);
		foliacion.setFoliacion(foliacionServiceImpl.obtenerFoliacion(tipo_folio));
		
		return foliacion;
	}
}
