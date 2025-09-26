package mx.gob.tabasco.sa.anuencia.service;

import java.util.Date;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionDto;

public interface NotificacionService {

	NotificacionDto guardar(NotificacionDto notificacionDto);

	NotificacionDto marcarLeido(NotificacionDto notificacionDto);
	
	List<NotificacionDto> findByDestinatario(String destinatario);

	List<NotificacionDto> findByDestinatarioLastDate(String destinatario, Date ultima);
}
