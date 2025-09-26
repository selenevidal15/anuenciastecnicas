package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaConCopiaDto;

public interface AnuenciaConCopiaService {
	AnuenciaConCopiaDto guardar(AnuenciaConCopiaDto anuenciaConCopiaDto);
	
	AnuenciaConCopiaDto actualizar(AnuenciaConCopiaDto anuenciaConCopiaDto);

	List<AnuenciaConCopiaDto> listaByAnuencia(Long idAnuencia);
}
