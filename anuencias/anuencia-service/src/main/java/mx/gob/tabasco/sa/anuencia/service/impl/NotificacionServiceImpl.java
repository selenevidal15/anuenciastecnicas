package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.Notificacion;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.EstatusAnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.NotificacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.NotificacionMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.NotificacionService;

@Service
@Repository("notificacionServiceImpl")
@Transactional(readOnly = true)
public class NotificacionServiceImpl implements NotificacionService {

	private NotificacionMapperImpl notificacionMapperImpl = new NotificacionMapperImpl();

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private NotificacionRepository notificacionRepository;

	@Autowired
	private EstatusAnuenciaRepository estatusAnuenciaRepository;
	
	@Autowired
	private AnuenciaRepository anuenciaRepository;

	@Override
	@Transactional
	public NotificacionDto guardar(NotificacionDto notificacionDto) {

		User remitente = userRepository.findByUsuario(notificacionDto.getRemitente());
		User destinatario = userRepository.findByUsuario(notificacionDto.getDestinatario());
		Optional<EstatusAnuencia> estatusAnuencia = estatusAnuenciaRepository.findByCodigo(notificacionDto.getCodigoEstatusAnuencia());

		if(!estatusAnuencia.isPresent()) {
			throw new RuntimeException("No se encontró el estatus -> " + notificacionDto.getCodigoEstatusAnuencia());
		}
		
		Optional<Anuencia> anuencia = anuenciaRepository.findById(notificacionDto.getIdAnuencia());

		if(!anuencia.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia -> " + notificacionDto.getIdAnuencia());
		}
		
		Notificacion notificacion = notificacionMapperImpl.populate(notificacionDto, remitente, destinatario, estatusAnuencia.get(), anuencia.get());
		notificacionRepository.save(notificacion);

		NotificacionDto notiDtoResult = notificacionMapperImpl.map(notificacion);

		return notiDtoResult;
	}

	@Override
	@Transactional
	public NotificacionDto marcarLeido(NotificacionDto notificacionDto) {
		Optional<Notificacion> notificacion = notificacionRepository.findById(notificacionDto.getId());

		if (!notificacion.isPresent()) {
			throw new RuntimeException("No se encontró la notificacion -> " + notificacionDto.getId());
		}

		notificacion.get().setFechaLectura(new Date());
		Notificacion notificacionSave = notificacionRepository.save(notificacion.get());

		NotificacionDto notificacionDtoResult = notificacionMapperImpl.map(notificacionSave);

		return notificacionDtoResult;
	}

	@Override
	public List<NotificacionDto> findByDestinatario(String destinatario) {
		List<Notificacion> notificaciones = new ArrayList<Notificacion>();
		List<NotificacionDto> notificacionDtos = new ArrayList<>();

		User usuario = userRepository.findByUsuario(destinatario);
		notificaciones = notificacionRepository.findByDestinatarioAndFechaLecturaIsNull(usuario);

		if (!notificaciones.isEmpty()) {
			notificacionDtos.addAll(notificacionMapperImpl.mapList(notificaciones));
		}

		return notificacionDtos;
	}
	
	@Override
	public List<NotificacionDto> findByDestinatarioLastDate(String destinatario, Date ultima) {
		List<Notificacion> notificaciones = new ArrayList<Notificacion>();
		List<NotificacionDto> notificacionDtos = new ArrayList<>();

		User usuario = userRepository.findByUsuario(destinatario);
		notificaciones = notificacionRepository.findByDestinatarioAndFechaRegistroAfter(usuario, ultima);

		if (!notificaciones.isEmpty()) {
			notificacionDtos.addAll(notificacionMapperImpl.mapList(notificaciones));
		}

		return notificacionDtos;
	}

}
