package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CabmiArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoCabmiDto;

public interface CabmiArticuloService {
	
	List<CatalogoCabmiDto> listaByArticulo(Long idArticulo);
	
	List<CabmiArticuloDto> listaByCabmi(Long idCabmi);

	CabmiArticuloDto guardar(CabmiArticuloDto cabmiArticulo);

	CabmiArticuloDto actualizar(CabmiArticuloDto cabmiArticulo, Long id);

}
