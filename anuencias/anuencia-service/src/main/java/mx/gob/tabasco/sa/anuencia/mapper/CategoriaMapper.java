package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPrograma;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;

public interface CategoriaMapper {
	CategoriaDto mapCategoria(CatalogoCategorias categoria);

	CatalogoCategorias populateCategoria(CategoriaDto categoria, CatalogoColores color,
			CatalogoImagenes imagen);
	
	List<CategoriaDto> mapCategorias(Collection<CatalogoCategorias> listaCategorias);
}
