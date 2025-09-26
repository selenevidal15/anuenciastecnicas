package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaCopiaOficioDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaCopiaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.mapper.PlantillaCopiaOficioMapper;

@Component
public class PlantillaCopiaOficioMapperImpl implements PlantillaCopiaOficioMapper{
	@Autowired
	UsuarioMapperImpl usuarioImpl = new UsuarioMapperImpl();
	
	@Override
	public PlantillaCopiaOficioDto mapPlantillaCopiaOficio(PlantillaCopiaOficio plantillaCopiaOficio) {
		PlantillaCopiaOficioDto dto = new PlantillaCopiaOficioDto();
		dto.setId(plantillaCopiaOficio.getId());
		dto.setIdAnuencia(plantillaCopiaOficio.getAnuencia().getId());
		dto.setOrden(plantillaCopiaOficio.getOrden());
		dto.setTipo(plantillaCopiaOficio.getTipo());
		
		UserDto user = usuarioImpl.mapUsuario(plantillaCopiaOficio.getUsuarioEncabezado());
		dto.setUsuario(user);
		
		return dto;
	}

	@Override
	public PlantillaCopiaOficio populatePlantillaCopiaOficio(PlantillaCopiaOficioDto plantillaOficioDto, User usuario,
			Anuencia anuencia) {

		PlantillaCopiaOficio plantillaOficio = new PlantillaCopiaOficio();
		plantillaOficio.setAnuencia(anuencia);
		plantillaOficio.setId(plantillaOficioDto.getId());
		plantillaOficio.setOrden(plantillaOficioDto.getOrden());
		plantillaOficio.setTipo(plantillaOficioDto.getTipo());
		plantillaOficio.setUsuarioEncabezado(usuario);
		
		return plantillaOficio;
	}

	@Override
	public List<PlantillaCopiaOficioDto> listaConCopia(Collection<PlantillaCopiaOficio> usuarioPlantilla) {
		List<PlantillaCopiaOficioDto>listaConCopiaDto = new ArrayList<>();
		
		if (!CollectionUtils.isEmpty(usuarioPlantilla)) {
			
			listaConCopiaDto.addAll(usuarioPlantilla.stream().map(plantilla -> {
				return this.mapPlantillaCopiaOficio(plantilla);
			}).collect(Collectors.toList()));
		}

		return listaConCopiaDto;
	}
}
