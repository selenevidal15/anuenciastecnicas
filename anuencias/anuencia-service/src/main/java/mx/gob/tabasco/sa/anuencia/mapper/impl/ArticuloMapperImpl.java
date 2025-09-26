package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.ArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.mapper.ArticuloMapper;

@Component
public class ArticuloMapperImpl implements ArticuloMapper{

	@Override
	public ArticuloDto mapArticulo(CatalogoArticulos articulo) {
		ArticuloDto articuloDto = new ArticuloDto();
		BeanUtils.copyProperties(articulo, articuloDto);
		if (articulo.getPartida() != null) {
			articuloDto.setIdPartida(articulo.getPartida().getId());
		}
		if (articulo.getUnidadMedida() != null) {
			articuloDto.setIdUnidadMedida(articulo.getUnidadMedida().getId());
		}
		return articuloDto;
	}
	
	@Override
	public List<ArticuloDto> mapArticulos(Collection<CatalogoArticulos> articulos) {
		// TODO Auto-generated method stub
		List<ArticuloDto> listaArticulosDto = new ArrayList<>();
		
		listaArticulosDto.addAll(articulos.stream().map(articulo -> {
			return this.mapArticulo(articulo);
		}).collect(Collectors.toList()));
		
		return listaArticulosDto;
	}
	
	@Override
	public CatalogoArticulos populateCatalogoArticulos(ArticuloDto articuloDto, CatalogoPartidas partida, CatalogoUnidadMedida unidadMedida) {
		CatalogoArticulos articulo = new CatalogoArticulos();
		BeanUtils.copyProperties(articuloDto, articulo);
		articulo.setEbsOracle("0");
		articulo.setCodigoPartida(partida.getCodigo());
		articulo.setCodigoUnidadMedida(unidadMedida.getCodigoEbs());
		articulo.setPartida(partida);
		articulo.setUnidadMedida(unidadMedida);
		return articulo;		
	}
	
}
