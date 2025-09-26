package mx.gob.tabasco.sa.anuencia.mapper.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.PeriodoAdministracionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.model.PeriodoAdministracion;
import mx.gob.tabasco.sa.anuencia.mapper.PeriodoAdministracionMapper;

@Component
public class PeriodoAdministracionMapperImpl implements PeriodoAdministracionMapper{

	@Override
	public PeriodoAdministracionDto mapPeriodoAdministracion(PeriodoAdministracion periodoAdministracion) {
		PeriodoAdministracionDto periodoAdministracionDto = new PeriodoAdministracionDto();
		UserDto usuarioDto = new UserDto();
		usuarioDto.setId(periodoAdministracion.getDirectorGeneral().getId());
		usuarioDto.setNombreUsuario(periodoAdministracion.getDirectorGeneral().getNombreUsuario());
		usuarioDto.setUsuario(periodoAdministracion.getDirectorGeneral().getUsuario());
		
		BeanUtils.copyProperties(periodoAdministracion, periodoAdministracionDto);
		
		periodoAdministracionDto.setUsuarioDto(usuarioDto);
		
		if(periodoAdministracion.getLogotipoEntidad()!= null) {
			periodoAdministracionDto.setNombreLogotipoEntidad(periodoAdministracion.getLogotipoEntidad().getNombre());
		}
		
		if(periodoAdministracion.getLogotipoEstado()!= null) {
			periodoAdministracionDto.setNombreLogotipoEstado(periodoAdministracion.getLogotipoEstado().getNombre());
		}
		
		if(periodoAdministracion.getImagenFooter()!= null) {
			periodoAdministracionDto.setNombreImagenFooter(periodoAdministracion.getImagenFooter().getNombre());
		}
		
		if(periodoAdministracion.getImagenHeader()!= null) {
			periodoAdministracionDto.setNombreImagenHeader(periodoAdministracion.getImagenHeader().getNombre());
		}
		
		if(periodoAdministracion.getImagenLogin()!= null) {
			periodoAdministracionDto.setNombreImagenLogin(periodoAdministracion.getImagenLogin().getNombre());
		}
		
		return periodoAdministracionDto;
	}
}
