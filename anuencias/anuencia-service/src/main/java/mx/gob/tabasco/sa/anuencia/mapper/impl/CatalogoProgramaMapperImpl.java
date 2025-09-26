package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoProgramaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPrograma;
import mx.gob.tabasco.sa.anuencia.mapper.CatalogoProgramaMapper;

@Component
public class CatalogoProgramaMapperImpl implements CatalogoProgramaMapper {

	@Override
	public List<CatalogoProgramaDto> mapProgramas(Collection<CatalogoPrograma> programas) {
		// TODO Auto-generated method stub
		List<CatalogoProgramaDto> listaProprogramas = new ArrayList<>();

		listaProprogramas.addAll(programas.stream().map(programa -> {
			return this.mapProyecto(programa);
		}).collect(Collectors.toList()));

		return listaProprogramas;
	}

	@Override
	public CatalogoProgramaDto mapProyecto(CatalogoPrograma programa) {
		// TODO Auto-generated method stub
		CatalogoProgramaDto programaDto = new CatalogoProgramaDto();

		BeanUtils.copyProperties(programa, programaDto);
		return programaDto;
	}

}
