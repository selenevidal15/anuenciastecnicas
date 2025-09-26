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

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloAgrupacionDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserGrant;
import mx.gob.tabasco.sa.anuencia.data.dto.UserRolDto;
import mx.gob.tabasco.sa.anuencia.service.CatalogoImagenesService;
import mx.gob.tabasco.sa.anuencia.service.impl.UsuarioServiceImpl;

@RestController
@RequestMapping("/api/usuario")
public class UserResource {
	@Autowired
	UsuarioServiceImpl usuarioService;
	
	@Autowired
	CatalogoImagenesService catalogoImagenesService;

	@PostMapping()
	public UserDto agregarUsuario(@RequestBody UserDto userDto) {
		return usuarioService.agregarUsuario(userDto);
	}

	@PutMapping()
	public UserDto actualizarUsuario(@RequestBody UserDto userDto) {
		return usuarioService.actualizarUsuario(userDto);
	}

	@PutMapping("/{id_usuario}")
	public UserDto actualizarContrasena(@PathVariable("id_usuario") long id_usuario,
			@RequestParam(required = false, name = "contrasena_nueva") String contrase_nueva) {
		return usuarioService.actualizarContrasena(id_usuario, contrase_nueva);
	}
	
	@PutMapping("/noPreguntar/{id_usuario}")	
	public UserDto noPreguntar(@PathVariable("id_usuario") long id_usuario,
			@RequestParam(required = false, name = "medioContacto") String medioContacto) {
		//return usuarioService.actualizarContrasena(id_usuario, medioContacto);
		return usuarioService.noPreguntar(id_usuario, medioContacto);
	}

	@GetMapping()
	public List<UserDto> getListaUsarios() {
		return usuarioService.getUserAll();
	}

	@GetMapping("/{id_usuario}")
	public UserDto getUsuario(@PathVariable("id_usuario") long id_usuario) {
		return usuarioService.getUsuario(id_usuario);
	}

	@GetMapping("/rol")
	public UserRolDto obtenerRolesUsuario(@RequestParam(required = false, name = "usuario") String usuarioNombre) {
		return usuarioService.obtenerRolesUsuario(usuarioNombre);
	}
	

	@GetMapping("/permisos")
	public List<UserGrant> obtenerPermisosUsuario(
			@RequestParam(required = false, name = "usuario") String usuarioNombre) {
		return usuarioService.obtenerPermisosUsuario(usuarioNombre);
	}
	
	@GetMapping("/menu")
	public List<ModuloAgrupacionDetalleDto> obtenerMenuUsuario(
			@RequestParam(required = false, name = "usuario") String usuarioNombre) {
		return usuarioService.getMenu(usuarioNombre);
	}
	
	@GetMapping("/search")
	public List<UserDto> search(
			@RequestParam(required = false, name = "nombre") String nombre) {
		return usuarioService.search(nombre);
	}
	
	@GetMapping("/searchByNombreCompleto")
	public List<UserDto> searchByNombreCompleto(
			@RequestParam(required = false, name = "nombre") String nombre) {
		//System.out.println(nombre);
		return usuarioService.searchByUsuarioCompleto(nombre);
	}
	
	@GetMapping("/searchByUsuario")
	public UserDto searchByUsuario(
			@RequestParam(required = false, name = "usuario") String usuario) {
		return usuarioService.buscarUsuario(usuario);
	}
	
	@PutMapping("/{id_usuario}/status")
	public UserDto actualizarEstatusUsuario(@PathVariable("id_usuario") long id_usuario,
			@RequestParam(required = false, name = "estado") Boolean estatus_nuevo) {
		return usuarioService.activaDesactivarUsuario(id_usuario, estatus_nuevo);
	}
	
	@DeleteMapping("/eliminarImagen/{id_usuario}")
	public UserDto eliminarImagen(@PathVariable("id_usuario") Long id_usuario) throws Exception {
		
		UserDto UserDto = usuarioService.getUsuario(id_usuario);
		
		UserDto userDtoDelete = usuarioService.eliminarImagen(id_usuario);
		
		if (UserDto.getImagen() != null) {
			
			catalogoImagenesService.eliminarImagen(UserDto.getImagen().getId());
			
		}
		
		return userDtoDelete;
	}
}
