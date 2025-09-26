package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaConCopia;
import mx.gob.tabasco.sa.anuencia.mapper.AnuenciaConCopiaMapper;

@Component
public class AnuenciaConCopiaMapperImpl implements AnuenciaConCopiaMapper {

	@Override
	public AnuenciaConCopiaDto map(AnuenciaConCopia anuenciaConcopia) {
		// TODO Auto-generated method stub
		AnuenciaConCopiaDto anuenciaConCopiaDto = new AnuenciaConCopiaDto();
		BeanUtils.copyProperties(anuenciaConcopia, anuenciaConCopiaDto);
		anuenciaConCopiaDto.setIdAnuencia(anuenciaConcopia.getAnuencia().getId());

		return anuenciaConCopiaDto;
	}

	@Override
	public AnuenciaConCopia populate(AnuenciaConCopiaDto anuenciaConcopiaDto, Anuencia anuencia) {
		// TODO Auto-generated method stub
		AnuenciaConCopia anuenciaConCopia = new AnuenciaConCopia();
		BeanUtils.copyProperties(anuenciaConcopiaDto, anuenciaConCopia);
		anuenciaConCopia.setAnuencia(anuencia);

		return anuenciaConCopia;
	}

	@Override
	public List<AnuenciaConCopiaDto> mapList(Collection<AnuenciaConCopia> anuenciaConcopiaList) {
		// TODO Auto-generated method stub

		List<AnuenciaConCopiaDto> listaResponse = new ArrayList<AnuenciaConCopiaDto>();
		
		listaResponse.addAll(anuenciaConcopiaList.stream().map(item -> {
			return this.map(item);
		}).collect(Collectors.toList()));
		
		return listaResponse;
	}

}
