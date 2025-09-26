package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoCabmiDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;

public interface CatalogoCabmiMapper {

	CatalogoCabmiDto mapCatalogoCabmi(CatalogoCabmis catalogoCambi);

	List<CatalogoCabmiDto> mapCatalogosCabmi(Collection<CatalogoCabmis> catalogosCabmi);

	CatalogoCabmis populateCatalogoCabmi(CatalogoCabmiDto cabmiDto, CatalogoPartidas partida);
}
