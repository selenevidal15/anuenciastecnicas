package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;

public interface DocumentoRequeridoMapper {

	AnuenciaDocumentorequeridoDto mapDocumentoRequerido(AnuenciaDocumentoRequerido documento);

	AnuenciaDocumentoRequerido populateDocumentoRequerido(AnuenciaDocumentorequeridoDto docRequerdo, Documento documento, TipoAnuencia tipoAnuencia);

	List<AnuenciaDocumentorequeridoDto> mapListaDocumentosRequeridos(List<AnuenciaDocumentoRequerido> listaDocumentosRequeridos);
}
