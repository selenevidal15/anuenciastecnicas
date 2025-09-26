package mx.gob.tabasco.sa.anuencia.service;

import java.io.IOException;
import java.util.Map;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;
import net.sf.jasperreports.engine.JRException;

public interface ReporteService {
	
	public Map<String, String> getReporte(Long idModulo,Long idPlantillaDicVb, String esDetallado, boolean savePDF) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException;
	
	public Map<String, String> getReporteOficios(Long idAnuencia, Long idPlantilla, boolean savePDF) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException;
	
	public Map<String, String> getReporteOficiosEnAusencia(Long idAnuencia, Long idPlantilla) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException;

	Map<String, String> getReporteSolicitud(Long id_anuencia, Long idPlantilla, String esDetallado) throws JRException;
			
	public Map<String, String> getOficiosFirmados(Long idAnuencia)throws IOException;
	
	public Map<String, String> getOficioRespuestaCGMAIG(Long idAnuencia) throws  IOException;
	
	public Anuencia setDictamenPlantillaCompraContratacion(Anuencia anuenciaPreview, PlantillaDictamenVistoBueno plantilla);
	
	public String getCuerpoPlantillaSolicitudAquisicionContratacion(Anuencia anuencia, PlantillaSolicitud plantillaSolicitud);
}