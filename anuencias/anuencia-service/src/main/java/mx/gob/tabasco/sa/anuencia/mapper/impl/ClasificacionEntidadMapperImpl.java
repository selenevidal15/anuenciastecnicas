package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.ClasificacionEntidadDto;
import mx.gob.tabasco.sa.anuencia.data.model.ClasificacionEntidad;
import mx.gob.tabasco.sa.anuencia.mapper.ClasificacionEntidadMaper;

@Component
public class ClasificacionEntidadMapperImpl implements ClasificacionEntidadMaper{

	@Override
	public ClasificacionEntidadDto mapClasificacionEntidad(ClasificacionEntidad clasificacionEntidad) {		
		ClasificacionEntidadDto clasificacionEntidadDto = new ClasificacionEntidadDto();		
		BeanUtils.copyProperties(clasificacionEntidad, clasificacionEntidadDto);		
		return clasificacionEntidadDto;
	}

	@Override
	public List<ClasificacionEntidadDto> mapListaClasificacionEntidad(
			Collection<ClasificacionEntidad> listaClasificacionEntidad) {
		List<ClasificacionEntidadDto> listaTipoEntidadDto = new ArrayList<ClasificacionEntidadDto>();

		listaTipoEntidadDto.addAll(listaClasificacionEntidad.stream().map(clasifEntidad -> {
			return this.mapClasificacionEntidad(clasifEntidad);
		}).collect(Collectors.toList()));
		
		return listaTipoEntidadDto;
	}

}
