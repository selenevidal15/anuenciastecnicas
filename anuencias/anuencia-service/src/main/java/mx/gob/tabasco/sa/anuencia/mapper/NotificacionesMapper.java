package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionesDto;
import mx.gob.tabasco.sa.anuencia.data.model.Notificaciones;

public interface NotificacionesMapper {
	
	NotificacionesDto mapNotificacion(Notificaciones notificacion);
	
	List<NotificacionesDto> mapNotificaciones(List<Notificaciones> notificacion);

	Notificaciones populateNotificacion(NotificacionesDto notificacionDto);

}
