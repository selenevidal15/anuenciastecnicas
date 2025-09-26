package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ValidadorDto;
import mx.gob.tabasco.sa.anuencia.data.model.Validador;
import mx.gob.tabasco.sa.anuencia.mapper.ValidadorMapper;

@Component
public class ValidadorMapperImpl implements ValidadorMapper{
	
	@Override
	public List<ValidadorDto> mapValidadores(Collection<Validador> listaConsulta) {
		List<ValidadorDto> listaRespuesta = new ArrayList<ValidadorDto>();
		
		if (!listaConsulta.isEmpty()) {
			listaRespuesta.addAll(listaConsulta.stream().map(validador -> {
				ValidadorDto validadorDto = new ValidadorDto();
				
				UserDto userDto = new UserDto();
				userDto.setId(validador.getUsuarioValidador().getId());
				userDto.setCorreoinstitucional(validador.getUsuarioValidador().getCorreoinstitucional());				
				userDto.setCorreoInstitucionalVerificado(validador.getUsuarioValidador().getCorreoInstitucionalVerificado());
				userDto.setCorreo(validador.getUsuarioValidador().getCorreo());
				userDto.setCorreoVerificado(validador.getUsuarioValidador().getCorreoVerificado());
				userDto.setNombreCompleto(validador.getUsuarioValidador().getNombreCompleto());
				userDto.setNombreUsuario(validador.getUsuarioValidador().getNombreUsuario());
				userDto.setApellidoPaterno(validador.getUsuarioValidador().getApellidoPaterno());
				userDto.setApellidoMaterno(validador.getUsuarioValidador().getApellidoMaterno());
				userDto.setCurp(validador.getUsuarioValidador().getCurp());
				userDto.setTelefonoVerificado(validador.getUsuarioValidador().getTelefonoVerificado());
				userDto.setTelefono(validador.getUsuarioValidador().getTelefono());
				
				BeanUtils.copyProperties(validador, validadorDto);
				
				validadorDto.setUsuario(userDto);				
				
				return validadorDto;
			}).collect(Collectors.toList()));
		}
		
		return listaRespuesta;
	}

}
