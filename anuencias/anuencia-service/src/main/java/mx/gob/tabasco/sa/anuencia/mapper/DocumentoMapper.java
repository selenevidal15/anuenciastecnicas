package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.DocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.SubtipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;

public interface DocumentoMapper {

	DocumentoDto mapDocumento(Documento documento);

	Documento populateDocumento(DocumentoDto documentoDto, TipoDocumento tipoDocumento, SubtipoDocumento subtipoDocumento);

	List<DocumentoDto> mapListaDocumentos(List<Documento> listaDocumentos);
}
