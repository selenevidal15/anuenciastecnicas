package mx.gob.tabasco.sa.anuencia.mapper.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.AccionDto;
import mx.gob.tabasco.sa.anuencia.data.model.Accion;
import mx.gob.tabasco.sa.anuencia.mapper.AccionMapper;

@Component
public class AccionMapperImpl implements AccionMapper{

	@Override
	public AccionDto mapAccion(Accion accion) {
		AccionDto accionDto = new AccionDto();
		
		BeanUtils.copyProperties(accion, accionDto);
		
		return accionDto;
	}

}
