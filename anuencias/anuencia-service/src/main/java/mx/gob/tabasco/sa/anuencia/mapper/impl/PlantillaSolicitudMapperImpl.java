package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaSolicitudDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.mapper.PlantillaSolicitudMapper;

@Component
public class PlantillaSolicitudMapperImpl implements PlantillaSolicitudMapper {

	@Autowired
	UsuarioMapperImpl usuarioImpl = new UsuarioMapperImpl();
	
	@Override
	public PlantillaSolicitudDto mapPlantillaSolicitud(PlantillaSolicitud plantillaSolicitud) {
		PlantillaSolicitudDto dto = new PlantillaSolicitudDto();

		BeanUtils.copyProperties(plantillaSolicitud, dto);
		
		UserDto userDestinatario = usuarioImpl.mapUsuario(plantillaSolicitud.getUsuarioDestinatario());
		UserDto userAtencion = usuarioImpl.mapUsuario(plantillaSolicitud.getUsuarioDestinatarioAtencion());

		dto.setUsuarioDestinatario(userDestinatario);
		dto.setUsuarioDestinatarioAtencion(userAtencion);

		return dto;
	}

	@Override
	public PlantillaSolicitud populatePlantillaSolicitud(PlantillaSolicitudDto plantillaSolicitudDto, User usuarioDestinario, User usuarioAtencion) {
		PlantillaSolicitud plantillaSolicitud = new PlantillaSolicitud();
		
		BeanUtils.copyProperties(plantillaSolicitudDto, plantillaSolicitud);
		plantillaSolicitud.setUsuarioDestinatario(usuarioDestinario);
		plantillaSolicitud.setUsuarioDestinatarioAtencion(usuarioAtencion);

		return plantillaSolicitud;
	}

	@Override
	public List<PlantillaSolicitudDto> list(Collection<PlantillaSolicitud> plantillas) {
		List<PlantillaSolicitudDto>listaoficios = new ArrayList<>();
		
		if (!CollectionUtils.isEmpty(plantillas)) {
			
			listaoficios.addAll(plantillas.stream().map(plantilla -> {
				return this.mapPlantillaSolicitud(plantilla);
			}).collect(Collectors.toList()));
		}
		
		return listaoficios;
	}

}
