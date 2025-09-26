package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import mx.gob.tabasco.sa.anuencia.data.dto.NotificacionesDto;

import mx.gob.tabasco.sa.anuencia.service.AdminNotificacionesService;

@RestController
@RequestMapping("/api/adminNotificaciones")
public class AdminNotificacionesResource {
	
	@Autowired
	AdminNotificacionesService adminNotificacionesService;
	
	@GetMapping
	public List<NotificacionesDto> list(){
		return adminNotificacionesService.list();
	} 
	
	@PostMapping
	public NotificacionesDto guardar(@RequestBody NotificacionesDto notificacionDto) {
		return adminNotificacionesService.guardar(notificacionDto);
	}

	@PutMapping("/{id}")
	public NotificacionesDto actualizar(@RequestBody NotificacionesDto notificacionDto,
			@PathVariable("id") long id) {
		return adminNotificacionesService.actualizar(notificacionDto, id);
	}
	
	@GetMapping("/{id}")
	public NotificacionesDto getById(@PathVariable("id") long id) {
		return adminNotificacionesService.getById(id);
	}
	
}
