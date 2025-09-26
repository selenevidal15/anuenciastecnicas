package mx.gob.tabasco.sa.anuencia.mapper.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.EjercicioDto;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;
import mx.gob.tabasco.sa.anuencia.mapper.EjercicioMapper;

@Component
public class EjercicioMapperImpl implements EjercicioMapper{

	@Override
	public EjercicioDto mapEjercicio(Ejercicio ejercicio) {
		EjercicioDto ejercicioDto = new EjercicioDto();
		BeanUtils.copyProperties(ejercicio, ejercicioDto);
		
		return ejercicioDto;
	}
}
