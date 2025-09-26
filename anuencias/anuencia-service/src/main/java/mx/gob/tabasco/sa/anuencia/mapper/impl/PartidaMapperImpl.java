package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;
import mx.gob.tabasco.sa.anuencia.mapper.PartidaMapper;

@Component
public class PartidaMapperImpl implements PartidaMapper {

	@Override
	public PartidaDto mapPartida(CatalogoPartidas partida) {
		// TODO Auto-generated method stub
		PartidaDto partidaDto = new PartidaDto();
		
		BeanUtils.copyProperties(partida, partidaDto);
		partidaDto.setEjercicio(partida.getEjercicio().getId());
		
		return partidaDto;
	}

	@Override
	public List<PartidaDto> mapPartidas(Collection<CatalogoPartidas> partidas) {
		// TODO Auto-generated method stub
		List<PartidaDto> listaPartidasDto = new ArrayList<>();
		
		listaPartidasDto.addAll(partidas.stream().map(partida -> {
			return this.mapPartida(partida);
		}).collect(Collectors.toList()));
		
		return listaPartidasDto;
	}
	
	
	@Override
	public CatalogoPartidas populatePartida(PartidaDto partidaDto, Ejercicio  ejercicio) {
		// TODO Auto-generated method stub
		CatalogoPartidas proyecto = new CatalogoPartidas();
		
		BeanUtils.copyProperties(partidaDto, proyecto);
				
		if(ejercicio != null) {
			proyecto.setEjercicio(ejercicio);
		}
		
		return proyecto;
	}

}
