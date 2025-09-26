package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoCabmiDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.mapper.CatalogoCabmiMapper;

@Component
public class CatalogoCabmiMapperImpl implements CatalogoCabmiMapper{
	
	@Override
	public CatalogoCabmiDto mapCatalogoCabmi(CatalogoCabmis catalogoCabmi) {
		CatalogoCabmiDto catalogoCabmiDto = new CatalogoCabmiDto();
		
		BeanUtils.copyProperties(catalogoCabmi, catalogoCabmiDto);
		
		return catalogoCabmiDto;
	}
	
	@Override
	public List<CatalogoCabmiDto> mapCatalogosCabmi(Collection<CatalogoCabmis> catalogosCabmi) {		
		List<CatalogoCabmiDto> listaCabmiDto = new ArrayList<>();
		
		listaCabmiDto.addAll(catalogosCabmi.stream().map(cabmi -> {			
			   return this.mapCatalogoCabmi(cabmi);
		}).collect(Collectors.toList()));
		
		return listaCabmiDto;
	}
	
	@Override
	public CatalogoCabmis populateCatalogoCabmi(CatalogoCabmiDto cabmiDto, CatalogoPartidas partida) {
		CatalogoCabmis cabmi = new CatalogoCabmis(); 
		BeanUtils.copyProperties(cabmiDto, cabmi);				
		cabmi.setPartida(partida);
		return cabmi;
	}

}
