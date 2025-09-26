package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.UnidadMedidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.mapper.UnidadMedidaMapper;

@Component
public class UnidadMedidaMapperImpl implements UnidadMedidaMapper {

	@Override
	public UnidadMedidaDto mapUnidadMedida(CatalogoUnidadMedida unidadMedida) {
		// TODO Auto-generated method stub
		UnidadMedidaDto unidadMedidaDto = new UnidadMedidaDto();
		BeanUtils.copyProperties(unidadMedida, unidadMedidaDto);
		return unidadMedidaDto;
	}

	@Override
	public List<UnidadMedidaDto> mapUnidadesMedida(Collection<CatalogoUnidadMedida> unidadesMedida) {
		// TODO Auto-generated method stub
		List<UnidadMedidaDto> unidadesMedidadDto = new ArrayList<UnidadMedidaDto>();
		
		unidadesMedidadDto.addAll(unidadesMedida.stream().map(unidad -> {
			return this.mapUnidadMedida(unidad);
		}).collect(Collectors.toList()));
		
		return unidadesMedidadDto;
	}

	@Override
	public CatalogoUnidadMedida populateUnidadMedida(UnidadMedidaDto CatalogoUnidadMedida) {
		// TODO Auto-generated method stub
		CatalogoUnidadMedida unidadMedida = new CatalogoUnidadMedida();
		BeanUtils.copyProperties(CatalogoUnidadMedida, unidadMedida);
		return unidadMedida;
	}

}
