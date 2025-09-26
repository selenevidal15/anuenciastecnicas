package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioConCopiaDto;

public interface UsuarioConCopiaService {
	UsuarioConCopiaDto guardar(UsuarioConCopiaDto usuarioConCopiaDto);
	
	UsuarioConCopiaDto actualizar(UsuarioConCopiaDto usuarioConCopiaDto);
	
	List<UsuarioConCopiaDto> listaByUsuario(String usuario);
	
	void eliminar(long idUsuarioConCopia);
}
