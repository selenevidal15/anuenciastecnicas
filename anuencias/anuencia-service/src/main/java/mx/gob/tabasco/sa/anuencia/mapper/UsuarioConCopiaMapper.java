package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioConCopia;

public interface UsuarioConCopiaMapper {
	UsuarioConCopiaDto map(UsuarioConCopia usuarioConcopia);

	List<UsuarioConCopiaDto> mapList(Collection<UsuarioConCopia> usuarioConcopiaList);

	UsuarioConCopia populate(UsuarioConCopiaDto usuarioConcopiaDto, User usuario);
}
