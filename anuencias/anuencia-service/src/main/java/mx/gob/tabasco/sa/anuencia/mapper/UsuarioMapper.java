package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;
import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface UsuarioMapper {
	UserDto mapUsuario(User usuario);

	List<UserDto> getListaUsuarios(Collection<User> usuarios);
	
	User populateUsuario(UserDto userDto, CatalogoAreaAdministrativa areaAdministrativa ,Collection<Rol> roles, Municipio municipio, CatalogoEntidades catalogoEntidades, CatalogoImagenes catalogoImagenes);
	
	UserDto getUsuarioByUsuario(User usuario);
}
