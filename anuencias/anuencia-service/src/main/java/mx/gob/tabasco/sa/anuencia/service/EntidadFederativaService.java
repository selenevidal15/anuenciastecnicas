package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.EntidadFederativaDto;

public interface EntidadFederativaService {
	
	EntidadFederativaDto getById(Long idEntidadFederativa);
	
	List<EntidadFederativaDto> list();
}
