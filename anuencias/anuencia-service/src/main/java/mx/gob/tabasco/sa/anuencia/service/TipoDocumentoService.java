package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoDocumentoDto;

public interface TipoDocumentoService {	
	
	TipoDocumentoDto guardar(TipoDocumentoDto tipoDocumentoDto);
	
	TipoDocumentoDto actualizar(Long id, TipoDocumentoDto tipoDocumentoDto);
			
	TipoDocumentoDto getById(Long id);
	
	List<TipoDocumentoDto> list();
	
	List<TipoDocumentoDto> listAll();
	
	
	TipoDocumentoDto eliminarImagen(Long id);
	
}
