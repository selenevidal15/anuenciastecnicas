package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.Notificacion;
import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface NotificacionMapper {
	NotificacionDto map(Notificacion notificacion);
	
	List<NotificacionDto> mapList(List<Notificacion> notificacion);

	Notificacion populate(NotificacionDto notificacionDto, User remitente, User destinatario,
			EstatusAnuencia estatusAnuencia, Anuencia anuencia);
}
