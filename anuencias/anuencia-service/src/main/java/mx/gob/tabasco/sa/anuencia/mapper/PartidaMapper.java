package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;

public interface PartidaMapper {
	PartidaDto mapPartida(CatalogoPartidas partida);
	
	List<PartidaDto> mapPartidas(Collection<CatalogoPartidas> partidas);

	CatalogoPartidas populatePartida(PartidaDto partidaDto, Ejercicio ejercicio);
}
