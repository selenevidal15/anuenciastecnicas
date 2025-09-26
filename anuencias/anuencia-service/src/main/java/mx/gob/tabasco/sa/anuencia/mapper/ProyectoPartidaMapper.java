package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoPartidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.ProyectoPartida;

public interface ProyectoPartidaMapper {

	ProyectoPartidaDto mapProyectoPartida(ProyectoPartida proyectoPartida);

	ProyectoPartida populateProyectoPartida(ProyectoPartidaDto proyecPartida,CatalogoProyectos proyecto , CatalogoPartidas partida);

	List<ProyectoPartidaDto> mapProyectoPartidas(Collection<ProyectoPartida> listaProyectoPartida);
}
