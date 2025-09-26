package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionesDto;
import mx.gob.tabasco.sa.anuencia.data.model.Notificaciones;
import mx.gob.tabasco.sa.anuencia.mapper.NotificacionesMapper;

@Component
public class NotificacionesMapperImpl implements NotificacionesMapper{

	public NotificacionesDto mapNotificacion(Notificaciones notificacion) {
		NotificacionesDto notificacionDto = new NotificacionesDto();
		BeanUtils.copyProperties(notificacion,notificacionDto);
		return notificacionDto;		
	}
	
	
	public List<NotificacionesDto> mapNotificaciones(List<Notificaciones> notificaciones) {
		// TODO Auto-generated method stub
		List<NotificacionesDto> listanotificacioDto = new ArrayList<NotificacionesDto>();
		
		if(!notificaciones.isEmpty()) {
			listanotificacioDto.addAll(notificaciones.stream().map(notificacion -> {
				return this.mapNotificacion(notificacion);
			}).collect(Collectors.toList()));
		}
		
		return listanotificacioDto;
	}
	
	public Notificaciones populateNotificacion(NotificacionesDto notificacionDto){
		Notificaciones notificacion = new Notificaciones();
		BeanUtils.copyProperties(notificacionDto, notificacion);
		return notificacion;
	}
}
