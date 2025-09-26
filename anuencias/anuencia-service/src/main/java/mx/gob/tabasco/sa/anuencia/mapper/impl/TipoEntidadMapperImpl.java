package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoEntidadDto;
import mx.gob.tabasco.sa.anuencia.data.model.TipoEntidad;
import mx.gob.tabasco.sa.anuencia.mapper.TipoEntidadMapper;

@Component
public class TipoEntidadMapperImpl implements TipoEntidadMapper{

	@Override
	public TipoEntidadDto mapTipoEntidad(TipoEntidad tipoEntidad) {
		TipoEntidadDto tipoEntidadDto = new TipoEntidadDto();
		
		BeanUtils.copyProperties(tipoEntidad, tipoEntidadDto);
		
		return tipoEntidadDto;
	}
	
	@Override
	public List<TipoEntidadDto> mapListaTiposEntidad(Collection<TipoEntidad> listaTipoEntidad) {
		List<TipoEntidadDto> listaTipoEntidadDto = new ArrayList<TipoEntidadDto>();

		listaTipoEntidadDto.addAll(listaTipoEntidad.stream().map(tipoEntidad -> {
			return this.mapTipoEntidad(tipoEntidad);
		}).collect(Collectors.toList()));
		
		return listaTipoEntidadDto;
	}

}
