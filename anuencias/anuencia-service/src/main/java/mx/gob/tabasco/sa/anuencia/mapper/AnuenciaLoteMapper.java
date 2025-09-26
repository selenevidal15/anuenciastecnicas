package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentosMapDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;

public interface AnuenciaLoteMapper {
	AnuenciaLoteDto mapAnuenciaLote(AnuenciaLote anuenciaLote, List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos);

	List<AnuenciaLoteDto> mapListaAnuenciaLote(List<AnuenciaLote> listaAnuenciaLote);

	AnuenciaLote populateAnuenciaLote(AnuenciaLoteDto anuenciaLoteDto, Anuencia anuencia,
			CatalogoCategorias catalogoCategoria, CatalogoSubCategorias catalogoSubCategoria,
			CatalogoUnidadMedida catalogoUnidadMedida, CatalogoProyectos proyecto, 
			CatalogoPartidas partida, CatalogoArticulos articulo);
}
