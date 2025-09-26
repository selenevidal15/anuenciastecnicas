package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPrograma;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;

public interface ProyectoMapper {
	ProyectoDto mapProyecto(CatalogoProyectos proyecto);

	List<ProyectoDto> mapProyectos(Collection<CatalogoProyectos> proyectos);

	CatalogoProyectos populateProyecto(ProyectoDto proyectoDto, CatalogoAreaAdministrativa areaAdministrativa,
			CatalogoEntidades catalogoEntidades, CatalogoPrograma programa, Ejercicio ejercicio);
}
