package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.SubtipoDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.SubtipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;

public interface SubtipoDocumentoMapper {

	SubtipoDocumentoDto mapSubtipoDocumento(SubtipoDocumento subtipoDocumento);
	
	SubtipoDocumento populateSubtipoDocumento(SubtipoDocumentoDto subtipoDocumentoDto, TipoDocumento tipoDocumento, CatalogoColores color, CatalogoImagenes imagen);
	
	List<SubtipoDocumentoDto> mapListaSubtiposDocumento(List<SubtipoDocumento> listaSubtiposDocumento);
}
