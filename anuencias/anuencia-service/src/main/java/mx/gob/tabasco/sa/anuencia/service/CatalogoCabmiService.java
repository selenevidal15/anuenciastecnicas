package mx.gob.tabasco.sa.anuencia.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoCabmiDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;

public interface CatalogoCabmiService {

	List<CatalogoCabmiDto> listByPartida(Long idPartida);
	
	List<CatalogoCabmiDto> list();
	
	CatalogoCabmiDto guardar(CatalogoCabmiDto cabmi);

	CatalogoCabmiDto cambiarEstado(Long id, Boolean estado);

	Map<String, Object> mergeCabmi(List<LinkedHashMap<String, String>> lstCabmi);	
	
}
