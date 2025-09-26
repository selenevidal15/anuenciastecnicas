package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioConCopia;
import mx.gob.tabasco.sa.anuencia.mapper.UsuarioConCopiaMapper;

@Component
public class UsuarioConCopiaMapperImpl implements UsuarioConCopiaMapper {

	@Override
	public UsuarioConCopiaDto map(UsuarioConCopia usuarioConcopia) {
		// TODO Auto-generated method stub
		UsuarioConCopiaDto usuarioConCopiaDto = new UsuarioConCopiaDto();
		BeanUtils.copyProperties(usuarioConcopia, usuarioConCopiaDto);
		usuarioConCopiaDto.setUsuario(usuarioConcopia.getUsuario().getUsuario());
		
		return usuarioConCopiaDto;
	}

	@Override
	public UsuarioConCopia populate(UsuarioConCopiaDto usuarioConcopiaDto, User usuario) {
		// TODO Auto-generated method stub
		UsuarioConCopia usuarioConCopia = new UsuarioConCopia();
		BeanUtils.copyProperties(usuarioConcopiaDto, usuarioConCopia);
		usuarioConCopia.setUsuario(usuario);
		
		return usuarioConCopia;
	}

	@Override
	public List<UsuarioConCopiaDto> mapList(Collection<UsuarioConCopia> usuarioConcopiaList) {
		// TODO Auto-generated method stub
		List<UsuarioConCopiaDto> listaResponse = new ArrayList<>();
		
		listaResponse.addAll(usuarioConcopiaList.stream().map(item -> {
			return this.map(item);
		}).collect(Collectors.toList()));
		
		return listaResponse;
	}

}
