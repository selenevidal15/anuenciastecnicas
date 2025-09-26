package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertNotNull;

import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.service.impl.NotificacionServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = { JpaConfigurationTest.class, NotificacionServiceImpl.class })
public class NotificacionRepositoryTest {

	@Autowired
	NotificacionServiceImpl notificacionServiceImpl = new NotificacionServiceImpl();
	
	@Test
	@Rollback(false)
	public void guardarTest() {
		NotificacionDto notificacionDto = new NotificacionDto();
		
		notificacionDto.setDestinatario("recepcionista_SA");
		notificacionDto.setRemitente("solicitante");
		notificacionDto.setMensaje("Mensaje de prueba");
		notificacionDto.setCodigoEstatusAnuencia(EstatusAnuencia.EN_CAPTURA);
		
		NotificacionDto notificacionDtoResult = notificacionServiceImpl.guardar(notificacionDto);
		assertNotNull(notificacionDtoResult);
	}
	
	
	@Test
	@Rollback(false)
	public void marcarLeidoTest() {
		NotificacionDto notificacionDto = new NotificacionDto();
		
		notificacionDto.setId(1L);
		notificacionDto.setDestinatario("sistema");
		notificacionDto.setRemitente("captura");
		notificacionDto.setMensaje("Mensaje de prueba");
		
		NotificacionDto notificacionDtoResult = notificacionServiceImpl.marcarLeido(notificacionDto);
		assertNotNull(notificacionDtoResult);
	}
	
	@Test
	public void findByDestinatarioTest() {
		String destinatario = "sistema";
		
		List<NotificacionDto> notificacionDtoResults = notificacionServiceImpl.findByDestinatario(destinatario);
		assertNotNull(notificacionDtoResults);
	}
}
