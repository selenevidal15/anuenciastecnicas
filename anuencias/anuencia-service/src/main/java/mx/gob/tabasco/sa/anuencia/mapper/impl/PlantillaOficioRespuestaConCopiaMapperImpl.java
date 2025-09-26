package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioRespuestaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficioRespuestaConCopia;
import mx.gob.tabasco.sa.anuencia.mapper.PlantillaOficioRespuestaConCopiaMapper;

@Component
public class PlantillaOficioRespuestaConCopiaMapperImpl implements PlantillaOficioRespuestaConCopiaMapper{

	@Override
	public PlantillaOficioRespuestaConCopiaDto mapPlantillaOficioRespuestaConCopia(
			PlantillaOficioRespuestaConCopia plantilla) {
		
		PlantillaOficioRespuestaConCopiaDto dto = new PlantillaOficioRespuestaConCopiaDto();
		BeanUtils.copyProperties(plantilla, dto);
		
		if(plantilla.getPlantillaOficio() != null) {
			dto.setIdPlantillaOficio(plantilla.getPlantillaOficio().getId());
		}
		
		if(plantilla.getPlantillaSolicitud() != null) {
			dto.setIdPlantillaSolicitud(plantilla.getPlantillaSolicitud().getId());
		}
		
		return dto;
	}

	@Override
	public PlantillaOficioRespuestaConCopia populatePlantillaOficioRespuestaConCopia(
			PlantillaOficioRespuestaConCopiaDto plantillaDto, PlantillaOficio oficio) {
		PlantillaOficioRespuestaConCopia plantilla = new PlantillaOficioRespuestaConCopia();
		
		BeanUtils.copyProperties(plantillaDto, plantilla);
		plantilla.setPlantillaOficio(oficio);
		
		return plantilla;
	}

	@Override
	public List<PlantillaOficioRespuestaConCopiaDto> listaPlantillaOficioRespuestaConCopia(
			Collection<PlantillaOficioRespuestaConCopia> plantillas) {
	List<PlantillaOficioRespuestaConCopiaDto> listaPlantillaOficioRepuesta = new ArrayList<>();
		
		if (!CollectionUtils.isEmpty(plantillas)) {
			
			listaPlantillaOficioRepuesta.addAll(plantillas.stream().map(plantilla -> {
				return this.mapPlantillaOficioRespuestaConCopia(plantilla);
			}).collect(Collectors.toList()));
		}
		
		return listaPlantillaOficioRepuesta;
	}
}
