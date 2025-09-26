package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CabmiArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.CabmiArticulo;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;

public interface CabmiArticuloMapper {

	List<CabmiArticuloDto> mapCabmiArticulos(Collection<CabmiArticulo> listaProyectoPartida);

	CabmiArticuloDto mapCabmiArticulo(CabmiArticulo cabmiArticulo);

	CabmiArticulo populateCabmiArticulo(CabmiArticuloDto cabmiArticuloDto, CatalogoCabmis cabmi,
			CatalogoArticulos articulo);

}
