package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentosMapDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.mapper.AnuenciaLoteMapper;

@Component
public class AnuenciaLoteMapperImpl implements AnuenciaLoteMapper {

	@Autowired
	ProyectoMapperImpl proyectoMapperImpl = new ProyectoMapperImpl();
	
	@Autowired
	PartidaMapperImpl partidaMapperImpl = new PartidaMapperImpl();
	
	@Autowired
	ArticuloMapperImpl articuloMapperImpl = new ArticuloMapperImpl();
	
	@Autowired
	CategoriaMapperImpl categoriaMapperImpl = new CategoriaMapperImpl();
	
	@Autowired
	SubCategoriaMapperImpl subCategoriaMapperImpl = new SubCategoriaMapperImpl();

	@Autowired
	UnidadMedidaMapperImpl unidadMedidaMapperImpl = new UnidadMedidaMapperImpl();

	@Override
	public AnuenciaLoteDto mapAnuenciaLote(AnuenciaLote anuenciaLote, List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos) {
		AnuenciaLoteDto anuenciaLoteDto = new AnuenciaLoteDto();

		BeanUtils.copyProperties(anuenciaLote, anuenciaLoteDto);

		anuenciaLoteDto.setIdAnuencia(anuenciaLote.getAnuencia().getId());
		
		if (anuenciaLote.getProyecto() != null)
			anuenciaLoteDto.setProyecto(
					proyectoMapperImpl.mapProyecto(anuenciaLote.getProyecto()));


		if (anuenciaLote.getPartida() != null)
			anuenciaLoteDto.setPartida(
					partidaMapperImpl.mapPartida(anuenciaLote.getPartida()));

		if (anuenciaLote.getArticulo() != null)
			anuenciaLoteDto.setArticulo(
					articuloMapperImpl.mapArticulo(anuenciaLote.getArticulo()));
		
		if (anuenciaLote.getCategoria() != null)
			anuenciaLoteDto.setCategoria(
					categoriaMapperImpl.mapCategoria(anuenciaLote.getCategoria()));


		if (anuenciaLote.getSubCategoria() != null)
			anuenciaLoteDto.setSubCategoria(
					subCategoriaMapperImpl.mapSubCategoria(anuenciaLote.getSubCategoria(), anuenciaDocumentosMapDtos));

		if (anuenciaLote.getUnidadMedida() != null) {
			anuenciaLoteDto.setUnidadMedidaDto(unidadMedidaMapperImpl.mapUnidadMedida(anuenciaLote.getUnidadMedida()));
		}

		return anuenciaLoteDto;
	}

	@Override
	public List<AnuenciaLoteDto> mapListaAnuenciaLote(List<AnuenciaLote> listaAnuenciaLote) {
		List<AnuenciaLoteDto> lista = new ArrayList<AnuenciaLoteDto>();

		lista.addAll(listaAnuenciaLote.stream().map(anuenciaLote -> {
			return this.mapAnuenciaLote(anuenciaLote, null);
		}).collect(Collectors.toList()));

		return lista;
	}

	@Override
	public AnuenciaLote populateAnuenciaLote(AnuenciaLoteDto anuenciaLoteDto, Anuencia anuencia, CatalogoCategorias catalogoCategoria,
			CatalogoSubCategorias catalogoSubCategoria, CatalogoUnidadMedida catalogoUnidadMedida, CatalogoProyectos proyecto, 
			CatalogoPartidas partida, CatalogoArticulos articulo) {
		AnuenciaLote anuenciaLote = new AnuenciaLote();

		BeanUtils.copyProperties(anuenciaLoteDto, anuenciaLote);
		anuenciaLote.setProyecto(proyecto);
		anuenciaLote.setPartida(partida);
		anuenciaLote.setArticulo(articulo);
		anuenciaLote.setAnuencia(anuencia);
		anuenciaLote.setCategoria(catalogoCategoria);
		anuenciaLote.setSubCategoria(catalogoSubCategoria);
		anuenciaLote.setUnidadMedida(catalogoUnidadMedida);

		return anuenciaLote;
	}

}
