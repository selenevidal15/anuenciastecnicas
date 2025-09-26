package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaSubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.PartidaSubCategoria;

public interface PartidaCategoriaMapper {
	PartidaSubCategoriaDto mapPartidaCategoria(PartidaSubCategoria partidaCategoria);

	PartidaSubCategoria populatePartidaSubCategoria(PartidaSubCategoriaDto partidaCatDto, CatalogoPartidas partida,
			CatalogoSubCategorias subCategoria);

	List<PartidaSubCategoriaDto> mapPartidasCategorias(Collection<PartidaSubCategoria> partidasCategorias);

}
