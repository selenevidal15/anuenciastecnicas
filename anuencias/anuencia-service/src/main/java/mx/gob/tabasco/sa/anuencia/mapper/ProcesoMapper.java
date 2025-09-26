package mx.gob.tabasco.sa.anuencia.mapper;

import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Proceso;

public interface ProcesoMapper {
	
	ProcesoDto mapProceso(Proceso proceso);
	
}
