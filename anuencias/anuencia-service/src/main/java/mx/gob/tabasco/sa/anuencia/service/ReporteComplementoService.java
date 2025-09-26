package mx.gob.tabasco.sa.anuencia.service;

import java.util.Optional;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;

public interface ReporteComplementoService {
	void poblarDatosReportes(Long idAnuencia,String estatusAnuencia);
	
	void grabarConCopia(long idAnuencia, String usuario);
	
	public String getDictamenPlantillaCompraContratacion(Anuencia anuencia, PlantillaDictamenVistoBueno plantillaDictamenVistoBueno);
	
	public String getCuerpoPlantillaSolicitudAquisicionContratacion(Anuencia anuencia, PlantillaSolicitud plantillaSolicitud);
}
