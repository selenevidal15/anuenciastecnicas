package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoProgramaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPrograma;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;
import mx.gob.tabasco.sa.anuencia.mapper.ProyectoMapper;

@Component
public class ProyectoMapperImpl implements ProyectoMapper {

	@Override
	public ProyectoDto mapProyecto(CatalogoProyectos proyecto) {
		// TODO Auto-generated method stub
		ProyectoDto proyectoDto = new ProyectoDto();
		
		BeanUtils.copyProperties(proyecto, proyectoDto);
		proyectoDto.setCodigoEntidad(proyecto.getEntidad().getCodigo());
		proyectoDto.setEjercicio(proyecto.getEjercicio().getId());
		
		
		if(proyecto.getAreaAdministrativa() != null) {
			CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();
			catalogoAreaAdministrativaDto.setId(proyecto.getAreaAdministrativa().getId());
			catalogoAreaAdministrativaDto.setCodigo(proyecto.getAreaAdministrativa().getCodigo());
			catalogoAreaAdministrativaDto.setFormatoSalida(proyecto.getAreaAdministrativa().getFormatoSalida());
			catalogoAreaAdministrativaDto.setIdEntidad(proyecto.getAreaAdministrativa().getCatalogoEntidades().getId());
			catalogoAreaAdministrativaDto.setCodigoEntidad(proyecto.getAreaAdministrativa().getCatalogoEntidades().getCodigo());
			catalogoAreaAdministrativaDto.setFormatoSalidaEntidad(proyecto.getAreaAdministrativa().getCatalogoEntidades().getFormatoSalida());
			catalogoAreaAdministrativaDto.setPuesto(proyecto.getAreaAdministrativa().getPuesto());
			
			proyectoDto.setIdAreaAdministrativa(proyecto.getAreaAdministrativa().getId());
			proyectoDto.setUnidadAdministrativa(catalogoAreaAdministrativaDto);
		}
		
		if(proyecto.getEntidad() != null) {
			CatalogoEntidadesDto catalogoEntidadesDto = new CatalogoEntidadesDto();
			catalogoEntidadesDto.setId(proyecto.getEntidad().getId());
			catalogoEntidadesDto.setCodigo(proyecto.getEntidad().getCodigo());
			catalogoEntidadesDto.setDescripcion(proyecto.getEntidad().getDescripcion());
			catalogoEntidadesDto.setFormatoSalida(proyecto.getEntidad().getFormatoSalida());
			catalogoEntidadesDto.setActivo(proyecto.getEntidad().getActivo());			
			catalogoEntidadesDto.setRfc(proyecto.getEntidad().getRfc());
			catalogoEntidadesDto.setIdTipoEntidad(proyecto.getEntidad().getTipoEntidad().getId());
			catalogoEntidadesDto.setDescripcionTipoEntidad(proyecto.getEntidad().getTipoEntidad().getDescripcionTipoEntidad());
			
			proyectoDto.setIdEntidad(proyecto.getEntidad().getId());
			proyectoDto.setEntidad(catalogoEntidadesDto);
		}
		
		if(proyecto.getPrograma() != null) {
			CatalogoProgramaDto programaDto = new CatalogoProgramaDto();
			programaDto.setId(proyecto.getPrograma().getId());
			programaDto.setDescripcion(proyecto.getPrograma().getDescripcion());
			programaDto.setCodigo(proyecto.getPrograma().getCodigo());
			proyectoDto.setPrograma(programaDto);
			proyectoDto.setIdPrograma(proyecto.getPrograma().getId());
		}
		
		return proyectoDto;
	}

	@Override
	public List<ProyectoDto> mapProyectos(Collection<CatalogoProyectos> proyectos) {
		// TODO Auto-generated method stub
		List<ProyectoDto> listaProyectosDto = new ArrayList<>();
		
		listaProyectosDto.addAll(proyectos.stream().map(proyecto -> {
			return this.mapProyecto(proyecto);
		}).collect(Collectors.toList()));
		
		return listaProyectosDto;
	}

	@Override
	public CatalogoProyectos populateProyecto(ProyectoDto proyectoDto, CatalogoAreaAdministrativa areaAdministrativa,
			CatalogoEntidades catalogoEntidades, CatalogoPrograma programa, Ejercicio  ejercicio) {
		// TODO Auto-generated method stub
		CatalogoProyectos proyecto = new CatalogoProyectos();
		
		BeanUtils.copyProperties(proyectoDto, proyecto);
		
		if(areaAdministrativa != null) {
			proyecto.setAreaAdministrativa(areaAdministrativa);
		}
		
		if(catalogoEntidades != null) {
			proyecto.setEntidad(catalogoEntidades);
		}
		
		if(programa != null) {
			proyecto.setPrograma(programa);
		}
		
		if(ejercicio != null) {
			proyecto.setEjercicio(ejercicio);
		}
		
		return proyecto;
	}
}
