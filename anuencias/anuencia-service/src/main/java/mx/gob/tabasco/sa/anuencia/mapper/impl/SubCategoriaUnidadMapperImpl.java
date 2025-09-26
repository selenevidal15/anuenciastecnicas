package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaUnidadMedida;
import mx.gob.tabasco.sa.anuencia.mapper.SubCategoriaUnidadMapper;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaUnidadDto;

@Component
public class SubCategoriaUnidadMapperImpl implements SubCategoriaUnidadMapper{
	
	@Autowired
	SubCategoriaMapperImpl subCategoriaMapper= new SubCategoriaMapperImpl();
	
	@Autowired
	UnidadMedidaMapperImpl unidadMapper = new UnidadMedidaMapperImpl();
	
	@Override
	public SubCategoriaUnidadMedida populatePartidaSubCategoria(SubCategoriaUnidadDto subcategoriaUnidadDto,
			CatalogoUnidadMedida unidad, CatalogoSubCategorias subcategoria) {
		SubCategoriaUnidadMedida subcatecoriaUnidad = new SubCategoriaUnidadMedida();
		BeanUtils.copyProperties(subcategoriaUnidadDto,subcatecoriaUnidad);
		subcatecoriaUnidad.setSubcategoria(subcategoria);
		subcatecoriaUnidad.setUnidaMedida(unidad);
		return subcatecoriaUnidad;
	}
	
	@Override
	public SubCategoriaUnidadDto mapUnidadSubCategoria(SubCategoriaUnidadMedida subcategoriaunidad) {
		SubCategoriaUnidadDto subcategoriaunidadDto = new SubCategoriaUnidadDto();
		BeanUtils.copyProperties(subcategoriaunidad,subcategoriaunidadDto);
		subcategoriaunidadDto.setSubCategoriaDto(subCategoriaMapper.mapSubCategoria(subcategoriaunidad.getSubcategoria(),null));
		subcategoriaunidadDto.setUnidadMedidaDto(unidadMapper.mapUnidadMedida(subcategoriaunidad.getUnidaMedida()));
		
		return subcategoriaunidadDto; 
	}
	
	@Override
	public List<SubCategoriaUnidadDto> mapUnidadesSubCategoria(Collection<SubCategoriaUnidadMedida> subCategoriaUnidades){
		
		List<SubCategoriaUnidadDto> listaUnidadSubcategoriaDto = new ArrayList<>();
		
		if (!subCategoriaUnidades.isEmpty()){
			listaUnidadSubcategoriaDto.addAll(subCategoriaUnidades.stream().map(subcategoriaunidad ->{
				return this.mapUnidadSubCategoria(subcategoriaunidad);
			}).collect(Collectors.toList()));
			
		}

		return listaUnidadSubcategoriaDto;
	}

}
