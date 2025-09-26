package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatRolAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatRolAreaAdministrativa;

public interface CatalogoRolAreaAdministrativaMapper {
	List<CatRolAreaAdministrativaDto> mapListaCatalogoRolAreas(List<CatRolAreaAdministrativa> listaCatalogoEntidades);

	CatRolAreaAdministrativaDto mapCatalogoRolAreaAdministrativa(CatRolAreaAdministrativa catalogoEntidades);

}
