package mx.gob.tabasco.sa.anuencia.service;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;

public interface FoliacionService {
  
	Long obtenerSecuencia(String tipoSecuencia);
	
	String obtenerFoliacion(String tipo);
	
	String obtenerFolioRespuesta(Anuencia anuencia);
}
