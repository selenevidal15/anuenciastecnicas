package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.TipoEntidad;

public interface CatalogoEntidadMapper {

	CatalogoEntidadesDto mapCatalogoEntidades(CatalogoEntidades catalogoEntidades);

	CatalogoEntidades populateCatalogoEntidades(CatalogoEntidadesDto catalogoEntidadesDto, TipoEntidad tipoEntidad,
			CatalogoImagenes logotipo);

	List<CatalogoEntidadesDto> mapListaCatalogoEntidades(List<CatalogoEntidades> listaCatalogoEntidades);
}
