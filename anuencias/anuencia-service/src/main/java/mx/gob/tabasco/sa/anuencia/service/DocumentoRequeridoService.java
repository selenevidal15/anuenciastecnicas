package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;

public interface DocumentoRequeridoService {
	AnuenciaDocumentorequeridoDto guardar(AnuenciaDocumentorequeridoDto docRequerido);

	AnuenciaDocumentorequeridoDto actualizar(AnuenciaDocumentorequeridoDto docRequerido, Long id);

	AnuenciaDocumentorequeridoDto eliminar(Long id);

	AnuenciaDocumentorequeridoDto getById(Long id);
	
	List<AnuenciaDocumentorequeridoDto> list();
}
