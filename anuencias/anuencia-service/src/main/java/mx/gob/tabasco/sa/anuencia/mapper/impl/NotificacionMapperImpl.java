package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.Notificacion;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.mapper.NotificacionMapper;

@Component
public class NotificacionMapperImpl implements NotificacionMapper {

	@Override
	public NotificacionDto map(Notificacion notificacion) {
		NotificacionDto notificacionDto = new NotificacionDto();

		BeanUtils.copyProperties(notificacion, notificacionDto);
		notificacionDto.setDestinatario(notificacion.getDestinatario().getUsuario());
		notificacionDto.setRemitente(notificacion.getRemitente().getUsuario());
		notificacionDto.setCodigoEstatusAnuencia(notificacion.getEstatusAnuencia().getCodigo());
		notificacionDto.setFormatoSalidaEstatus(notificacion.getEstatusAnuencia().getFormatoSalida());
		notificacionDto.setIdAnuencia(notificacion.getAnuencia().getId());
		notificacionDto.setFolioInterno(notificacion.getAnuencia().getFolioInternoSolicitud());

		return notificacionDto;
	}

	@Override
	public Notificacion populate(NotificacionDto notificacionDto, User remitente, User destinatario, EstatusAnuencia estatusAnuencia, Anuencia anuencia) {
		Notificacion notificacion = new Notificacion();

		BeanUtils.copyProperties(notificacionDto, notificacion);
		notificacion.setDestinatario(destinatario);
		notificacion.setRemitente(remitente);
		notificacion.setEstatusAnuencia(estatusAnuencia);
		notificacion.setFechaRegistro(
				notificacionDto.getFechaRegistro() != null ? notificacionDto.getFechaRegistro() : new Date());
		notificacion.setAnuencia(anuencia);

		return notificacion;
	}

	@Override
	public List<NotificacionDto> mapList(List<Notificacion> notificaciones) {
		List<NotificacionDto> lista = new ArrayList<>();

		lista.addAll(notificaciones.stream().map(noti -> {
			return this.map(noti);
		}).collect(Collectors.toList()));

		return lista;
	}

}
