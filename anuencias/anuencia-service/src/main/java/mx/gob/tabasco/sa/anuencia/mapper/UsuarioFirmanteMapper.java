package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioFirmanteDto;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioFirmante;

public interface UsuarioFirmanteMapper {

	UsuarioFirmanteDto mapUsuarioFirmante(UsuarioFirmante usuarioFirmante);
	
	List<UsuarioFirmanteDto> mapUsuariosFirmantes(Collection<UsuarioFirmante> listaConsulta);
}
