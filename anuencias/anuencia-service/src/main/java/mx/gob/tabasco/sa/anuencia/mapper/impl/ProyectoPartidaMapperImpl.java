package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoPartidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.ProyectoPartida;
import mx.gob.tabasco.sa.anuencia.mapper.ProyectoPartidaMapper;

@Component
public class ProyectoPartidaMapperImpl implements ProyectoPartidaMapper{

	PartidaMapperImpl partidaImpl = new  PartidaMapperImpl();
	
	ProyectoMapperImpl proyectoImpl = new  ProyectoMapperImpl();
	
	@Override
	public ProyectoPartidaDto mapProyectoPartida(ProyectoPartida proyectoPartida) {
		ProyectoPartidaDto partidaDto = new ProyectoPartidaDto();
		
		BeanUtils.copyProperties(proyectoPartida, partidaDto);
		
		partidaDto.setPartida(this.partidaImpl.mapPartida(proyectoPartida.getPartida()));
		partidaDto.setProyecto(this.proyectoImpl.mapProyecto(proyectoPartida.getProyecto()));
		
		return partidaDto;
		
	}

	@Override
	public ProyectoPartida populateProyectoPartida(ProyectoPartidaDto proyecPartidaDto, CatalogoProyectos proyecto ,CatalogoPartidas partidas) {
		ProyectoPartida proyectoPartida = new ProyectoPartida();
		
		BeanUtils.copyProperties(proyecPartidaDto, proyectoPartida);
		
		proyectoPartida.setPartida(partidas);
		proyectoPartida.setProyecto(proyecto);
		
		return proyectoPartida;
	}

	@Override
	public List<ProyectoPartidaDto> mapProyectoPartidas(Collection<ProyectoPartida> listaProyectoPartida) {
		List<ProyectoPartidaDto> listaPartidaDto = new ArrayList<ProyectoPartidaDto>();

		listaPartidaDto.addAll(listaProyectoPartida.stream().map(partida -> {
			ProyectoPartidaDto proyectoPartidaDto = this.mapProyectoPartida(partida);
			return proyectoPartidaDto;
		}).collect(Collectors.toList()));

		return listaPartidaDto;
	}

}
