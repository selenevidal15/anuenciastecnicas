package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.DocumentoDto;

public interface DocumentoService {

	DocumentoDto guardar(DocumentoDto documentoDto);
	
	DocumentoDto actualizar(Long id, DocumentoDto documentoDto);
	
	DocumentoDto cambiarEstado(Long id, Boolean estado);
	
	DocumentoDto getById(Long id);
	
	List<DocumentoDto> list();
	
	List<DocumentoDto> listaActivos();
}
