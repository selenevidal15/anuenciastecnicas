package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.RolDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserGrant;
import mx.gob.tabasco.sa.anuencia.data.model.Permiso;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;
import mx.gob.tabasco.sa.anuencia.mapper.RolMapper;

@Component
public class RolMapperImpl implements RolMapper {

	public RolDto mapRol(Rol rol) {
		RolDto rolDto = new RolDto();
		BeanUtils.copyProperties(rol, rolDto);
		rolDto.setAsignadoUsuarios(!CollectionUtils.isEmpty(rol.getUsuarios()) ? Boolean.TRUE : Boolean.FALSE);

		return rolDto;
	}

	@Override
	public Rol populateRol(RolDto rolDto) {
		Rol rol = new Rol();
		BeanUtils.copyProperties(rolDto, rol);

		rol.setActivo(rolDto.getActivo() != null ? rolDto.getActivo() : Boolean.TRUE);
		rol.setFecharegistro(rolDto.getFecharegistro() != null ? rolDto.getFecharegistro() : new Date());

		return rol;
	}

	@Override
	public List<RolDto> mapRoles(Collection<Rol> listaRoles) {
		List<RolDto> listaRolesDto = new ArrayList<RolDto>();

		listaRolesDto.addAll(listaRoles.stream().map(rol -> {
			RolDto rolDto = this.mapRol(rol);

			return rolDto;
		}).collect(Collectors.toList()));

		return listaRolesDto;
	}

	@Override
	public List<UserGrant> mapPermisosUsuario(Collection<Permiso> listaPermisos) {
		List<UserGrant> grantList = new ArrayList<>();
		
		grantList.addAll(listaPermisos.stream().map(permiso -> {
			return this.mapPermiso(permiso);
		}).collect(Collectors.toList()));
		return grantList;
	}

	private UserGrant mapPermiso(Permiso permiso) {
		// TODO Auto-generated method stub
		UserGrant grant = new UserGrant();
		grant.setCodigoAccion(permiso.getAccion().getCodigo());
		grant.setCodigoModulo(permiso.getModulo().getCodigo());
		
		return grant;
	}

}
