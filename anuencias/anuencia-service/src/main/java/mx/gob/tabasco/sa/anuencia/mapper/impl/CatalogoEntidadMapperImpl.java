package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoImagenesDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.TipoEntidad;
import mx.gob.tabasco.sa.anuencia.mapper.CatalogoEntidadMapper;

@Component
public class CatalogoEntidadMapperImpl implements CatalogoEntidadMapper {

	@Autowired
	CatalogoImagenesMapperImpl catalogoImagenesMapperImpl;

	@Override
	public CatalogoEntidadesDto mapCatalogoEntidades(CatalogoEntidades catalogoEntidades) {
		CatalogoEntidadesDto catalogoEntidadesDto = new CatalogoEntidadesDto();

		BeanUtils.copyProperties(catalogoEntidades, catalogoEntidadesDto);

		if (catalogoEntidades.getTipoEntidad() != null) {
			catalogoEntidadesDto.setIdTipoEntidad(catalogoEntidades.getTipoEntidad().getId());
			catalogoEntidadesDto.setDescripcionTipoEntidad(catalogoEntidades.getTipoEntidad().getDescripcionTipoEntidad());
		}
		
		if(catalogoEntidades.getLogotipo() != null) {
			CatalogoImagenesDto catalogoImagenesDto = new CatalogoImagenesDto();
			catalogoImagenesDto.setId(catalogoEntidades.getLogotipo().getId());
			catalogoImagenesDto.setDescripcion(catalogoEntidades.getLogotipo().getDescripcion());
			catalogoImagenesDto.setNombre(catalogoEntidades.getLogotipo().getNombre());
			catalogoImagenesDto.setRuta(catalogoEntidades.getLogotipo().getRuta());
			
			catalogoEntidadesDto.setLogotipo(catalogoImagenesDto);
		}

		return catalogoEntidadesDto;
	}

	@Override
	public CatalogoEntidades populateCatalogoEntidades(CatalogoEntidadesDto catalogoEntidadesDto,
			TipoEntidad tipoEntidad, CatalogoImagenes logotipo) {

		CatalogoEntidades catalogoEntidades = new CatalogoEntidades();

		BeanUtils.copyProperties(catalogoEntidadesDto, catalogoEntidades);

		catalogoEntidades.setTipoEntidad(tipoEntidad);
		catalogoEntidades.setLogotipo(logotipo);

		return catalogoEntidades;
	}

	@Override
	public List<CatalogoEntidadesDto> mapListaCatalogoEntidades(List<CatalogoEntidades> listaCatalogoEntidades) {
		List<CatalogoEntidadesDto> listaCatalogoEntidadesDto = new ArrayList<>();

		if (!CollectionUtils.isEmpty(listaCatalogoEntidades)) {
			listaCatalogoEntidadesDto.addAll(listaCatalogoEntidades.stream().map(catalogoEntidades -> {
				return this.mapCatalogoEntidades(catalogoEntidades);
			}).collect(Collectors.toList()));
		}

		return listaCatalogoEntidadesDto;
	}

}
