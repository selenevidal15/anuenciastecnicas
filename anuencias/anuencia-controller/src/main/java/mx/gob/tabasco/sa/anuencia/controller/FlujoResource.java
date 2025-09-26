package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.FlujoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.NodoDto;
import mx.gob.tabasco.sa.anuencia.service.impl.FlujoServiceImpl;

@RestController
@RequestMapping("/api/flujo")
public class FlujoResource {
	@Autowired
	FlujoServiceImpl flujoService;

	@GetMapping("/getFirstActive")
	public FlujoDto getDefault() {
		return flujoService.getFirstActive();
	}
	
	@GetMapping("/getByCodigo")
	public FlujoDto getByCodigo(@RequestParam(required = true, name = "codigo") String codigo) {
		return flujoService.getByCodigo(codigo);
	}
	
	@GetMapping("/getEventosCompuerta")
	public List<NodoDto> getEventosCompuerta(@RequestParam(required = true, name = "compuerta") Long idCompuerta) {
		return flujoService.getEventosCompuerta(idCompuerta);
	}
}
