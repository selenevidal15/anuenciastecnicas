package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.EntidadFederativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.EntidadFederativa;
import mx.gob.tabasco.sa.anuencia.mapper.EntidadFederativaMapper;

@Component
public class EntidadFederativaMapperImpl implements EntidadFederativaMapper {

	@Override
	public EntidadFederativaDto mapEntidadFederativa(EntidadFederativa entidadFederativa) {
		
		EntidadFederativaDto entidadFederativaDto = new EntidadFederativaDto();
		
		BeanUtils.copyProperties(entidadFederativa, entidadFederativaDto);
		
		return entidadFederativaDto;
	}

	@Override
	public List<EntidadFederativaDto> mapEntidadesFederativas(List<EntidadFederativa> listaEntidadesFederativas) {
		
		List<EntidadFederativaDto> listaEntidadesFederativasDto = new ArrayList<EntidadFederativaDto>();
		
		listaEntidadesFederativasDto.addAll(listaEntidadesFederativas.stream().map(entidadFederativa -> {
			return this.mapEntidadFederativa(entidadFederativa);
		}).collect(Collectors.toList()));
		
		return listaEntidadesFederativasDto;
	}

}
