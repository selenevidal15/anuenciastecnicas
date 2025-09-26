package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion;
import mx.gob.tabasco.sa.anuencia.mapper.TipoObservacionMapper;

@Component
public class TipoObservacionMapperImpl implements TipoObservacionMapper {

	@Override
	public TipoObservacionDto mapTipoObservacion(TipoObservacion tipoObservacion) {
		TipoObservacionDto tipoDto = new TipoObservacionDto();

		BeanUtils.copyProperties(tipoObservacion, tipoDto);

		return tipoDto;
	}

	@Override
	public List<TipoObservacionDto> mapTipoObservaciones(Collection<TipoObservacion> listaTipoObservaciones) {
		List<TipoObservacionDto> listaTipoDto = new ArrayList<TipoObservacionDto>();

		listaTipoDto.addAll(listaTipoObservaciones.stream().map(tipo -> {
			TipoObservacionDto tipoDto = this.mapTipoObservacion(tipo);

			return tipoDto;
		}).collect(Collectors.toList()));

		return listaTipoDto;
	}
	
	@Override
	public TipoObservacion populateTipoObservacion(TipoObservacionDto tipoObservacionDto) {
		// TODO Auto-generated method stub
		TipoObservacion tipoObservacion = new TipoObservacion();
		BeanUtils.copyProperties(tipoObservacionDto, tipoObservacion);
		return tipoObservacion;
	}
}
