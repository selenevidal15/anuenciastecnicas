package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.mapper.CategoriaMapper;

@Component
public class CategoriaMapperImpl implements CategoriaMapper {

	CatalogoColoresMapperImpl colorImpl = new CatalogoColoresMapperImpl();
	CatalogoImagenesMapperImpl imagenImpl = new CatalogoImagenesMapperImpl();
	@Override
	public CategoriaDto mapCategoria(CatalogoCategorias categoria) {
		// TODO Auto-generated method stub
		CategoriaDto categoriaDto = new CategoriaDto();

		BeanUtils.copyProperties(categoria, categoriaDto);

		if (categoria.getColor() != null) {
			categoriaDto.setColor(categoria.getColor().getNombre());
			
			categoriaDto.setColorDto(this.colorImpl.mapCatalogoColores(categoria.getColor()));
		}

		if (categoria.getImagen() != null) {
			categoriaDto.setIdImagen(categoria.getImagen().getId());
			categoriaDto.setImagenDto(this.imagenImpl.mapCatalogoImagenes(categoria.getImagen()));
		}

		
		return categoriaDto;
	}

	@Override
	public List<CategoriaDto> mapCategorias(Collection<CatalogoCategorias> listaCategorias) {
		// TODO Auto-generated method stub
		List<CategoriaDto> listaReturn = new ArrayList<>();

		listaReturn.addAll(listaCategorias.stream().map(categoria -> {
			return this.mapCategoria(categoria);
		}).collect(Collectors.toList()));

		return listaReturn;
	}

	@Override
	public CatalogoCategorias populateCategoria(CategoriaDto categoriaDto, CatalogoColores color,
			CatalogoImagenes imagen) {

		CatalogoCategorias categoria = new CatalogoCategorias();

		BeanUtils.copyProperties(categoriaDto, categoria);
		categoria.setColor(color != null ? color : null);
		categoria.setImagen(imagen != null ? imagen : null);
		
		return categoria;
	}

}
