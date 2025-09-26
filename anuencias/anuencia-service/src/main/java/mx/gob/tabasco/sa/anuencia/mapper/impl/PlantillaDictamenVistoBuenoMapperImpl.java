package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaDictamenVistoBuenoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.mapper.PlantillaDictamenVistoBuenoMapper;

@Component
public class PlantillaDictamenVistoBuenoMapperImpl implements  PlantillaDictamenVistoBuenoMapper{
	@Autowired
	UsuarioMapperImpl usuarioImpl = new UsuarioMapperImpl();
	
	@Override
	public PlantillaDictamenVistoBuenoDto mapPlantillaDictamenVistoBueno(PlantillaDictamenVistoBueno plantillaDictamenVistoBueno) {
		
		PlantillaDictamenVistoBuenoDto dto = new PlantillaDictamenVistoBuenoDto();
		BeanUtils.copyProperties(plantillaDictamenVistoBueno, dto);
		dto.setIdLogo(plantillaDictamenVistoBueno.getLogo().getId());
		dto.setNombreLogo(plantillaDictamenVistoBueno.getLogo().getNombre());
		
		UserDto user = usuarioImpl.mapUsuario(plantillaDictamenVistoBueno.getUsuarioEncabezado());
		dto.setUsuario(user);
		
		return dto;
	}

	@Override
	public PlantillaDictamenVistoBueno populatePlantillaDictamenVistoBueno(
			PlantillaDictamenVistoBuenoDto plantillaDictamenVistoBuenoDto, User usuario,
			CatalogoImagenes logo) {
		
		PlantillaDictamenVistoBueno plantillaDictamenVb = new PlantillaDictamenVistoBueno();
		BeanUtils.copyProperties(plantillaDictamenVistoBuenoDto, plantillaDictamenVb);
		
		plantillaDictamenVb.setLogo(logo);
		plantillaDictamenVb.setUsuarioEncabezado(usuario);
		
		return plantillaDictamenVb;
	}

	@Override
	public List<PlantillaDictamenVistoBuenoDto> listaPlantilla(Collection<PlantillaDictamenVistoBueno> plantillas) {
	List<PlantillaDictamenVistoBuenoDto>listaPlantillas = new ArrayList<>();
		
		if (!CollectionUtils.isEmpty(plantillas)) {
			
			listaPlantillas.addAll(plantillas.stream().map(plantilla -> {
				return this.mapPlantillaDictamenVistoBueno(plantilla);
			}).collect(Collectors.toList()));
		}

		return listaPlantillas;
	}
}
