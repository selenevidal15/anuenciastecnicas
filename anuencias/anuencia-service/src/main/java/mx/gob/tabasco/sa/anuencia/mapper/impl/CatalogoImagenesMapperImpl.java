package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoImagenesDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.mapper.CatalogoImagenesMapper;

@Component
public class CatalogoImagenesMapperImpl implements CatalogoImagenesMapper{
	
	@Override
	public CatalogoImagenesDto mapCatalogoImagenes(CatalogoImagenes catalogoImagenes) {
		
		CatalogoImagenesDto catalogoImagenesDto = new CatalogoImagenesDto();
		
		BeanUtils.copyProperties(catalogoImagenes, catalogoImagenesDto);
		
		return catalogoImagenesDto;
	}
	
	@Override
	public CatalogoImagenes populateCatalogoImagenes(CatalogoImagenesDto catalogoImagenesDto) {
		
		CatalogoImagenes catalogoImagenes = new CatalogoImagenes();
		
		BeanUtils.copyProperties(catalogoImagenesDto, catalogoImagenes);
		
		return catalogoImagenes;
	}
	
	@Override
	public List<CatalogoImagenesDto> mapListCatalogoImagenes(List<CatalogoImagenes> catalogoImagenes){
		
		List<CatalogoImagenesDto> catalogoImagenesDtos = new ArrayList<CatalogoImagenesDto>();
		
		catalogoImagenes.forEach(cataLogoImagen ->{
			catalogoImagenesDtos.add(this.mapCatalogoImagenes(cataLogoImagen));
		});
		
		return catalogoImagenesDtos;
	}

}
