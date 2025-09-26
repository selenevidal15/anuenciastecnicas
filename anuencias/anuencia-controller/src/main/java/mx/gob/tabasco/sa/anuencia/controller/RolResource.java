package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.RolDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.dto.RolDto;
import mx.gob.tabasco.sa.anuencia.service.impl.RolServiceImpl;

@RestController
@RequestMapping("/api/rol")
public class RolResource {
	@Autowired
	RolServiceImpl rolService;

	@PostMapping()
	public RolDto agregarRol(@RequestBody RolDetalleDto rolDetalleDto) {
		return rolService.guardarRol(rolDetalleDto);
	}

	@PutMapping("/{id_rol}")
	public RolDto actualizarRol(@RequestBody RolDetalleDto rolDetalleDto, @PathVariable("id_rol") long id_rol) {
		return rolService.actualizarRol(rolDetalleDto, id_rol);
	}

	@DeleteMapping("/{id_rol}")
	public RolDto eliminarRol(@PathVariable("id_rol") long id_rol) {
		return rolService.eliminarRol(id_rol);
	}

	@PutMapping("/{id_rol}/status")
	public RolDto actualizarEstatusRol(@PathVariable("id_rol") long id_rol,
			@RequestParam(required = false, name = "estado") Boolean estatus_nuevo) {
		return rolService.activaDesactivaRol(id_rol,estatus_nuevo);
	}

	@GetMapping("/{id_rol}")
	public RolDto obtenerRol(@PathVariable("id_rol") long id_rol) {
		return rolService.getRol(id_rol);
	}

	@GetMapping()
	public List<RolDto> getRol() {
		return rolService.obtenerRoles();
	}
}