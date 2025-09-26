package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionesDto;
import mx.gob.tabasco.sa.anuencia.data.model.Notificaciones;
import mx.gob.tabasco.sa.anuencia.data.repository.NotificacionesRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.NotificacionesMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.AdminNotificacionesService;

@Service
@Repository("adminNotificacionesServiceImpl")
@Transactional(readOnly = true)
public class AdminNotificacionesServiceImpl implements AdminNotificacionesService {
	
	@Autowired
	NotificacionesRepository notificacionesRepository;
	
	@Autowired
	NotificacionesMapperImpl notificacionesMapperImpl;
	
	@Override
	@Transactional(readOnly = false)
	public NotificacionesDto getById(Long id) {
		Optional<Notificaciones> notificacionConsulta = notificacionesRepository.findById(id);
		if(!notificacionConsulta.isPresent()) {
			throw new RuntimeException("La notificación con id :" + " " + id + " " + "no existe");
		}
		return this.notificacionesMapperImpl.mapNotificacion(notificacionConsulta.get());
	}
	
	@Override
	@Transactional(readOnly = false)
	public NotificacionesDto guardar(NotificacionesDto notificacion) {
		Notificaciones savenotificacion = notificacionesRepository.save(this.convertEntity(notificacion));
		return this.notificacionesMapperImpl.mapNotificacion(savenotificacion);
	}
	
	@Override
	@Transactional(readOnly = false)
	public NotificacionesDto actualizar(NotificacionesDto notificacion, Long id) {
		Notificaciones savenotificacion = notificacionesRepository.save(this.convertEntity(notificacion));
		return this.notificacionesMapperImpl.mapNotificacion(savenotificacion);
	}
	

	@Override
	public List<NotificacionesDto> list(){
		List<NotificacionesDto> listaResponse = new ArrayList<>();		
		List<Notificaciones> listaConsulta = notificacionesRepository.findAll();		
		if(!listaConsulta.isEmpty() ) {
			listaResponse = this.notificacionesMapperImpl.mapNotificaciones(listaConsulta);
		}
		
		return listaResponse;
	}
	
	@Override
	public List<NotificacionesDto> findByVigente(){		
		List<NotificacionesDto> notificacionesDtos = new ArrayList<NotificacionesDto>();
		List<Notificaciones> notificaciones = new ArrayList<Notificaciones>();

		notificaciones =  notificacionesRepository.findByFechaInicioLessThanAndFechaFinGreaterThanEqualAndActivo(new Date(), new Date(), Boolean.TRUE);//GreaterThan/LessThan
	   
		if (!notificaciones.isEmpty()) {
			notificacionesDtos.addAll(notificacionesMapperImpl.mapNotificaciones(notificaciones));
		}
		return notificacionesDtos;
	}
	
	@Transactional
	public Notificaciones convertEntity(NotificacionesDto notificacion){
		return this.notificacionesMapperImpl.populateNotificacion(notificacion);
	}
}
