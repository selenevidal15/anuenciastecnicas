package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.RolDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.dto.RolDto;

public interface RolService {

	RolDto guardarRol(RolDetalleDto detalleDto);

	RolDto actualizarRol(RolDetalleDto detalleDto, Long id_rol);
	
	RolDto eliminarRol(Long id_rol);

	List<RolDto> obtenerRoles();

	RolDto getRol(Long id_rol);

	RolDto activaDesactivaRol(Long id_rol,Boolean estado_cambio);
}
