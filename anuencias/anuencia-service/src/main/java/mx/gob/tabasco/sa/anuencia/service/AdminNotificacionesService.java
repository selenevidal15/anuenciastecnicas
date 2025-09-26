package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionesDto;

public interface AdminNotificacionesService {

	List<NotificacionesDto> list();
	
	NotificacionesDto guardar(NotificacionesDto notificacion);
	
    NotificacionesDto actualizar(NotificacionesDto notificacion,Long id);
    
    NotificacionesDto getById(Long id);
    
    List<NotificacionesDto> findByVigente();
}
