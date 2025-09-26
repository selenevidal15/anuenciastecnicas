package mx.gob.tabasco.sa.anuencia.service;

import mx.gob.tabasco.sa.anuencia.data.dto.PeriodoAdministracionDto;

public interface PeriodoAdministracionService {
	PeriodoAdministracionDto getPeriodoAdministracionById(Long id_periodo_admin);
	
	PeriodoAdministracionDto getPeriodoAdministracionByActivo() throws Exception;

}
