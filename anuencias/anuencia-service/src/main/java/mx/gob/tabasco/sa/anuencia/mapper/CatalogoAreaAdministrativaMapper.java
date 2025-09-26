package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;

public interface CatalogoAreaAdministrativaMapper {
	
	CatalogoAreaAdministrativaDto mapCatalogoAreaAdministrativa(CatalogoAreaAdministrativa catalogoAreaAdministrativa);

	List<CatalogoAreaAdministrativaDto> mapListaCatalogoAreaAdministrativa(
			List<CatalogoAreaAdministrativa> listaCatalogoAreaAdministrativa);

	CatalogoAreaAdministrativa populateCatalogoAreaAdministrativa(
			CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto, CatalogoEntidades catalogoEntidades,
			Municipio municipio, CatalogoEntidades entidadPropia);
}
