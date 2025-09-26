package mx.gob.tabasco.sa.anuencia.mapper.impl;

import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.PermisoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Permiso;
import mx.gob.tabasco.sa.anuencia.mapper.PermisoMapper;

@Component
public class PermisoMapperImpl implements PermisoMapper {

	@Override
	public PermisoDto mapPermiso(Permiso permiso) {
		PermisoDto permisoDto = new PermisoDto();
		permisoDto.setIdAccion(permiso.getAccion().getId());
		permisoDto.setIdModulo(permiso.getModulo().getId());
		permisoDto.setIdRol(permiso.getRol().getId());

		return permisoDto;
	}

}
