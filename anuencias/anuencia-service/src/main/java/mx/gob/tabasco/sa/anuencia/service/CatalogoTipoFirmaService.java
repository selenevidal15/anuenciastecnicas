package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoTipoFirmaDto;

public interface CatalogoTipoFirmaService {
	
	List<CatalogoTipoFirmaDto> obtenerCatalogoTiposFirmas();
	
	CatalogoTipoFirmaDto obtenerCatalogoTipoFirma(Long id);
	
}
