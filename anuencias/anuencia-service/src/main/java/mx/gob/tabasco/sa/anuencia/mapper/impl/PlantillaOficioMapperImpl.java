package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.mapper.PlantillaOficioMapper;

@Component
public class PlantillaOficioMapperImpl implements PlantillaOficioMapper {
	@Autowired
	UsuarioMapperImpl usuarioImpl = new UsuarioMapperImpl();

	@Override
	public PlantillaOficioDto mapPlantillaOficio(PlantillaOficio plantillaOficio) {
		PlantillaOficioDto dto = new PlantillaOficioDto();

		BeanUtils.copyProperties(plantillaOficio, dto);
		
		UserDto user = usuarioImpl.mapUsuario(plantillaOficio.getUsuarioEncabezado());

		dto.setUsuario(user);
		dto.setIdLogo(plantillaOficio.getLogo().getId());
		dto.setNombreLogo(plantillaOficio.getLogo().getNombre());

		return dto;
	}

	@Override
	public PlantillaOficio populatePlantillaOficio(PlantillaOficioDto plantillaOficioDto,
			CatalogoImagenes logo, User usuario) {
		
		PlantillaOficio plantillaOficio = new PlantillaOficio();
		BeanUtils.copyProperties(plantillaOficioDto, plantillaOficio);
		plantillaOficio.setUsuarioEncabezado(usuario);
		plantillaOficio.setLogo(logo);

		return plantillaOficio;
	}

	@Override
	public List<PlantillaOficioDto> listaOficio(Collection<PlantillaOficio> plantillas) {
		List<PlantillaOficioDto>listaoficios = new ArrayList<>();
	
		if (!CollectionUtils.isEmpty(plantillas)) {
			
			listaoficios.addAll(plantillas.stream().map(plantilla -> {
				return this.mapPlantillaOficio(plantilla);
			}).collect(Collectors.toList()));
		}
		
		return listaoficios;
	}

}
