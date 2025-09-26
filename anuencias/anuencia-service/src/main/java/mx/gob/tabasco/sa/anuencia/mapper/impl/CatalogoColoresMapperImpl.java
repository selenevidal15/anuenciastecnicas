package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoColoresDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.mapper.CatalogoColoresMapper;

@Component
public class CatalogoColoresMapperImpl implements CatalogoColoresMapper {

	@Override
	public CatalogoColoresDto mapCatalogoColores(CatalogoColores catalogoColores) {
		
		CatalogoColoresDto catalogoColoresDto = new CatalogoColoresDto();
		
		BeanUtils.copyProperties(catalogoColores, catalogoColoresDto);
		
		return catalogoColoresDto;
	}

	@Override
	public CatalogoColores populateCatalogoColoreS(CatalogoColoresDto catalogoColoresDto) {
		
		CatalogoColores catalogoColores = new CatalogoColores();
		
		BeanUtils.copyProperties(catalogoColoresDto, catalogoColores);
		
		return catalogoColores;
	}

	@Override
	public List<CatalogoColoresDto> mapListaCatalogoColores(List<CatalogoColores> listaCatalogoColores) {
		
		List<CatalogoColoresDto> lista = new ArrayList<CatalogoColoresDto>();
		
		lista.addAll(listaCatalogoColores.stream().map(catalogoColores -> {
			return this.mapCatalogoColores(catalogoColores);
		}).collect(Collectors.toList()));
		
		return lista;
	}

}
