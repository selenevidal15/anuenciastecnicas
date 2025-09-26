package mx.gob.tabasco.sa.anuencia.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.service.impl.ReporteServiceImpl;
import net.sf.jasperreports.engine.JRException;

@RestController
@RequestMapping("/api/reporte/")
public class ReporteResource {

	@Autowired
	ReporteServiceImpl reporteServiceImpl;

    //dictamen
	@GetMapping(value = "pdf/{id_anuencia}", produces = "application/json")
	public Map<String, String> getReporte(@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam(required = false, name = "modulo") String modulo,
			@RequestParam(required = true, name = "esDetallado") String esDetallado) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException {
		
		return reporteServiceImpl.getReporte(id_anuencia,null,esDetallado,false);
	}
	
	@GetMapping(value = "oficio/{id_anuencia}", produces = "application/json")
	public Map<String, String> getReporte(@PathVariable("id_anuencia") long id_anuencia) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException, IOException {		
		  return reporteServiceImpl.getReporteOficios(id_anuencia,null,false);
	}	
		
	@GetMapping(value = "oficioEnAusencia/{id_anuencia}", produces = "application/json")
	public Map<String, String> getReporteEnAusencia(@PathVariable("id_anuencia") long id_anuencia) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException, IOException {	
		return reporteServiceImpl.getReporteOficiosEnAusencia(id_anuencia,null);
	}
	
    //solicitud
	@GetMapping(value = "solicitud/{id_anuencia}", produces = "application/json")
	public Map<String, String> getReporteSolicitud(@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam(required = true, name = "esDetallado")String esDetallado) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException {	
		return reporteServiceImpl.getReporteSolicitud(id_anuencia,null, esDetallado);
	}
		
	@GetMapping(value = "oficioFirmado/{id_anuencia}", produces = "application/json")
	public Map<String, String> getOficiosFirmados(@PathVariable("id_anuencia") long id_anuencia) throws IOException {	
		return reporteServiceImpl.getOficiosFirmados(id_anuencia);
	}
	
	@GetMapping(value = "oficioRespuestaCGMAIG/{id_anuencia}", produces = "application/json")
	public Map<String, String> getOficioRespuestaCGMAIG(@PathVariable("id_anuencia") long id_anuencia) throws IOException {	
		return reporteServiceImpl.getOficioRespuestaCGMAIG(id_anuencia);
	}
	
	@GetMapping(value = "oficioVistaPrevia/{id_plantilla}", produces = "application/json")
	public Map<String, String> getReporte(@PathVariable("id_plantilla") Long id_plantilla) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException, IOException {	
		return reporteServiceImpl.getReporteOficios(null,id_plantilla,false);
	}
	
	@GetMapping(value = "dictamen-Visto-Bueno-Previo/{id_plantilla}", produces = "application/json")
	public Map<String, String> getReportePrevieDictamenVb(@PathVariable("id_plantilla") Long id_plantilla) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException {	
		return reporteServiceImpl.getReporte(null,id_plantilla,null,false);
	}
	
	@GetMapping(value = "plantilla-solicitud/{id_plantilla}", produces = "application/json")
	public Map<String, String> getReporteSolicitudDictVb(@PathVariable("id_plantilla") Long id_plantilla) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException {	
		return reporteServiceImpl.getReporteSolicitud(null,id_plantilla,null);
	}
}
