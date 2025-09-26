package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioFirmanteDto;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioFirmante;
import mx.gob.tabasco.sa.anuencia.mapper.UsuarioFirmanteMapper;

@Component
public class UsuarioFirmanteMapperImpl implements UsuarioFirmanteMapper{
	
	@Override
	public UsuarioFirmanteDto mapUsuarioFirmante(UsuarioFirmante usuarioFirmante) {		
		UsuarioFirmanteDto usuarioFirmanteDto = new UsuarioFirmanteDto();		
		BeanUtils.copyProperties(usuarioFirmante, usuarioFirmanteDto);
		usuarioFirmanteDto.setUsuario(usuarioFirmante.getUsuario().getUsuario());
		usuarioFirmanteDto.setCatalogoTipoFirma(usuarioFirmante.getCatalogoTipoFirma().getId());
		return usuarioFirmanteDto;
	}
	
	@Override
	public List<UsuarioFirmanteDto> mapUsuariosFirmantes(Collection<UsuarioFirmante> listaConsulta) {
		List<UsuarioFirmanteDto> listaRespuesta = new ArrayList<UsuarioFirmanteDto>();
		
		if (!listaConsulta.isEmpty()) {
			listaRespuesta.addAll(listaConsulta.stream().map(firmante -> {
				UsuarioFirmanteDto usuarioFirmanteDto = new UsuarioFirmanteDto();
				BeanUtils.copyProperties(firmante, usuarioFirmanteDto);
				
				if (firmante.getUsuario() != null)
					usuarioFirmanteDto.setUsuario(firmante.getUsuario().getUsuario());
				
				if (firmante.getCatalogoTipoFirma() != null)
					usuarioFirmanteDto.setDescripcionTipoFirma(firmante.getCatalogoTipoFirma().getFormatoSalida());
				
				return usuarioFirmanteDto;
			}).collect(Collectors.toList()));
		}
		
		return listaRespuesta;
	}
}
