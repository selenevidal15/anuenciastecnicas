package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.EstatusAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.Proceso;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface AnuenciaMapper {
	AnuenciaDto mapAnuencia(Anuencia anuencia);
	
	Anuencia populateAnuencia(AnuenciaDto anuenciaDto, Proceso proceso, EstatusAnuencia estatusAnuencia,
							 TipoAnuencia tipoAnuencia, CatalogoEntidades catalogoEntidades,
							 CatalogoAreaAdministrativa catalogoAreaAdministrativa, User usuarioEnlace,
							 User usuarioSolicita, User usuarioAutoriza, User usuarioValida);
	
	List<AnuenciaDto> mapListAnuencia(List<Anuencia> anuencias);
	
	List<CatalogoEntidadesDto> mapListEntidades(List<CatalogoEntidades> catalogoEntidades);

	List<CatalogoAreaAdministrativaDto> mapListCatAreaAdmin(List<CatalogoAreaAdministrativa> catalogoAreaAdministrativas);
	
	List<TipoAnuenciaDto> mapListTipoAnuencia(List<TipoAnuencia> tipoAnuencias);
	
	List<EstatusAnuenciaDto> mapListEstatusAnuencia(List<EstatusAnuencia> estatusAnuencias);
}
