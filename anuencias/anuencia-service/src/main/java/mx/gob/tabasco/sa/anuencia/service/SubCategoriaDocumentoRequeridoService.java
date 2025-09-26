package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoRequeridoDto;

public interface SubCategoriaDocumentoRequeridoService {
	SubCategoriaDocumentoRequeridoDto guardar(SubCategoriaDocumentoRequeridoDto docRequerido);

	SubCategoriaDocumentoRequeridoDto actualizar(SubCategoriaDocumentoRequeridoDto docRequerido, Long id);

	SubCategoriaDocumentoRequeridoDto eliminar(Long id);

	SubCategoriaDocumentoRequeridoDto getById(Long id);
	
	List<SubCategoriaDocumentoRequeridoDto> list();
}
