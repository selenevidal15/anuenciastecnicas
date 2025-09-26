package mx.gob.tabasco.sa.anuencia.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.ArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoCabmiDto;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoCabmiServiceImpl;


@RestController
@RequestMapping("/api/catalogoCabmi")
public class CatalogoCabmiResource {
	
	@Autowired
	CatalogoCabmiServiceImpl cabmiServiceImpl;

	@GetMapping()
	public List<CatalogoCabmiDto>list() {
		return cabmiServiceImpl.list();			
	}
	
	@PostMapping
	public CatalogoCabmiDto guardar(@RequestBody CatalogoCabmiDto cabmi) {
		return cabmiServiceImpl.guardar(cabmi);
		
	} 
	
	@PostMapping(path = "/merge")	
	public Map<String, Object> merge(@RequestBody List<LinkedHashMap<String, String>> lstCabmi) {
		
		return cabmiServiceImpl.mergeCabmi(lstCabmi);
	} 
	
	@PutMapping("/cambiarEstado/{idCabmi}")
	public CatalogoCabmiDto cambiarEstado(@PathVariable("idCabmi") Long idCabmi,
			@RequestParam(required = false, name = "estado") Boolean estado) {
		return cabmiServiceImpl.cambiarEstado(idCabmi, estado);

	}
	

	
}
