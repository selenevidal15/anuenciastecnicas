package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoTipoFirmaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoTipoFirma;
import mx.gob.tabasco.sa.anuencia.mapper.CatalogoTipoFirmaMapper;

@Component
public class CatalogoTipoFirmaMapperImpl implements CatalogoTipoFirmaMapper {
	
	@Override
	public CatalogoTipoFirmaDto mapCatalogoTipoFirma(CatalogoTipoFirma catalogoTipoFirma) {
		CatalogoTipoFirmaDto catalogoTipoFirmaDto = new CatalogoTipoFirmaDto();
		BeanUtils.copyProperties(catalogoTipoFirma, catalogoTipoFirmaDto);
		return catalogoTipoFirmaDto;
	}
	
	@Override
	public List<CatalogoTipoFirmaDto> mapCatalogoTiposFirmas(Collection<CatalogoTipoFirma> listaConsulta) {
		List<CatalogoTipoFirmaDto> listaRespuesta = new ArrayList<CatalogoTipoFirmaDto>();
		
		if (!listaConsulta.isEmpty()) {
			listaRespuesta.addAll(listaConsulta.stream().map(tipoFirma -> {
				CatalogoTipoFirmaDto catalogoTipoFirmaDto = new CatalogoTipoFirmaDto();
				BeanUtils.copyProperties(tipoFirma, catalogoTipoFirmaDto);
				
				return catalogoTipoFirmaDto;
			}).collect(Collectors.toList()));
		}
		
		return listaRespuesta;
	}
	
}
