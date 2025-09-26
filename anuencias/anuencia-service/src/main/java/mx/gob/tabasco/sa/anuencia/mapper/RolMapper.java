package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.RolDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserGrant;
import mx.gob.tabasco.sa.anuencia.data.model.Permiso;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;

public interface RolMapper {
	RolDto mapRol(Rol rol);

	Rol populateRol(RolDto rolDto);

	List<RolDto> mapRoles(Collection<Rol> listaRoles);

	List<UserGrant> mapPermisosUsuario(Collection<Permiso> listaPermisos);
}
