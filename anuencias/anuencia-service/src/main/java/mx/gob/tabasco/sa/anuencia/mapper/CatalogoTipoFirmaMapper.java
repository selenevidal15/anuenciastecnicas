package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoTipoFirmaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoTipoFirma;

public interface CatalogoTipoFirmaMapper {
	
	CatalogoTipoFirmaDto mapCatalogoTipoFirma(CatalogoTipoFirma catalogoTipoFirma);
	
	List<CatalogoTipoFirmaDto> mapCatalogoTiposFirmas(Collection<CatalogoTipoFirma> listaConsulta);
	
}
