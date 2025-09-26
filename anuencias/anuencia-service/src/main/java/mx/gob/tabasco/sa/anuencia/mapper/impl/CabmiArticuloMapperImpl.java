package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CabmiArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.CabmiArticulo;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;
import mx.gob.tabasco.sa.anuencia.mapper.CabmiArticuloMapper;

@Component
public class CabmiArticuloMapperImpl implements CabmiArticuloMapper{
	
	CabmiMapperImpl cabmiImpl = new  CabmiMapperImpl();
	
	ArticuloMapperImpl articuloImpl = new  ArticuloMapperImpl();
	
	@Override
	public List<CabmiArticuloDto> mapCabmiArticulos(Collection<CabmiArticulo> listaCabmiArticulo) {
		List<CabmiArticuloDto> listaCabmiArticuloDto = new ArrayList<CabmiArticuloDto>();

		listaCabmiArticuloDto.addAll(listaCabmiArticulo.stream().map(articulo -> {
			CabmiArticuloDto cabmiArticuloDto = this.mapCabmiArticulo(articulo);
			return cabmiArticuloDto;
		}).collect(Collectors.toList()));

		return listaCabmiArticuloDto;
	}
	
	@Override
	public CabmiArticuloDto mapCabmiArticulo(CabmiArticulo cabmiArticulo) {
		CabmiArticuloDto cabmiArticuloDto = new CabmiArticuloDto();
		
		BeanUtils.copyProperties(cabmiArticulo, cabmiArticuloDto);
		
		cabmiArticuloDto.setCabmi(this.cabmiImpl.mapCabmi(cabmiArticulo.getCabmi()));
		cabmiArticuloDto.setArticulo(this.articuloImpl.mapArticulo(cabmiArticulo.getArticulo()));
		
		return cabmiArticuloDto;
		
	}
	
	@Override
	public CabmiArticulo populateCabmiArticulo(CabmiArticuloDto cabmiArticuloDto, CatalogoCabmis cabmi, CatalogoArticulos articulo){
		CabmiArticulo cabmiArticulo = new CabmiArticulo();
		BeanUtils.copyProperties(cabmiArticuloDto,cabmiArticulo);
		cabmiArticulo.setCabmi(cabmi);
		cabmiArticulo.setArticulo(articulo);
		return cabmiArticulo;
	}

}
