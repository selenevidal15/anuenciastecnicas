package mx.gob.tabasco.sa.anuencia.service;


import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;
import mx.gob.tabasco.sa.anuencia.data.dto.ArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulosMigracion;

public interface CatalogoArticuloService {
	
	ArticuloDto getById(Long id);

	List<ArticuloDto> listByPartida(Long idPartida);
	
	List<ArticuloDto> listByPartidaAndEbsOracle(Long idPartida, String ebsOracle);
		
	List<ArticuloDto> listAll();
	
	ArticuloDto cambiarEstado(Long id, Boolean estado);
	
	Map<String, Object>  guardarArchivo(MultipartFile archivo)
			throws Exception;

	void cargarTablaTemporal(CatalogoArticulosMigracion articuloMigracion);
	
	ArticuloDto guardar(ArticuloDto articulo);
	
	ArticuloDto actualizar(ArticuloDto articulo, Long id);

}
