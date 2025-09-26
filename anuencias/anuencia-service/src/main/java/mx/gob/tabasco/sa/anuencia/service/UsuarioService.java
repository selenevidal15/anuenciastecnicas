package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloAgrupacionDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserGrant;
import mx.gob.tabasco.sa.anuencia.data.dto.UserRolDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;

public interface UsuarioService {

	UserDto agregarUsuario(UserDto userDto);

	UserDto actualizarUsuario(UserDto userDto);
	
	UserDto noPreguntar(Long idUsuario, String medioContacto);

	UserDto actualizarContrasena(Long idUsuario, String contrasenaNueva);

	UserDto getUsuario(Long idUsuario);

	List<UserDto> getUserAll();

	UserRolDto obtenerRolesUsuario(String username);

	List<ModuloAgrupacionDetalleDto> getMenu(String usuario);

	List<UserGrant> obtenerPermisosUsuario(String usuarioNombre);
	
	List<UserDto> search(String nombre);
	
	List<UserDto> searchByUsuarioCompleto(String usuarioNombre);

	void getrecursivo(List<CatalogoAreaAdministrativa> catalogoAreaAdministrativas);
	
	UserDto buscarUsuario(String nombre);
	
	UserDto activaDesactivarUsuario(Long id_usuario, Boolean estado_cambio);
	
	UserDto eliminarImagen(Long id);
}
