package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;

public interface TipoDocumentoMapper {

	TipoDocumentoDto mapTipoDocumento(TipoDocumento tipoDocumento);
	
	TipoDocumento populateTipoDocumento(TipoDocumentoDto tipoDocumentoDto, CatalogoColores color, CatalogoImagenes imagen);
	
	List<TipoDocumentoDto> mapListaTiposDocumento(List<TipoDocumento> listaTiposDocumento);
}
