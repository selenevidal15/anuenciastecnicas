package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;
import mx.gob.tabasco.sa.anuencia.mapper.CatalogoAreaAdministrativaMapper;

@Component
public class CatalogoAreaAdministrativaMapperImpl implements CatalogoAreaAdministrativaMapper {

	@Override
	public CatalogoAreaAdministrativaDto mapCatalogoAreaAdministrativa(
			CatalogoAreaAdministrativa catalogoAreaAdministrativa) {

		CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();

		BeanUtils.copyProperties(catalogoAreaAdministrativa, catalogoAreaAdministrativaDto);

		if (catalogoAreaAdministrativa.getCatalogoEntidades() != null) {
			catalogoAreaAdministrativaDto.setIdEntidad(catalogoAreaAdministrativa.getCatalogoEntidades().getId());
			catalogoAreaAdministrativaDto
					.setCodigoEntidad(catalogoAreaAdministrativa.getCatalogoEntidades().getCodigo());
			catalogoAreaAdministrativaDto
					.setFormatoSalidaEntidad(catalogoAreaAdministrativa.getCatalogoEntidades().getFormatoSalida());
		}

		if (catalogoAreaAdministrativa.getMunicipio() != null) {
			catalogoAreaAdministrativaDto.setIdMunicipio(catalogoAreaAdministrativa.getMunicipio().getId());
			catalogoAreaAdministrativaDto
					.setDescripcionMunicipio(catalogoAreaAdministrativa.getMunicipio().getDescripcion());
			catalogoAreaAdministrativaDto.setCodigoMunicipio(catalogoAreaAdministrativa.getMunicipio().getCodigo());
			catalogoAreaAdministrativaDto
					.setIdEntidadFederativa(catalogoAreaAdministrativa.getMunicipio().getEntidadFederativa().getId());
			catalogoAreaAdministrativaDto.setDescripcionEntidadFederativa(
					catalogoAreaAdministrativa.getMunicipio().getEntidadFederativa().getDescripcion());
			catalogoAreaAdministrativaDto.setCodigoEntidadFederativa(
					catalogoAreaAdministrativa.getMunicipio().getEntidadFederativa().getCodigo());
		}

		catalogoAreaAdministrativaDto.setIdEntidadPropia(catalogoAreaAdministrativa.getEntidadPropia() != null
				? catalogoAreaAdministrativa.getEntidadPropia().getId()
				: null);

		return catalogoAreaAdministrativaDto;
	}

	@Override
	public List<CatalogoAreaAdministrativaDto> mapListaCatalogoAreaAdministrativa(
			List<CatalogoAreaAdministrativa> listaCatalogoAreaAdministrativa) {
		List<CatalogoAreaAdministrativaDto> lista = new ArrayList<CatalogoAreaAdministrativaDto>();

		lista.addAll(listaCatalogoAreaAdministrativa.stream().map(catalogoAreaAdministrativa -> {
			return this.mapCatalogoAreaAdministrativa(catalogoAreaAdministrativa);
		}).collect(Collectors.toList()));

		return lista;
	}

	@Override
	public CatalogoAreaAdministrativa populateCatalogoAreaAdministrativa(
			CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto, CatalogoEntidades catalogoEntidades,
			Municipio municipio, CatalogoEntidades entidadPropia) {

		CatalogoAreaAdministrativa catalogoAreaAdministrativa = new CatalogoAreaAdministrativa();

		BeanUtils.copyProperties(catalogoAreaAdministrativaDto, catalogoAreaAdministrativa);

		catalogoAreaAdministrativa.setCatalogoEntidades(catalogoEntidades);
		catalogoAreaAdministrativa.setMunicipio(municipio);
		catalogoAreaAdministrativa.setEntidadPropia(entidadPropia);
		
		return catalogoAreaAdministrativa;
	}

}
