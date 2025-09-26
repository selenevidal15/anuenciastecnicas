package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioFirmanteDto;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioFirmante;

public interface UsuarioFirmanteService {

	List<UsuarioFirmanteDto> list();

	UsuarioFirmanteDto getUsuarioFirmante(String UserName, String numeroCertificado, String tipoFirmante);
	
	List<UsuarioFirmanteDto> obtenerUsuariosFirmantes();
	
	UsuarioFirmanteDto obtenerUsuarioFirmante(Long id);
	
	UsuarioFirmanteDto guardarUsuarioFirmante(UsuarioFirmanteDto usuarioFirmanteDto);
	
	UsuarioFirmanteDto actualizarUsuarioFirmante(UsuarioFirmanteDto usuarioFirmanteDto);
	
	UsuarioFirmanteDto activarDesactivarFirmante(UsuarioFirmanteDto usuarioFirmanteDto, long id, Boolean estatus_nuevo);
}
