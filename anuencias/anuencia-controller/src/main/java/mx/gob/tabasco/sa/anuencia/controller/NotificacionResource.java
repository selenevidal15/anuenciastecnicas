package mx.gob.tabasco.sa.anuencia.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionDto;
import mx.gob.tabasco.sa.anuencia.service.impl.NotificacionServiceImpl;

@RestController
@RequestMapping("/api/notificacion")
public class NotificacionResource {
	@Autowired
	NotificacionServiceImpl notificacionService;

	@PostMapping()
	public NotificacionDto guardar(@RequestBody NotificacionDto notificacionDto) {
		return notificacionService.guardar(notificacionDto);
	}

	@PutMapping("/marcarLeido")
	public NotificacionDto marcarLeido(@RequestBody NotificacionDto notificacionDto) {
		return notificacionService.marcarLeido(notificacionDto);
	}

	@GetMapping("/findByDestinatario")
	public List<NotificacionDto> findByDestinatario(@RequestParam("destinatario") String destinatario) {
		return notificacionService.findByDestinatario(destinatario);
	}

	@GetMapping("/findByDestinatarioLastDate")
	public List<NotificacionDto> findByDestinatarioLastDate(@RequestParam("destinatario") String destinatario,
			@RequestParam("lastDate") Long lastDate) {
		
		Date ultima = new Date(lastDate);
		return notificacionService.findByDestinatarioLastDate(destinatario, ultima);
	}
}
