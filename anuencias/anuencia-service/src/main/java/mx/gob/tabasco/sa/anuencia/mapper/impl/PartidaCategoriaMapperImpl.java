package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaSubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.PartidaSubCategoria;
import mx.gob.tabasco.sa.anuencia.mapper.PartidaCategoriaMapper;

@Component
public class PartidaCategoriaMapperImpl implements PartidaCategoriaMapper {
	@Autowired
	PartidaMapperImpl partidaMapper = new PartidaMapperImpl();

	@Autowired
	CategoriaMapperImpl categoriaMapper = new CategoriaMapperImpl();
	
	@Autowired
	SubCategoriaMapperImpl subCategoriaMapper= new SubCategoriaMapperImpl();

	@Override
	public PartidaSubCategoriaDto mapPartidaCategoria(PartidaSubCategoria partidaCategoria) {
		PartidaSubCategoriaDto partidaDto = new PartidaSubCategoriaDto();

		BeanUtils.copyProperties(partidaCategoria, partidaDto);
		
		if (partidaCategoria.getSubcategorias() != null) {
			partidaDto.setCategoriaDto(categoriaMapper.mapCategoria(partidaCategoria.getSubcategorias().getCategoria()));
		}
		
		partidaDto.setPartidaDto(partidaMapper.mapPartida(partidaCategoria.getPartida()));		
		partidaDto.setSubCategoriaDto(subCategoriaMapper.mapSubCategoria(partidaCategoria.getSubcategorias(),null));		

		return partidaDto;
	}

	@Override
	public List<PartidaSubCategoriaDto> mapPartidasCategorias(Collection<PartidaSubCategoria> partidasCategorias) {
		// TODO Auto-generated method stub		
		List<PartidaSubCategoriaDto> listaPartidaCategoriaDto = new ArrayList<>();

		if (!partidasCategorias.isEmpty()) {			
			listaPartidaCategoriaDto.addAll(partidasCategorias.stream().map(partida -> {
				return this.mapPartidaCategoria(partida);
			}).collect(Collectors.toList()));			
		}
		
		

		return listaPartidaCategoriaDto;
	}

	@Override
	public PartidaSubCategoria populatePartidaSubCategoria(PartidaSubCategoriaDto partidaCatDto, CatalogoPartidas partida,
			CatalogoSubCategorias subCategoria) {        

		PartidaSubCategoria partidaCat = new PartidaSubCategoria();
		
		BeanUtils.copyProperties(partidaCatDto, partidaCat);		
		partidaCat.setSubcategorias(subCategoria != null ? subCategoria : null);		
		partidaCat.setPartida(partida);	

		return partidaCat;
	}

}
