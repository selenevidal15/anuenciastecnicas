package mx.gob.tabasco.sa.anuencia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ProcesoServiceImpl;

@RestController
@RequestMapping("/api/proceso")
public class ProcesoResource {
	@Autowired
	ProcesoServiceImpl procesoService;

	@PostMapping()
	public ProcesoDto crearProceso(@RequestBody ProcesoDto procesoDto) {
		return procesoService.crear(procesoDto);
	}

	@PutMapping("/realizarActividad")
	public ProcesoDto realizarActividad(@RequestBody ProcesoNodoDto procesoNodoDto,
			@RequestParam("codigoUsuario") String codigoUsuario) {
		return procesoService.realizarActividad(procesoNodoDto, codigoUsuario);
	}
	
	@PutMapping("/validarCompuertaExclusiva")
	public ProcesoDto validarCompuertaExclusiva(@RequestBody ProcesoNodoDto procesoNodoDto,
			@RequestParam("codigoValidar") String codigoValidar, @RequestParam("codigoUsuario") String codigoUsuario) {
		return procesoService.validarCompuertaExclusiva(procesoNodoDto, codigoValidar, codigoUsuario);
	}
	
	@PutMapping("/validarCompuertaEvento")
	public ProcesoDto validarCompuertaEvento(@RequestBody ProcesoNodoDto compuerta,
			@RequestParam("codigoEvento") String codigoEvento, @RequestParam("codigoUsuario") String codigoUsuario) {
		return procesoService.validarCompuertaBasadaEvento(compuerta, codigoEvento, codigoUsuario);
	}
	
	@PutMapping("/creaProcesoNodoDesvalida")
	public ProcesoDto creaProcesoNodoDesvalida(@RequestBody ProcesoDto procesoDto, 
			@RequestParam("observacion") String observacion, 
			@RequestParam("codigoUsuario") String codigoUsuario) {
		return procesoService.crearProcesoNodoDesvalida(procesoDto, observacion, codigoUsuario);
	}
}
