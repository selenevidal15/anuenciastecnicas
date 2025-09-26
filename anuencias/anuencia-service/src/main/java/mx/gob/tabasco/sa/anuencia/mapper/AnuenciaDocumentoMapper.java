package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentosMapDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;

public interface AnuenciaDocumentoMapper {
	AnuenciaDocumentoDto mapAnuenciaDocumento(AnuenciaDocumento anuenciaDocumento);

	List<AnuenciaDocumentoDto> mapAnuenciaDocumentos(Collection<AnuenciaDocumento> listaAnuenciaDocumento);

	AnuenciaDocumentorequeridoDto mapAnuenciaDocRequerido(AnuenciaDocumentoRequerido anuenciaDocumentoRequerido,
			List<AnuenciaDocumento> anuenciaDocumentos);

	List<AnuenciaDocumentorequeridoDto> mapAnuenciaDocRequeridos(List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos);

	AnuenciaDocumento populateAnuenciaDocumento(AnuenciaDocumentoDto anuenciaDocumentoDto, Anuencia anuencia,
			AnuenciaDocumentoRequerido anuenciaDocumentoRequerido, CatProveedores proveedor);
}
