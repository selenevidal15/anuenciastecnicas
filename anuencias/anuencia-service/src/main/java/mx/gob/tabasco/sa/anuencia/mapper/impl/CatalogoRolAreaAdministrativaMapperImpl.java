package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.CatRolAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatRolAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.mapper.CatalogoRolAreaAdministrativaMapper;

public class CatalogoRolAreaAdministrativaMapperImpl implements CatalogoRolAreaAdministrativaMapper{
		
	@Override
	public CatRolAreaAdministrativaDto mapCatalogoRolAreaAdministrativa(CatRolAreaAdministrativa catalogoRolArea) {
		CatRolAreaAdministrativaDto catalogoRolAreaDto = new CatRolAreaAdministrativaDto();

		BeanUtils.copyProperties(catalogoRolArea, catalogoRolAreaDto);		

		return catalogoRolAreaDto;
	}
	
	@Override
	public List<CatRolAreaAdministrativaDto> mapListaCatalogoRolAreas(List<CatRolAreaAdministrativa> listaCatRolArea) {
		List<CatRolAreaAdministrativaDto> listaCatRolAreaDto = new ArrayList<>();

		if (!CollectionUtils.isEmpty(listaCatRolArea)) {
			listaCatRolAreaDto.addAll(listaCatRolArea.stream().map(catalogoRolArea -> {
				return this.mapCatalogoRolAreaAdministrativa(catalogoRolArea);
			}).collect(Collectors.toList()));
		}

		return listaCatRolAreaDto;
	}

}
