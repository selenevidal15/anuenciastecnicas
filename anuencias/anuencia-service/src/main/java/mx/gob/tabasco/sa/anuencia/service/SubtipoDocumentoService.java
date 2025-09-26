package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.SubtipoDocumentoDto;

public interface SubtipoDocumentoService {
	
	SubtipoDocumentoDto guardar(SubtipoDocumentoDto subtipoDocumentoDto);
	
	SubtipoDocumentoDto actualizar(Long id, SubtipoDocumentoDto subtipoDocumentoDto);
	
	SubtipoDocumentoDto getById(Long id);
	
	List<SubtipoDocumentoDto> list();
	
	List<SubtipoDocumentoDto> listAll();
	
	List<SubtipoDocumentoDto> getByTipoDocumento(Long idTipoDocumento);
	
	SubtipoDocumentoDto eliminarImagen(Long id);

}
