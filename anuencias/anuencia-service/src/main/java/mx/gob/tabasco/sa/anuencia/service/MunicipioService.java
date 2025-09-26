package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.MunicipioDto;

public interface MunicipioService {

	MunicipioDto getById(Long idMunicipio);
	
	List<MunicipioDto> list();
	
	List<MunicipioDto> getByEntidadFederativa(Long idEntidadFederativa);
	
}
